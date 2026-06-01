package com.moneyflow.data.repository

import com.moneyflow.data.local.dao.CategoryDao
import com.moneyflow.data.local.entity.CategoryEntity
import com.moneyflow.data.mapper.toDomain
import com.moneyflow.data.mapper.toEntity
import com.moneyflow.domain.model.Category
import com.moneyflow.domain.model.CategoryType
import com.moneyflow.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> =
        categoryDao.getAllCategories().map { it.map { entity -> entity.toDomain() } }

    override fun getCategoriesByType(type: CategoryType): Flow<List<Category>> =
        categoryDao.getCategoriesByType(type.name).map { it.map { entity -> entity.toDomain() } }

    override suspend fun getCategoryById(id: Long): Category? =
        categoryDao.getCategoryById(id)?.toDomain()

    override suspend fun addCategory(category: Category): Long =
        categoryDao.insertCategory(category.toEntity())

    override suspend fun updateCategory(category: Category) =
        categoryDao.updateCategory(category.toEntity())

    override suspend fun deleteCategory(category: Category) =
        categoryDao.deleteCategory(category.toEntity())

    override suspend fun initializeDefaultCategories() {
        val count = categoryDao.getCategoryCount()
        if (count == 0) {
            categoryDao.insertCategories(defaultCategories())
        }
    }

    private fun defaultCategories(): List<CategoryEntity> = listOf(
        // NEEDS
        CategoryEntity(name = "Comida", icon = "restaurant", color = "#FF7043", type = "NEED", isDefault = true),
        CategoryEntity(name = "Transporte", icon = "directions_car", color = "#42A5F5", type = "NEED", isDefault = true),
        CategoryEntity(name = "Servicios", icon = "electric_bolt", color = "#FFCA28", type = "NEED", isDefault = true),
        CategoryEntity(name = "Salud", icon = "favorite", color = "#EF5350", type = "NEED", isDefault = true),
        CategoryEntity(name = "Educación", icon = "school", color = "#AB47BC", type = "NEED", isDefault = true),
        CategoryEntity(name = "Alquiler", icon = "home", color = "#8D6E63", type = "NEED", isDefault = true),
        // WANTS
        CategoryEntity(name = "Delivery", icon = "delivery_dining", color = "#FF8A65", type = "WANT", isDefault = true),
        CategoryEntity(name = "Streaming", icon = "play_circle", color = "#E53935", type = "WANT", isDefault = true),
        CategoryEntity(name = "Videojuegos", icon = "sports_esports", color = "#5C6BC0", type = "WANT", isDefault = true),
        CategoryEntity(name = "Salidas", icon = "celebration", color = "#26A69A", type = "WANT", isDefault = true),
        CategoryEntity(name = "Ropa", icon = "checkroom", color = "#EC407A", type = "WANT", isDefault = true),
        CategoryEntity(name = "Viajes", icon = "flight", color = "#29B6F6", type = "WANT", isDefault = true),
        // INCOME
        CategoryEntity(name = "Salario", icon = "account_balance_wallet", color = "#66BB6A", type = "INCOME", isDefault = true),
        CategoryEntity(name = "Freelance", icon = "laptop", color = "#26C6DA", type = "INCOME", isDefault = true),
        CategoryEntity(name = "Inversiones", icon = "trending_up", color = "#FFA726", type = "INCOME", isDefault = true),
        CategoryEntity(name = "Otros", icon = "category", color = "#78909C", type = "INCOME", isDefault = true),
    )
}