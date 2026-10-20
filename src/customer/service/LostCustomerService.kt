package com.example.crm.customer.service

import com.example.crm.customer.model.LostCustomer
import com.example.crm.customer.model.CustomerStatus

interface LostCustomerService {
    fun createLostCustomer(customer: LostCustomer): LostCustomer
    fun updateLostCustomer(customer: LostCustomer): LostCustomer
    fun findLostCustomerById(id: String): LostCustomer?
    fun listLostCustomers(): List<LostCustomer>
}


