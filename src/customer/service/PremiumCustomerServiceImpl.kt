package com.example.crm.customer.service

import com.example.crm.app.Constant.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

class PremiumCustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerServiceImpl(customerRepository) {
    override fun createCustomer(customer: Customer): Customer {
//        if (customer.status == CustomerStatus.INACTIVE) {
//            throw IllegalArgumentException("Inactive user cannot create customer")
//        }
        if (customerRepository.findById(customer.id) != null) {
            throw IllegalArgumentException("Same ID user cannot create customer again")
        }
        return super.createCustomer(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        if (!customer.isPremium) {
            throw IllegalArgumentException("Only premium customer allowed")
        }
        return super.updateCustomer(customer)

    }

    override fun findCustomerById(id: String): Customer? {
        val customer = customerRepository.findById(id)
        if (customer == null ) {
            throw IllegalArgumentException("Customer not found")
        }
        if (!customer.isPremium) {
            throw IllegalArgumentException("Only premium customer allowed")
        }
        return super.findCustomerById(id)
    }

    override fun listCustomers(): List<Customer> {
        return super.listCustomers()
    }

    override fun listActiveCustomers(): List<Customer> {
        return super.listActiveCustomers()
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
