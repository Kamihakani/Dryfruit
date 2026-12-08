package com.kashmirdryfruits.repository;
import com.kashmirdryfruits.entity.OrderItem; import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemRepository extends JpaRepository<OrderItem,Long>{}
