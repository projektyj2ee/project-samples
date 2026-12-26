package com.vaadin.mczapiewski.addressbook.ui;

import java.util.List;
import java.util.Locale;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import com.vaadin.mczapiewski.addressbook.backend.model.AddressBook;
import com.vaadin.mczapiewski.addressbook.backend.service.AddressBookService;

@Route("")
public class AddressbookView extends VerticalLayout {

    private final AddressBookService service;
    private final Grid<AddressBook> grid = new Grid<>(AddressBook.class, false);
    private final TextField search = new TextField("Search");
    private final TextField fname = new TextField("First name");
    private final TextField lname = new TextField("Last name");
    private final TextField company = new TextField("Company");
    private final Binder<AddressBook> binder = new Binder<>(AddressBook.class);
    private AddressBook selected;

    public AddressbookView(AddressBookService service) {
        this.service = service;
        setSizeFull();

        grid.addColumn(AddressBook::getId).setHeader("ID").setAutoWidth(true);
        grid.addColumn(AddressBook::getFname).setHeader("First name").setAutoWidth(true);
        grid.addColumn(AddressBook::getLname).setHeader("Last name").setAutoWidth(true);
        grid.addColumn(AddressBook::getCompany).setHeader("Company").setFlexGrow(1);
        grid.setSizeFull();
        grid.asSingleSelect().addValueChangeListener(event -> edit(event.getValue()));

        search.setPlaceholder("Name or company");
        search.setClearButtonVisible(true);
        search.addValueChangeListener(event -> refresh());

        binder.forField(fname).asRequired().bind(AddressBook::getFname, AddressBook::setFname);
        binder.forField(lname).asRequired().bind(AddressBook::getLname, AddressBook::setLname);
        binder.forField(company).bind(AddressBook::getCompany, AddressBook::setCompany);

        Button newButton = new Button("New", event -> edit(new AddressBook("", "", "")));
        Button saveButton = new Button("Save", event -> save());
        Button deleteButton = new Button("Delete", event -> delete());

        HorizontalLayout actions = new HorizontalLayout(search, newButton, saveButton, deleteButton);
        HorizontalLayout form = new HorizontalLayout(fname, lname, company);
        add(actions, form, grid);
        refresh();
    }

    private void refresh() {
        String needle = search.getValue().trim().toLowerCase(Locale.ROOT);
        List<AddressBook> contacts = service.getAddressBooks().stream()
                .filter(contact -> needle.isEmpty()
                        || String.valueOf(contact.getFname()).toLowerCase(Locale.ROOT).contains(needle)
                        || String.valueOf(contact.getLname()).toLowerCase(Locale.ROOT).contains(needle)
                        || String.valueOf(contact.getCompany()).toLowerCase(Locale.ROOT).contains(needle))
                .toList();
        grid.setItems(contacts);
    }

    private void edit(AddressBook contact) {
        selected = contact;
        if (contact == null) {
            binder.readBean(new AddressBook("", "", ""));
        } else {
            binder.readBean(contact);
        }
    }

    private void save() {
        if (selected == null) {
            Notification.show("Select or create a contact");
            return;
        }
        if (!binder.writeBeanIfValid(selected)) {
            return;
        }
        boolean saved = selected.getId() == null
                ? service.create(selected)
                : service.update(selected);
        if (saved) {
            Notification.show("Contact saved");
            refresh();
        } else {
            Notification.show("Could not save contact");
        }
    }

    private void delete() {
        if (selected == null || selected.getId() == null) {
            Notification.show("Select a saved contact");
            return;
        }
        if (service.delete(selected.getId())) {
            Notification.show("Contact deleted");
            edit(null);
            refresh();
        } else {
            Notification.show("Could not delete contact");
        }
    }
}
