package com.vaadin.mczapiewski.addressbook.backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vaadin.mczapiewski.addressbook.backend.dao.AddressBookDao;
import com.vaadin.mczapiewski.addressbook.backend.model.AddressBook;
import com.vaadin.mczapiewski.addressbook.backend.service.AddressBookService;

@Service
public class AddressBookServiceImpl implements AddressBookService {

    private final AddressBookDao addressBookDao;

    public AddressBookServiceImpl(AddressBookDao addressBookDao) {
        this.addressBookDao = addressBookDao;
    }

    @Override
    public List<AddressBook> getAddressBooks() {
        try {
            return addressBookDao.getAddressBooks();
        } catch (org.springframework.jdbc.BadSqlGrammarException ignored) {
            addressBookDao.createAddressBookTable();
            return List.of();
        }
    }

    @Override
    public boolean update(AddressBook addressBook) {
        return addressBookDao.update(addressBook);
    }

    @Override
    public boolean create(AddressBook addressBook) {
        return addressBookDao.create(addressBook);
    }

    @Override
    public boolean delete(int addressBookId) {
        return addressBookDao.delete(addressBookId);
    }

    @Override
    public int[] createRandomData(long dataCount) {
        return new int[0];
    }

    @Override
    public long getAddressBookRecordCount() {
        try {
            return addressBookDao.getAddressBookRecordCount();
        } catch (org.springframework.jdbc.BadSqlGrammarException ignored) {
            addressBookDao.createAddressBookTable();
            return 0L;
        }
    }
}
