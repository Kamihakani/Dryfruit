package com.kashmirdryfruits.repository;
import com.kashmirdryfruits.entity.Customer; import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerRepository extends JpaRepository<Customer,Long>{}
