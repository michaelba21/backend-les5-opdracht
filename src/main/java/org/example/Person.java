package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Person {
    private String name;
    private String middleName;
    private String lastName;
    private String sex;
    private int age;
    private Person mother;
    private Person father;
    private List<Person> siblings;
    private List<Person> children;
    private List<Pet> pets;

    public Person(String name, String lastName, int age, String sex) {
        this(name, null, lastName, age, sex);
    }

    public Person(String name, String middleName, String lastName, int age, String sex) {
        this.name = name;
        this.middleName = middleName;
        this.lastName = lastName;
        this.age = age;
        this.sex = sex;
        this.siblings = new ArrayList<>();
        this.children = new ArrayList<>();
        this.pets = new ArrayList<>();
    }

    public void addParents(Person mother, Person father) {
        if (mother != null && "female".equalsIgnoreCase(mother.getSex())) {
            this.mother = mother;
            mother.addChild(this);
        }
        if (father != null && "male".equalsIgnoreCase(father.getSex())) {
            this.father = father;
            father.addChild(this);
        }
    }

    public void addChild(Person child) {
        if (child != null && !children.contains(child)) {
            children.add(child);
            if ("female".equalsIgnoreCase(this.sex)) {
                child.setMother(this);
            } else if ("male".equalsIgnoreCase(this.sex)) {
                child.setFather(this);
            }
        }
    }

    public void addPet(Pet pet) {
        if (pet != null && !pets.contains(pet)) {
            pets.add(pet);
            pet.setOwner(this);
        }
    }

    public void addSibling(Person sibling) {
        if (sibling != null && !siblings.contains(sibling) && !this.equals(sibling)) {
            siblings.add(sibling);
            if (!sibling.getSiblings().contains(this)) {
                sibling.addSibling(this);
            }
        }
    }

    public List<Person> getGrandChildren() {
        List<Person> grandChildren = new ArrayList<>();
        for (Person child : children) {
            grandChildren.addAll(child.getChildren());
        }
        return grandChildren;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Person getMother() { return mother; }
    public void setMother(Person mother) { this.mother = mother; }

    public Person getFather() { return father; }
    public void setFather(Person father) { this.father = father; }

    public List<Person> getSiblings() { return new ArrayList<>(siblings); }
    public void setSiblings(List<Person> siblings) { this.siblings = new ArrayList<>(siblings); }

    public List<Person> getChildren() { return new ArrayList<>(children); }
    public void setChildren(List<Person> children) { this.children = new ArrayList<>(children); }

    public List<Pet> getPets() { return new ArrayList<>(pets); }
    public void setPets(List<Pet> pets) { this.pets = new ArrayList<>(pets); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age &&
                Objects.equals(name, person.name) &&
                Objects.equals(middleName, person.middleName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(sex, person.sex);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, middleName, lastName, sex, age);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', lastName='" + lastName + "', age=" + age + "}";
    }
}