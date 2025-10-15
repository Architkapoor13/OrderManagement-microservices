package com.order.order_service.services;

import com.order.order_service.dto.OrderDto;
import com.order.order_service.entities.OrderEntity;
import com.order.order_service.repositories.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.convert.JMoleculesConverters;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;

    public OrderService(OrderRepository orderRepository, ModelMapper modelMapper) {
        this.orderRepository = orderRepository;
        this.modelMapper = modelMapper;
    }

    public List<OrderDto> getAllOrders(){
        List<OrderEntity> orders = orderRepository.findAll();
        return orders.stream().map(orderEntity -> modelMapper.map(orderEntity, OrderDto.class)).toList();
    }

    public OrderDto getOrderById(Long id){
        Optional<OrderEntity> order = orderRepository.findById(id);
        return order.map(orderEntity -> modelMapper.map(orderEntity, OrderDto.class))
                .orElseThrow(()->new RuntimeException("Invalid Id"));
    }
}
