package org.ziskadev.packrock.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import dev.zacsweers.metro.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.ziskadev.packrock.db.Category
import org.ziskadev.packrock.db.Item
import org.ziskadev.packrock.db.Packlist
import org.ziskadev.packrock.db.PackrockDatabase
import kotlin.time.Clock

@Inject
class PacklistRepositoryImpl(val db: PackrockDatabase) : PacklistRepository {

    override fun getPacklists(): Flow<List<Packlist>> =
        db.packrockQueries
            .getPacklists()
            .asFlow()
            .mapToList(ioDispatcher)

    override fun getPacklist(id: Long): Flow<Packlist?> =
        db.packrockQueries
            .getPacklistById(id)
            .asFlow()
            .mapToOneOrNull(ioDispatcher)

    override suspend fun insertPacklist(name: String): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.insertPacklist(
                name = name
            )
        }

    override suspend fun updatePacklist(id: Long, name: String): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updatePacklist(
                id = id,
                name = name
            )
        }

    override suspend fun deletePacklist(id: Long): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.deletePacklist(id)
        }

    override suspend fun duplicatePacklist(id: Long): Unit =
        withContext(ioDispatcher) {
            db.transaction {
                val original = db.packrockQueries.getPacklistById(id).executeAsOneOrNull() ?: return@transaction
                db.packrockQueries.insertPacklist(name = "${original.name} (Kopie)")
                val newPacklistId = db.packrockQueries.getPacklists().executeAsList().first().id

                db.packrockQueries.getCategoriesForPacklist(id).executeAsList().forEach { category ->
                    db.packrockQueries.insertCategory(packlistId = newPacklistId, name = category.name, sortOrder = category.sort_order)
                    val newCategoryId = db.packrockQueries.getCategoriesForPacklist(newPacklistId).executeAsList().last().id

                    db.packrockQueries.getItemsForCategory(category.id).executeAsList().forEach { item ->
                        db.packrockQueries.insertItem(categoryId = newCategoryId, text = item.text, badge = item.badge, sortOrder = item.sort_order)
                    }
                }
            }
        }

    override fun getCategoriesForPacklist(packlistId: Long): Flow<List<Category>> =
        db.packrockQueries
            .getCategoriesForPacklist(packlistId)
            .asFlow()
            .mapToList(ioDispatcher)

    override suspend fun insertCategory(packlistId: Long, name: String): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.insertCategory(
                packlistId = packlistId,
                name = name,
                sortOrder = Clock.System.now().toEpochMilliseconds()
            )
        }

    override suspend fun updateCategory(id: Long, name: String): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updateCategory(
                id = id,
                name = name
            )
        }

    override suspend fun deleteCategory(id: Long): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.deleteCategory(id)
        }

    override fun getItemsForCategory(categoryId: Long): Flow<List<Item>> =
        db.packrockQueries
            .getItemsForCategory(categoryId)
            .asFlow()
            .mapToList(ioDispatcher)

    override suspend fun insertItem(categoryId: Long, text: String, badge: String?): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.insertItem(
                categoryId = categoryId,
                text = text,
                badge = badge,
                sortOrder = Clock.System.now().toEpochMilliseconds()
            )
        }

    override suspend fun updateItem(id: Long, text: String, badge: String?): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updateItem(
                id = id,
                text = text,
                badge = badge
            )
        }

    override suspend fun updateItemChecked(id: Long, isChecked: Boolean): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updateItemChecked(
                id = id,
                isChecked = if (isChecked) 1L else 0L
            )
        }

    override suspend fun updateItemNote(id: Long, note: String?): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updateItemNote(
                id = id,
                note = note
            )
        }

    override suspend fun deleteItem(id: Long): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.deleteItem(id)
        }

    override suspend fun updateCategorySortOrder(id: Long, sortOrder: Long): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updateCategorySortOrder(
                id = id,
                sortOrder = sortOrder
            )
        }

    override suspend fun updateItemSortOrder(id: Long, sortOrder: Long): Unit =
        withContext(ioDispatcher) {
            db.packrockQueries.updateItemSortOrder(
                id = id,
                sortOrder = sortOrder
            )
        }
}