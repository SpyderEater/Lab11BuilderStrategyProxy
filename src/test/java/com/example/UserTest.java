package com.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    public void testBuilder() {
        User user = User.builder()
                .name("Ivan")
                .age(25)
                .gender(Gender.MALE)
                .weight(70)
                .height(180)
                .build();
        assertEquals("Ivan", user.getName());
        assertEquals(25, user.getAge());
        assertEquals(Gender.MALE, user.getGender());
        assertEquals(70, user.getWeight());
        assertEquals(180, user.getHeight());
    }
}
