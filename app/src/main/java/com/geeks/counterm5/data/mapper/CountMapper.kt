

package com.geeks.counterm5.data.mapper

import com.geeks.counterm5.data.model.CountDto
import com.geeks.counterm5.domain.model.Count

fun CountDto.toDomain(): Count {
    return Count(
        count = count ?: 0,
        countOfIncrement = countOfIncrement ?: 0,
        countOfDecrement = countOfDecrement ?: 0,
        typeOfOperation = typeOfOperation ?: 0
    )
}
