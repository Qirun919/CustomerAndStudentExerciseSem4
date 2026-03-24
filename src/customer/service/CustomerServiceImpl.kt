package com.example.crm.customer.service

import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

open class CustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerService {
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
        return customerRepository.update(customer)
    }

    override fun findCustomerById(id: String): Customer? {
        val customer = customerRepository.findById(id)
        if (customer == null) {
            throw IllegalArgumentException("Customer not found")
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
        require(customer.id.isNotBlank()) { "Customer ID cannot be blank" }
        require(customer.firstName.isNotBlank()) { "Customer firstName cannot be blank" }
        require(customer.lastName.isNotBlank()) { "Customer lastName cannot be blank" }
        require(customer.phone.isNotBlank()) { "Customer phone cannot be blank" }
        require(customer.email.isNotBlank()) { "Customer email cannot be blank" }
        require(customer.status != null) { "Customer status cannot be null" }
        require(customer.createdAt != null) { "Customer creation date cannot be null" }
//        require(customer.status != CustomerStatus.INACTIVE) { "Customer status cannot be INACTIVE" }
    }
}
