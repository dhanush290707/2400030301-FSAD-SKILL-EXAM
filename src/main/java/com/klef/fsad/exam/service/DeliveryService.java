package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository deliveryRepository;

    // Add
    public Delivery addDelivery(Delivery delivery)
    {
        return deliveryRepository.save(delivery);
    }

    // Delete
    public String deleteDelivery(int id)
    {
        deliveryRepository.deleteById(id);
        return "Delivery Deleted Successfully";
    }
}