package user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import place.House;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    
    private User user;
    private House house1;
    private House house2;
    
    @BeforeEach
    public void setUp() {
        user = new User("test@email.com", "password123");
        house1 = new House("H001", "Rua A", "admin@email.com");
        house2 = new House("H002", "Rua B", "admin@email.com");
    }
    
    @Test
    public void testUserCreation() {
        assertEquals("test@email.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("", user.getName());
    }
    
    @Test
    public void testSetName() {
        user.setName("João Silva");
        assertEquals("João Silva", user.getName());
    }
    
    @Test
    public void testSetEmail() {
        user.setEmail("newemail@test.com");
        assertEquals("newemail@test.com", user.getEmail());
    }
    
    @Test
    public void testSetPassword() {
        user.setPassword("newpassword");
        assertEquals("newpassword", user.getPassword());
    }
    
    @Test
    public void testLogin_Success() {
        assertTrue(user.login("test@email.com", "password123"));
    }
    
    @Test
    public void testLogin_WrongEmail() {
        assertFalse(user.login("wrong@email.com", "password123"));
    }
    
    @Test
    public void testLogin_WrongPassword() {
        assertFalse(user.login("test@email.com", "wrongpassword"));
    }
    
    @Test
    public void testAddHouse() {
        user.addHouse(house1);
        assertEquals(1, user.getHouseCount());
        assertTrue(user.listHouses().contains(house1.getId()));
    }
    
    @Test
    public void testAddMultipleHouses() {
        user.addHouse(house1);
        user.addHouse(house2);
        assertEquals(2, user.getHouseCount());
    }
    
    @Test
    public void testAddNullHouse() {
        user.addHouse(null);
        assertEquals(0, user.getHouseCount());
    }
    
    @Test
    public void testRemoveHouse() {
        user.addHouse(house1);
        user.addHouse(house2);
        
        user.removeHouse(house1);
        assertEquals(1, user.getHouseCount());
        assertFalse(user.listHouses().contains(house1.getId()));
    }
    
    @Test
    public void testListHouses_Sorted() {
        user.addHouse(house2);
        user.addHouse(house1);
        
        var houses = user.listHouses();
        assertEquals(2, houses.size());
        assertEquals(house1.getId(), houses.get(0)); // sorted
    }
    
    @Test
    public void testGetHouseByIndex_Valid() {
        user.addHouse(house1);
        user.addHouse(house2);
        
        String houseId = user.getHouseByIndex(1);
        assertNotNull(houseId);
        assertTrue(user.listHouses().contains(houseId));
    }
    
    @Test
    public void testGetHouseByIndex_InvalidIndex() {
        user.addHouse(house1);
        assertNull(user.getHouseByIndex(0));
        assertNull(user.getHouseByIndex(5));
    }
    
    @Test
    public void testCloneUser() {
        user.setName("João");
        user.addHouse(house1);
        
        User cloned = user.clone();
        
        assertEquals(user.getEmail(), cloned.getEmail());
        assertEquals(user.getPassword(), cloned.getPassword());
        assertEquals(user.getName(), cloned.getName());
        assertEquals(user.getHouseCount(), cloned.getHouseCount());
        
        // Verify it's a separate copy
        cloned.setName("Different");
        assertNotEquals(user.getName(), cloned.getName());
    }
}
