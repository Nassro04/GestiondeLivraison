package com.delivery.orders.service;

import com.delivery.orders.entity.Sender;

import java.util.List;

public interface ISenderService {
    Sender createSender(Sender sender);
    Sender getSenderById(Long id);
    List<Sender> getAllSenders();
    List<Sender> searchSendersByName(String name);
    Sender updateSender(Long id, Sender senderDetails);
    void deleteSender(Long id);
}
