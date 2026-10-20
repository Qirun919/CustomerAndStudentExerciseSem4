

package com.example.crm.customer.repository

import com.example.crm.customer.model.LostCustomer
import com.example.crm.customer.model.CustomerStatus
import java.util.concurrent.ConcurrentHashMap

class InMemoryLostCustomerRepository : ILostCustomerRepository {
    private val customers = ConcurrentHashMap<String, LostCustomer>()

    override fun create(customer: LostCustomer): LostCustomer {
        customers[customer.id] = customer
        return customer
    }

    override fun update(customer: LostCustomer): LostCustomer {
        customers[customer.id] = customer
        return customer
    }

    override fun findById(id: String): LostCustomer? {
        val customer = customers[id]

        return customers[id]
    }

    override fun findAll(): List<LostCustomer> {
        return customers.values.toList()
    }
}

