package com.example.spendwise_expensetrackerapp.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val amount: Double,
    val type: String,
    val category: String,
    val iconRes: Int,
    val colorHex: Long,
    val date: String,
    val time: String
)


