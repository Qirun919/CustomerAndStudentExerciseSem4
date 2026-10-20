package com.example.crm.customer.usecase

import com.example.crm.customer.model.LostCustomer
import com.example.crm.customer.service.LostCustomerService

class UpdateLostCustomerUseCase(private val customerService: LostCustomerService) {
    fun execute(customer: LostCustomer): LostCustomer {
        return customerService.updateLostCustomer(customer)
    }
}
