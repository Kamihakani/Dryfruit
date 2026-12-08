package com.kashmirdryfruits.entity;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="order_items")
public class OrderItem { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne @JoinColumn(name="order_id") private Order order; @ManyToOne @JoinColumn(name="product_id") private Product product; private Integer quantity; private String weight; @Column(precision=12,scale=2) private BigDecimal unitPrice;
 public void setOrder(Order o){order=o;} public void setProduct(Product p){product=p;} public void setQuantity(Integer q){quantity=q;} public void setWeight(String w){weight=w;} public void setUnitPrice(BigDecimal p){unitPrice=p;} }
