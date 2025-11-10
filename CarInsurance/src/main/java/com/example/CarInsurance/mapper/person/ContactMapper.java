package com.example.CarInsurance.mapper.person;

import com.example.CarInsurance.converter.dto.ContactDTO;
import com.example.CarInsurance.mapper.BaseMapper;
import com.example.CarInsurance.model.person.Contact;
import org.springframework.stereotype.Component;

@Component
public class ContactMapper implements BaseMapper<Contact, ContactDTO> {

    @Override
    public Contact dtoToEntity(ContactDTO contactDto) {
        if(contactDto == null){
            return null;
        }
        Contact contact = new Contact();
        contact.setHomePhone(contactDto.getHomePhone());
        contact.setMobilePhone(contactDto.getMobilePhone());
        contact.setEmail(contactDto.getEmail());
        return contact;
    }

    @Override
    public ContactDTO entityToDto(Contact contact) {
        if (contact==null){
            return null;
        }
        ContactDTO contactDto = new ContactDTO();
        contactDto.setHomePhone(contact.getHomePhone());
        contactDto.setMobilePhone(contact.getMobilePhone());
        contactDto.setEmail(contact.getEmail());
        return contactDto;
    }

}
