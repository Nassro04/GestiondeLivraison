package com.delivery.orders.service;

import com.delivery.orders.entity.Recipient;

import java.util.List;

public interface IRecipientService {
    Recipient createRecipient(Recipient recipient);
    Recipient getRecipientById(Long id);
    List<Recipient> getAllRecipients();
    List<Recipient> searchRecipientsByName(String name);
    Recipient updateRecipient(Long id, Recipient recipientDetails);
    void deleteRecipient(Long id);
}
