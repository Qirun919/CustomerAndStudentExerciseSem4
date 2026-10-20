package com.example.crm.customer.service

import com.example.crm.app.Constant.CRMConstants
import com.example.crm.customer.model.LostCustomer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository
import com.example.crm.customer.repository.ILostCustomerRepository

class LostCustomerServiceImpl(private val lostCustomerRepository: ILostCustomerRepository
, private val customerRepository: ICustomerRepository
) : LostCustomerService {

    override fun createLostCustomer(lostCustomer: LostCustomer): LostCustomer {
        validateCustomer(lostCustomer)

        val customer = customerRepository.findById(lostCustomer.id);
        if (customer == null) {
            throw IllegalArgumentException("This customer doesnt exists")
        }
        if (customer.status != CustomerStatus.LOST) {
            throw IllegalArgumentException("Only LOST customer allowed")
        }


        return lostCustomerRepository.create(lostCustomer)
    }

    override fun updateLostCustomer(lostCustomer: LostCustomer): LostCustomer {
        validateCustomer(lostCustomer)


        val customer = customerRepository.findById(lostCustomer.id);
        if (customer == null) {
            throw IllegalArgumentException("This customer doesnt exists")
        }
        if (customer.status != CustomerStatus.LOST) {
            throw IllegalArgumentException("Only LOST customer allowed")
        }

        return lostCustomerRepository.update(lostCustomer)
    }

    override fun findLostCustomerById(id: String): LostCustomer? {
        val customer = lostCustomerRepository.findById(id)
            ?: throw IllegalArgumentException("Customer not found")


        return customer
    }

    override fun listLostCustomers(): List<LostCustomer> {
        return lostCustomerRepository.findAll()
    }


    private fun validateCustomer(customer: LostCustomer) {
        require(customer.id.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_ID_REQUIRED }
    }
}
