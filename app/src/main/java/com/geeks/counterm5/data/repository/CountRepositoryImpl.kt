package com.geeks.counterm5.data.repository


import com.geeks.counterm5.data.data_source.CountDataSource
import com.geeks.counterm5.data.mapper.toDomain
import com.geeks.counterm5.domain.model.Count
import com.geeks.counterm5.domain.repository.CountRepository

class CountRepositoryImpl(
    private val dataSource: CountDataSource
) : CountRepository {

    override fun increment(): Count {
        dataSource.increment()
        return dataSource.getCount().toDomain()
    }

    override fun decrement(): Count {
        dataSource.decrement()
        return dataSource.getCount().toDomain()
    }

    override fun reset(): Count {
        dataSource.reset()
        return dataSource.getCount().toDomain()
    }

    override fun getCount(): Count {
        return dataSource.getCount().toDomain()
    }
}
