package com.geeks.counterm5.data.data_source

import com.geeks.counterm5.data.model.CountDto

class CountDataSource {
    private var count = 0
    private var countOfIncrement = 0
    private var countDecrement = 0
    private var typeOfOperation = 0

    fun increment (){
        count++
        countOfIncrement++
        typeOfOperation = 0
    }

    fun decrement(){
        count--
        countDecrement++
        typeOfOperation = 2
    }
    fun reset(){
        count = 0
        typeOfOperation = 3
    }

    fun getCount() = CountDto(
        count = count,
        countOfDecrement = countDecrement,
        countOfIncrement = countOfIncrement,
        typeOfOperation = typeOfOperation
    )
}