package com.geeks.counterm5.domain.repository

import com.geeks.counterm5.domain.model.Count

interface CountRepository {
    fun increment(): Count
    fun decrement(): Count
    fun reset(): Count
    fun getCount(): Count
}
