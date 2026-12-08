package com.kashmirdryfruits.dto;
import java.util.List;
public class Dtos {
 public record CustomerDto(String name,String phone,String email){}
 public record AddressDto(String line1,String city,String pinCode){}
 public record OrderItemDto(Long productId,String weight,Integer quantity){}
 public record OrderRequest(CustomerDto customer,AddressDto address,List<OrderItemDto> items){}
 public record OrderResponse(String orderNumber,String status,String paymentStatus){}
}
