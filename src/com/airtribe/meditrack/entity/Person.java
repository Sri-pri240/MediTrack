package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.Validator;

public abstract class Person extends MedicalEntity implements Searchable {
    private String name;
    private int age;
    private String phone;

    public Person(String id, String name, int age, String phone) throws InvalidDataException {
        super(id);
        setName(name);
        setAge(age);
        setPhone(phone);
    }

    public String getName() { return name; }
    public void setName(String name) throws InvalidDataException {
        Validator.validateNotEmpty(name, "Name");
        this.name = name;
    }

    public int getAge() { return age; }
    public void setAge(int age) throws InvalidDataException {
        Validator.validateAge(age);
        this.age = age;
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) throws InvalidDataException {
        Validator.validateNotEmpty(phone, "Phone");
        this.phone = phone;
    }

    @Override
    public boolean matchesKeyword(String keyword) {
        String lower = keyword.toLowerCase();
        return id.toLowerCase().contains(lower) || name.toLowerCase().contains(lower);
    }
}

