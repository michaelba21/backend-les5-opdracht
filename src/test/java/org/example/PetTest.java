package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PetTest {
    private Pet pet;
    private Person owner;

    @BeforeEach
    void setUp() {
        pet = new Pet("Buddy", 3, "Dog");
        owner = new Person("John", "Doe", 30, "male");
    }

    @Test
    void getName() {
        assertEquals("Buddy", pet.getName());
    }

    @Test
    void getAge() {
        assertEquals(3, pet.getAge());
    }

    @Test
    void getSpecies() {
        assertEquals("Dog", pet.getSpecies());
    }

    @Test
    void getOwner() {
        assertNull(pet.getOwner());
        pet.setOwner(owner);
        assertEquals(owner, pet.getOwner());
    }

    @Test
    void setName() {
        pet.setName("Max");
        assertEquals("Max", pet.getName());
    }

    @Test
    void setAge() {
        pet.setAge(5);
        assertEquals(5, pet.getAge());
    }

    @Test
    void setSpecies() {
        pet.setSpecies("Cat");
        assertEquals("Cat", pet.getSpecies());
    }

    @Test
    void setOwner() {
        pet.setOwner(owner);
        assertEquals(owner, pet.getOwner());
        pet.setOwner(null);
        assertNull(pet.getOwner());
    }

    @Test
    void testToString() {
        String expected = "Pet{name='Buddy', age=3, species='Dog'}";
        assertEquals(expected, pet.toString());
    }

    @Test
    void testConstructorWithoutOwner() {
        Pet newPet = new Pet("Fluffy", 2, "Rabbit");
        assertEquals("Fluffy", newPet.getName());
        assertEquals(2, newPet.getAge());
        assertEquals("Rabbit", newPet.getSpecies());
        assertNull(newPet.getOwner());
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(pet.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        assertFalse(pet.equals("Not a Pet"));
    }

    @Test
    void testEqualsWithSameObject() {
        assertTrue(pet.equals(pet));
    }

    @Test
    void testEqualsWithDifferentName() {
        Pet differentPet = new Pet("Max", 3, "Dog");
        assertFalse(pet.equals(differentPet));
    }

    @Test
    void testEqualsWithDifferentAge() {
        Pet differentPet = new Pet("Buddy", 5, "Dog");
        assertFalse(pet.equals(differentPet));
    }

    @Test
    void testEqualsWithDifferentSpecies() {
        Pet differentPet = new Pet("Buddy", 3, "Cat");
        assertFalse(pet.equals(differentPet));
    }

    @Test
    void testEqualsWithSameAttributes() {
        Pet samePet = new Pet("Buddy", 3, "Dog");
        assertTrue(pet.equals(samePet));
    }

    @Test
    void testHashCodeConsistency() {
        int initialHashCode = pet.hashCode();
        assertEquals(initialHashCode, pet.hashCode());
    }

    @Test
    void testHashCodeWithSameAttributes() {
        Pet samePet = new Pet("Buddy", 3, "Dog");
        assertEquals(pet.hashCode(), samePet.hashCode());
    }

    @Test
    void testGetName() {
    }

    @Test
    void testSetName() {
    }

    @Test
    void testGetAge() {
    }

    @Test
    void testSetAge() {
    }

    @Test
    void testGetSpecies() {
    }

    @Test
    void testSetSpecies() {
    }

    @Test
    void testGetOwner() {
    }

    @Test
    void testSetOwner() {
    }

    @Test
    void testEquals() {
    }

    @Test
    void testHashCode() {
    }

    @Test
    void testToString1() {
    }
}