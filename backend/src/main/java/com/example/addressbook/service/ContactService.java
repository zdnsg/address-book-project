package com.example.addressbook.service;

import com.example.addressbook.dto.ContactDto;
import com.example.addressbook.exception.AuthException;
import com.example.addressbook.exception.ResourceNotFoundException;
import com.example.addressbook.model.Contact;
import com.example.addressbook.model.User;
import com.example.addressbook.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public Page<Contact> getContacts(Long userId, String name, Pageable pageable) {
        if (name == null || name.trim().isEmpty()) {
            return contactRepository.findByUserId(userId, pageable);
        } else {
            return contactRepository.findByUserIdAndNameContaining(userId, name, pageable);
        }
    }

    public Contact createContact(Long userId, ContactDto contactDto) {
        Contact contact = new Contact();
        User user = new User();
        user.setId(userId);
        contact.setUser(user);
        contact.setName(contactDto.getName());
        contact.setPhoneNumber(contactDto.getPhoneNumber());
        contact.setEmail(contactDto.getEmail());
        contact.setAddress(contactDto.getAddress());
        return contactRepository.save(contact);
    }

    public Contact updateContact(Long userId, Long contactId, ContactDto contactDto) {
        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("联系人不存在"));

        if (!contact.getUser().getId().equals(userId)) {
            throw new AuthException(403, "无权修改此联系人");
        }

        contact.setName(contactDto.getName());
        contact.setPhoneNumber(contactDto.getPhoneNumber());
        contact.setEmail(contactDto.getEmail());
        contact.setAddress(contactDto.getAddress());
        return contactRepository.save(contact);
    }

    public void deleteContact(Long userId, Long contactId) {
        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("联系人不存在"));

        if (!contact.getUser().getId().equals(userId)) {
            throw new AuthException(403, "无权删除此联系人");
        }

        contactRepository.delete(contact);
    }
}