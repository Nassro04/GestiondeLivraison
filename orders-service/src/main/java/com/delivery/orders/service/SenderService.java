package com.delivery.orders.service;

import com.delivery.orders.entity.Sender;
import com.delivery.orders.repository.SenderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class SenderService implements ISenderService {

    private final SenderRepository senderRepository;

    public Sender createSender(Sender sender) {
        log.info("Creating new sender: {}", sender.getName());
        return senderRepository.save(sender);
    }

    @Transactional(readOnly = true)
    public Sender getSenderById(Long id) {
        return senderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expéditeur non trouvé avec l'ID: " + id));
    }

    @Transactional(readOnly = true)
    public List<Sender> getAllSenders() {
        return senderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Sender> searchSendersByName(String name) {
        return senderRepository.findByNameContainingIgnoreCase(name);
    }

    public Sender updateSender(Long id, Sender senderDetails) {
        Sender sender = getSenderById(id);

        sender.setName(senderDetails.getName());
        sender.setEmail(senderDetails.getEmail());
        sender.setPhone(senderDetails.getPhone());
        sender.setAddress(senderDetails.getAddress());
        sender.setCity(senderDetails.getCity());
        sender.setPostalCode(senderDetails.getPostalCode());
        sender.setCountry(senderDetails.getCountry());
        sender.setCompany(senderDetails.getCompany());

        log.info("Updating sender: {}", sender.getName());
        return senderRepository.save(sender);
    }

    public void deleteSender(Long id) {
        Sender sender = getSenderById(id);
        log.info("Deleting sender: {}", sender.getName());
        senderRepository.delete(sender);
    }
}
