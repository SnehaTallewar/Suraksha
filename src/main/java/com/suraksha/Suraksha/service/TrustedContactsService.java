package com.suraksha.Suraksha.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.suraksha.Suraksha.model.trustedContacts;
import com.suraksha.Suraksha.model.Users;
import com.suraksha.Suraksha.repository.TrustedRepository;
import com.suraksha.Suraksha.repository.UserRepository;

@Service
public class TrustedContactsService {

    @Autowired
    private TrustedRepository trustedContactRepository;

    @Autowired
    private UserRepository userRepository;
    
    
    public trustedContacts addContact(Integer userId, String contactName, String userRelationship, String contactPhone) {
        Users owner = userRepository.findById(userId).orElseThrow();

        trustedContacts contact = new trustedContacts();
        contact.setContact_name(contactName);
        contact.setUser_relationship(userRelationship);
        contact.setContact_phone(contactPhone);
        contact.setUser(owner);

        return trustedContactRepository.save(contact);
    }

    public List<trustedContacts> getContactsForUser(Integer userId) {
        Users owner = userRepository.findById(userId).orElseThrow();
        return trustedContactRepository.findByUser(owner);
    }

public boolean deleteContact(Integer contactId, Integer userId) {
    Users owner = userRepository.findById(userId)
            .orElseThrow();

    trustedContacts contact = trustedContactRepository
            .findById(contactId)
            .orElse(null);

    if (contact == null || contact.getUser() == null
            || contact.getUser().getUser_id() != owner.getUser_id()) {
        return false;
    }

    trustedContactRepository.delete(contact);
    return true;
}

}