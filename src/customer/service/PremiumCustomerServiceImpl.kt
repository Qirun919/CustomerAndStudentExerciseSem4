package com.example.crm.customer.service

import com.example.crm.app.Constant.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

class PremiumCustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerService {
    override fun createCustomer(customer: Customer): Customer {
        validateCustomer(customer)
//        if (customer.status == CustomerStatus.INACTIVE) {
//            throw IllegalArgumentException("Inactive user cannot create customer")
//        }
        if (customerRepository.findById(customer.id) != null) {
            throw IllegalArgumentException("Same ID user cannot create customer again")
        }
        return customerRepository.create(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        validateCustomer(customer)
        if (!customer.isPremium) {
            throw IllegalArgumentException("Only premium customer allowed")
        }
        return customerRepository.update(customer)
    }

    override fun findCustomerById(id: String): Customer? {
        val customer = customerRepository.findById(id)
        if (customer == null ) {
            throw IllegalArgumentException("Customer not found")
        }
        if (!customer.isPremium) {
            throw IllegalArgumentException("Only premium customer allowed")
        }
        return customerRepository.findById(id)
    }

    override fun listCustomers(): List<Customer> {
        return customerRepository.findAll()
    }

    override fun listActiveCustomers(): List<Customer> {
        return customerRepository.findAllActive()
    }

    private fun validateCustomer(customer: Customer) {
        require(customer.id.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_ID_REQUIRED }
        require(customer.firstName.isNotBlank()) { CRMConstants.ERROR_FIRST_NAME_BLANK }
        require(customer.lastName.isNotBlank()) { CRMConstants.ERROR_LAST_NAME_BLANK }
        require(customer.phone.isNotBlank()) { CRMConstants.ERROR_PHONE_BLANK }
        require(customer.email.isNotBlank()) { CRMConstants.ERROR_EMAIL_BLANK }
        require(customer.status != null) { CRMConstants.ERROR_STATUS_NULL }
        require(customer.createdAt != null) { CRMConstants.ERROR_CREATED_AT_NULL }
//        require(customer.status != CustomerStatus.INACTIVE) { "Customer status cannot be INACTIVE" }
    }
}
