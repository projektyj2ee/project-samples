package com.vaadin.mczapiewski.addressbook.backend.service;

import java.util.List;
import com.vaadin.mczapiewski.addressbook.backend.model.AddressBook;

/**
 * @author mczapiewski
 *
 */
public interface AddressBookService {

	/**
	 * Metoda testowa
	 * @return
	 */
	/**
	 * DataSource dla glownej tabeli
	 * @param fieldNames
	 * @return
	 */
	public List<AddressBook> getAddressBooks();
	
	/**
	 * @param addressBook
	 * @return
	 */
	public boolean update(AddressBook addressBook);

	public boolean create(AddressBook addressBook);

	public boolean delete(int addressBookId);
	
	/**
	 * Tworzy randomowe dane w pustej bazie
	 * @param addressBook
	 * @return
	 */
	public int[] createRandomData(long dataCount);
	
	/**
	 * Pobiera count z tabeli 'address_book'
	 * @return
	 */
	public long getAddressBookRecordCount();
	
}
