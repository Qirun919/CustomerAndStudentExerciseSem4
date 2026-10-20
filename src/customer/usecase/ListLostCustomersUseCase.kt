package com.example.crm.customer.usecase

import com.example.crm.customer.model.LostCustomer
import com.example.crm.customer.service.LostCustomerService

class ListLostCustomersUseCase(private val customerService: LostCustomerService) {
    fun execute(): List<LostCustomer> {
        return customerService.listLostCustomers()
    }
}
