package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

class PersonTest {
    private Person person;
    private Person personWithMiddleName;
    private Person mother;
    private Person father;
    private Person child;
    private Person sibling;
    private Pet pet;

    @BeforeEach
    void setUp() {
        person = new Person("John", "Doe", 30, "male");
        personWithMiddleName = new Person("Jane", "Marie", "Doe", 28, "female");
        mother = new Person("Mary", "Doe", 55, "female");
        father = new Person("Robert", "Doe", 58, "male");
        child = new Person("Alice", "Doe", 8, "female");
        sibling = new Person("Mike", "Doe", 25, "male");
        pet = new Pet("Buddy", 3, "Dog");
    }

    @Test
    void getName() {
        assertEquals("John", person.getName());
    }

    @Test
    void getMiddleName() {
        assertNull(person.getMiddleName());
        assertEquals("Marie", personWithMiddleName.getMiddleName());
    }

    @Test
    void getLastName() {
        assertEquals("Doe", person.getLastName());
    }

    @Test
    void getSex() {
        assertEquals("male", person.getSex());
        assertEquals("female", personWithMiddleName.getSex());
    }

    @Test
    void getAge() {
        assertEquals(30, person.getAge());
    }

    @Test
    void getMother() {
        assertNull(person.getMother());
        person.setMother(mother);
        assertEquals(mother, person.getMother());
    }

    @Test
    void getFather() {
        assertNull(person.getFather());
        person.setFather(father);
        assertEquals(father, person.getFather());
    }

    @Test
    void getSiblings() {
        assertTrue(person.getSiblings().isEmpty());
        person.addSibling(sibling);
        assertEquals(1, person.getSiblings().size());
        assertTrue(person.getSiblings().contains(sibling));
    }

    @Test
    void getChildren() {
        assertTrue(person.getChildren().isEmpty());
        person.addChild(child);
        assertEquals(1, person.getChildren().size());
        assertTrue(person.getChildren().contains(child));
    }

    @Test
    void getPets() {
        assertTrue(person.getPets().isEmpty());
        person.addPet(pet);
        assertEquals(1, person.getPets().size());
        assertTrue(person.getPets().contains(pet));
    }

    @Test
    void setName() {
        person.setName("Jonathan");
        assertEquals("Jonathan", person.getName());
    }

    @Test
    void setMiddleName() {
        person.setMiddleName("Michael");
        assertEquals("Michael", person.getMiddleName());
    }

    @Test
    void setLastName() {
        person.setLastName("Smith");
        assertEquals("Smith", person.getLastName());
    }

    @Test
    void setSex() {
        person.setSex("female");
        assertEquals("female", person.getSex());
    }

    @Test
    void setAge() {
        person.setAge(35);
        assertEquals(35, person.getAge());
    }

    @Test
    void setMother() {
        person.setMother(mother);
        assertEquals(mother, person.getMother());
    }

    @Test
    void setFather() {
        person.setFather(father);
        assertEquals(father, person.getFather());
    }

    @Test
    void addParents() {
        person.addParents(mother, father);
        assertEquals(mother, person.getMother());
        assertEquals(father, person.getFather());
        assertTrue(mother.getChildren().contains(person));
        assertTrue(father.getChildren().contains(person));
    }

    @Test
    void addChild() {
        person.addChild(child);
        assertTrue(person.getChildren().contains(child));
        assertEquals(person, child.getFather());
    }

    @Test
    void addChildToFemale() {
        personWithMiddleName.addChild(child);
        assertTrue(personWithMiddleName.getChildren().contains(child));
        assertEquals(personWithMiddleName, child.getMother());
    }

    @Test
    void addPet() {
        person.addPet(pet);
        assertTrue(person.getPets().contains(pet));
        assertEquals(person, pet.getOwner());
    }

    @Test
    void addSibling() {
        person.addSibling(sibling);
        assertTrue(person.getSiblings().contains(sibling));
        assertTrue(sibling.getSiblings().contains(person));
    }

    @Test
    void getGrandChildren() {
        Person grandChild = new Person("Emma", "Doe", 2, "female");
        person.addChild(child);
        child.addChild(grandChild);

        List<Person> grandChildren = person.getGrandChildren();
        assertEquals(1, grandChildren.size());
        assertTrue(grandChildren.contains(grandChild));
    }

    @Test
    void testToString() {
        String expected = "Person{name='John', lastName='Doe', age=30}";
        assertEquals(expected, person.toString());
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(person.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        assertFalse(person.equals("Not a Person"));
    }

    @Test
    void testEqualsWithSameObject() {
        assertTrue(person.equals(person));
    }

    @Test
    void testEqualsWithDifferentName() {
        Person differentPerson = new Person("Jonathan", "Doe", 30, "male");
        assertFalse(person.equals(differentPerson));
    }

    @Test
    void testEqualsWithDifferentMiddleName() {
        Person personWithMiddle = new Person("John", "Michael", "Doe", 30, "male");
        assertFalse(person.equals(personWithMiddle));
    }

    @Test
    void testEqualsWithDifferentLastName() {
        Person differentPerson = new Person("John", "Smith", 30, "male");
        assertFalse(person.equals(differentPerson));
    }

    @Test
    void testEqualsWithDifferentAge() {
        Person differentPerson = new Person("John", "Doe", 35, "male");
        assertFalse(person.equals(differentPerson));
    }

    @Test
    void testEqualsWithDifferentSex() {
        Person differentPerson = new Person("John", "Doe", 30, "female");
        assertFalse(person.equals(differentPerson));
    }

    @Test
    void testEqualsWithSameAttributes() {
        Person samePerson = new Person("John", "Doe", 30, "male");
        assertTrue(person.equals(samePerson));
    }

    @Test
    void testHashCodeConsistency() {
        int initialHashCode = person.hashCode();
        assertEquals(initialHashCode, person.hashCode());
    }

    @Test
    void testHashCodeWithSameAttributes() {
        Person samePerson = new Person("John", "Doe", 30, "male");
        assertEquals(person.hashCode(), samePerson.hashCode());
    }

    @Test
    void addParentsWithInvalidMother() {
        Person invalidMother = new Person("Invalid", "Mother", 40, "male");
        person.addParents(invalidMother, father);
        assertNull(person.getMother());
        assertNotNull(person.getFather());
    }

    @Test
    void addParentsWithInvalidFather() {
        Person invalidFather = new Person("Invalid", "Father", 42, "female");
        person.addParents(mother, invalidFather);
        assertNotNull(person.getMother());
        assertNull(person.getFather());
    }

    @Test
    void addParentsWithNullValues() {
        person.addParents(null, null);
        assertNull(person.getMother());
        assertNull(person.getFather());
    }

    @Test
    void addChildWithNull() {
        int initialChildrenCount = person.getChildren().size();
        person.addChild(null);
        assertEquals(initialChildrenCount, person.getChildren().size());
    }

    @Test
    void addChildWithExistingChild() {
        person.addChild(child);
        int childrenCount = person.getChildren().size();
        person.addChild(child);
        assertEquals(childrenCount, person.getChildren().size());
    }

    @Test
    void addPetWithNull() {
        int initialPetsCount = person.getPets().size();
        person.addPet(null);
        assertEquals(initialPetsCount, person.getPets().size());
    }

    @Test
    void addPetWithExistingPet() {
        person.addPet(pet);
        int petsCount = person.getPets().size();
        person.addPet(pet);
        assertEquals(petsCount, person.getPets().size());
    }

    @Test
    void addSiblingWithNull() {
        int initialSiblingsCount = person.getSiblings().size();
        person.addSibling(null);
        assertEquals(initialSiblingsCount, person.getSiblings().size());
    }

    @Test
    void addSiblingWithSelf() {
        int initialSiblingsCount = person.getSiblings().size();
        person.addSibling(person);
        assertEquals(initialSiblingsCount, person.getSiblings().size());
    }

    @Test
    void addSiblingWithExistingSibling() {
        person.addSibling(sibling);
        int siblingsCount = person.getSiblings().size();
        person.addSibling(sibling);
        assertEquals(siblingsCount, person.getSiblings().size());
    }

    @Test
    void getGrandChildrenWithNoChildren() {
        List<Person> grandChildren = person.getGrandChildren();
        assertTrue(grandChildren.isEmpty());
    }

    @Test
    void getGrandChildrenWithChildrenButNoGrandChildren() {
        person.addChild(child);
        List<Person> grandChildren = person.getGrandChildren();
        assertTrue(grandChildren.isEmpty());
    }

    @Test
    void testSetSiblings() {
        List<Person> newSiblings = List.of(sibling);
        person.setSiblings(newSiblings);
        assertEquals(1, person.getSiblings().size());
        assertTrue(person.getSiblings().contains(sibling));
    }

    @Test
    void testSetChildren() {
        List<Person> newChildren = List.of(child);
        person.setChildren(newChildren);
        assertEquals(1, person.getChildren().size());
        assertTrue(person.getChildren().contains(child));
    }
    @Test
    void testSetPets() {
        List<Pet> newPets = List.of(pet);
        person.setPets(newPets);
        assertEquals(1, person.getPets().size());
        assertTrue(person.getPets().contains(pet));
    }
}