package com.prat.contacts_api.service;

import com.prat.contacts_api.models.Contact;
import com.prat.contacts_api.repository.ContactRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository contactRepository;



    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public List<Contact> getAllContacts()
    {
        return contactRepository.findAll();
    }

    public Contact getById(Long id)
    {
        return contactRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Contact not found with id " + id));
    }

    public Contact createContact(Contact contact)
    {

        try {
            return contactRepository.save(contact);
        }
        catch (DuplicateKeyException e)
        {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already in use");
        }
    }

    public Contact updateContact(Long id, Contact contact)
    {
        try {
            if (!contactRepository.update(id, contact)) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found with id " + id);
            }
        }
        catch (DuplicateKeyException e)
        {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already in use");
        }

        return getById(id);
    }

    public void delete(Long id)
    {
        if(!contactRepository.deleteById(id))
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found with id " + id);
        }
    }


}
