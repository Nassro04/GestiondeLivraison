package com.delivery.orders.service;

import com.delivery.orders.entity.Recipient;
import com.delivery.orders.repository.RecipientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RecipientService implements IRecipientService {

    private final RecipientRepository recipientRepository;

    public Recipient createRecipient(Recipient recipient) {
        log.info("Creating new recipient: {}", recipient.getName());
        return recipientRepository.save(recipient);
    }

    @Transactional(readOnly = true)
    public Recipient getRecipientById(Long id) {
        return recipientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destinataire non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Recipient> getAllRecipients() {
        return recipientRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Recipient> searchRecipientsByName(String name) {
        return recipientRepository.findByNameContainingIgnoreCase(name);
    }

    public Recipient updateRecipient(Long id, Recipient recipientDetails) {
        Recipient recipient = getRecipientById(id);

        recipient.setName(recipientDetails.getName());
        recipient.setEmail(recipientDetails.getEmail());
        recipient.setPhone(recipientDetails.getPhone());
        recipient.setAddress(recipientDetails.getAddress());
        recipient.setCity(recipientDetails.getCity());
        recipient.setPostalCode(recipientDetails.getPostalCode());
        recipient.setCountry(recipientDetails.getCountry());
        recipient.setDeliveryInstructions(recipientDetails.getDeliveryInstructions());

        log.info("Updating recipient: {}", recipient.getName());
        return recipientRepository.save(recipient);
    }

    public void deleteRecipient(Long id) {
        Recipient recipient = getRecipientById(id);
        log.info("Deleting recipient: {}", recipient.getName());
        recipientRepository.delete(recipient);
    }
}
