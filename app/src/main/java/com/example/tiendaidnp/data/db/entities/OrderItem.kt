package com.example.tiendaidnp.data.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.tiendaidnp.data.model.Order

@Entity(
    tableName = "order_items",
    foreignKeys = [
        ForeignKey(entity = Order::class, parentColumns = ["id"], childColumns = ["orderId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ProductDB::class, parentColumns = ["id"], childColumns = ["productId"], onDelete = ForeignKey.SET_NULL)
    ],
    indices = [Index("orderId"), Index("productId")]
)
data class OrderItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val orderId: Long,
    val productId: Long?, // null si el producto fue eliminado
    val productName: String, // nombre al momento de la compra
    val quantity: Int,
    val price: Double
)