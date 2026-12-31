package com.prat.contacts_api.controller;

import com.prat.contacts_api.models.Contact;
import com.prat.contacts_api.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService)
    {
        this.contactService = contactService;
    }
    @GetMapping
    public List<Contact> getAllContacts()
    {
        return  contactService.getAllContacts();
    }

    @GetMapping("/{id}")
    public Contact getContactById(@PathVariable Long id)
    {
        return contactService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contact createContact(@RequestBody Contact contact)
    {
        return contactService.createContact(contact);
    }

    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Long id,@RequestBody Contact contact)
    {
        return contactService.updateContact(id,contact);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteContact(@PathVariable Long id)
    {
         contactService.delete(id);
    }






}
