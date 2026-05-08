package org.ziskadev.packrock.data.repository

import kotlinx.coroutines.flow.Flow
import org.ziskadev.packrock.db.Category
import org.ziskadev.packrock.db.Item
import org.ziskadev.packrock.db.Packlist

interface PacklistRepository {

    // Packlist
    fun getPacklists(): Flow<List<Packlist>>
    fun getPacklist(id: Long): Flow<Packlist?>
    suspend fun insertPacklist(name: String)
    suspend fun updatePacklist(id: Long, name: String)
    suspend fun deletePacklist(id: Long)
    suspend fun duplicatePacklist(id: Long)

    // Category
    fun getCategoriesForPacklist(packlistId: Long): Flow<List<Category>>
    suspend fun insertCategory(packlistId: Long, name: String)
    suspend fun updateCategory(id: Long, name: String)
    suspend fun deleteCategory(id: Long)

    // Item
    fun getItemsForCategory(categoryId: Long): Flow<List<Item>>
    suspend fun insertItem(categoryId: Long, text: String, badge: String?)
    suspend fun updateItem(id: Long, text: String, badge: String?)
    suspend fun updateItemChecked(id: Long, isChecked: Boolean)
    suspend fun updateItemNote(id: Long, note: String?)
    suspend fun deleteItem(id: Long)

    // Reorder
    suspend fun updateCategorySortOrder(id: Long, sortOrder: Long)
    suspend fun updateItemSortOrder(id: Long, sortOrder: Long)
}