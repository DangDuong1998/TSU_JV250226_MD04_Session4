package com.example.session04.service;

import com.example.session04.model.entity.OrderDetail;
import com.example.session04.repository.OrderDetailRepository;
import com.example.session04.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderDetailService {
    @Autowired
    private OrderDetailRepository orderDetailRepository;

    public void save(OrderDetail orderDetail) {
        orderDetailRepository.save(orderDetail);
    }
}
