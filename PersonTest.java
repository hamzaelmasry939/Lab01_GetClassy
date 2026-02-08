import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    Person p1, p2, p3;

    @BeforeEach
    void setUp() {
        p1 = new Person("00000A", "Hamza", "Elmasry", "Mr.", 1989);
        p2 = new Person("00000B", "Mo", "Adam", "Prof.", 1980);
        p3 = new Person("00000C", "Chris", "Turner", "Dr.", 1975);
    }

    @Test
    void setIDNum() {
        p1.setIDNum("000001");
        assertEquals("000001", p1.getIDNum());
        p2.setIDNum("000002");
        assertEquals("000002", p2.getIDNum());
        p3.setIDNum("000003");
        assertEquals("000003", p3.getIDNum());
    }

    @Test
    void setFirstName() {
        p1.setFirstName("Hamza");
        assertEquals("Hamza", p1.getFirstName());
        p2.setFirstName("Mo");
        assertEquals("Mo", p2.getFirstName());
        p3.setFirstName("Adam");
        assertEquals("Adam", p3.getFirstName());
    }

    @Test
    void setLastname() {
        p1.setLastname("Elmasry");
        assertEquals("Elmasry", p1.getLastname());
        p2.setLastname("Mo");
        assertEquals("Mo", p2.getLastname());
        p3.setLastname("Adam");
        assertEquals("Adam", p3.getLastname());
    }

    @Test
    void setTitle() {
        p1.setTitle("Chris");
        assertEquals("Chris", p1.getTitle());
        p2.setTitle("Adam");
        assertEquals("Adam", p2.getTitle());
        p3.setTitle("Hamza");
        assertEquals("Hamza", p3.getTitle());
    }

    @Test
    void setYOB() {
        p1.setYOB(1989);
        assertEquals(1989, p1.getYOB());
        p2.setYOB(1980);
        assertEquals(1980, p2.getYOB());
        p3.setYOB(1975);
        assertEquals(1975, p3.getYOB());
    }

    @Test
    void testToString() {
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
    }

    @Test
    void testEquals() {
        System.out.println(p1.equals(p2));
        System.out.println(p2.equals(p3));
        System.out.println(p3.equals(p1));
    }

    @Test
    void toCSV() {
        System.out.println(p1.toCSV());
        System.out.println(p2.toCSV());
        System.out.println(p3.toCSV());
    }

    @Test
    void toJSON() {
        System.out.println(p1.toJSON());
        System.out.println(p2.toJSON());
        System.out.println(p3.toJSON());
    }

    @Test
    void toXML() {
        System.out.println(p1.toXML());
        System.out.println(p2.toXML());
        System.out.println(p3.toXML());
    }

    @Test
    void fullName() {
        System.out.println(p1.fullName());
        System.out.println(p2.fullName());
        System.out.println(p3.fullName());
    }

    @Test
    void formalName() {
        System.out.println(p1.formalName());
        System.out.println(p2.formalName());
        System.out.println(p3.formalName());
    }

    @Test
    void getAge() {
        System.out.println(p1.getAge());
        System.out.println(p2.getAge());
        System.out.println(p3.getAge());
    }
}