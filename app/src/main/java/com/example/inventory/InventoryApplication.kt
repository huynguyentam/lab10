package com.example.inventory

import android.app.Application
import com.example.inventory.data.InventoryDatabase
import com.example.inventory.data.ItemsRepository
import com.example.inventory.data.OfflineItemsRepository

class InventoryApplication : Application() {
    lateinit var itemsRepository: ItemsRepository

    override fun onCreate() {
        super.onCreate()
        itemsRepository = OfflineItemsRepository(InventoryDatabase.getDatabase(this).itemDao())
    }
}