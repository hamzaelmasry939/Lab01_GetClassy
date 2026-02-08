import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    Product p1, p2, p3;

    @BeforeEach
    void setUp() {
        p1 = new Product("00000A", "Pen", "Black point", 2.0);
        p2 = new Product("00000B", "Jeans", "Denim", 60.0);
        p3 = new Product("00000C", "Hoodie", "Zip up", 45.0);
    }

    @Test
    void setID() {
        p1.setID("000001");
        assertEquals("000001", p1.getID());
        p2.setID("000002");
        assertEquals("000002", p2.getID());
        p3.setID("000003");
        assertEquals("000003", p3.getID());
    }

    @Test
    void setName() {
        p1.setName("Pen");
        assertEquals("Pen", p1.getName());
        p2.setName("Jeans");
        assertEquals("Jeans", p2.getName());
        p3.setName("Hoodie");
        assertEquals("Hoodie", p3.getName());
    }

    @Test
    void setDescription() {
        p1.setDescription("Black point");
        assertEquals("Black point", p1.getDescription());
        p2.setDescription("Denim");
        assertEquals("Denim", p2.getDescription());
        p3.setDescription("Zip up");
        assertEquals("Zip up", p3.getDescription());
    }

    @Test
    void setCost() {
        p1.setCost(2.0);
        assertEquals(2.0, p1.getCost());
        p2.setCost(60.0);
        assertEquals(60.0, p2.getCost());
        p3.setCost(45.0);
        assertEquals(45.0, p3.getCost());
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
}