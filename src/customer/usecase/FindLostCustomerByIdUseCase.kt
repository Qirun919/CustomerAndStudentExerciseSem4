package com.example.crm.customer.usecase

import com.example.crm.customer.model.LostCustomer
import com.example.crm.customer.service.LostCustomerService

class FindLostCustomerByIdUseCase(private val customerService: LostCustomerService) {
    fun execute(id: String): LostCustomer? {
        return customerService.findLostCustomerById(id)
    }
}
