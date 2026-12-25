package com.example.tiendaidnp.data.db

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Las líneas de pedido guardan el nombre del producto y se conservan
 * (con productId = null) cuando el producto se elimina.
 * SQLite no permite cambiar una clave foránea, por eso se recrea la tabla.
 */
val MIGRATION_5_6 = object : Migration(5, 6) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `order_items_new` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `orderId` INTEGER NOT NULL, `productId` INTEGER, `productName` TEXT NOT NULL, `quantity` INTEGER NOT NULL, `price` REAL NOT NULL, FOREIGN KEY(`orderId`) REFERENCES `orders`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`productId`) REFERENCES `products`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )")
        db.execSQL("INSERT INTO `order_items_new` (`id`, `orderId`, `productId`, `productName`, `quantity`, `price`) SELECT oi.`id`, oi.`orderId`, p.`id`, COALESCE(p.`name`, 'Producto eliminado'), oi.`quantity`, oi.`price` FROM `order_items` AS oi LEFT JOIN `products` AS p ON p.`id` = oi.`productId`")
        db.execSQL("DROP TABLE `order_items`")
        db.execSQL("ALTER TABLE `order_items_new` RENAME TO `order_items`")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_order_items_orderId` ON `order_items` (`orderId`)")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_order_items_productId` ON `order_items` (`productId`)")
    }
}
