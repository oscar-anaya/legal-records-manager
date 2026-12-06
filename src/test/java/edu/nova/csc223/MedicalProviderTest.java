/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 */

package edu.nova.csc223;

import edu.nova.csc223.models.MedicalProvider;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MedicalProviderTest {

    /**
     * Tests null pointer exception on required fields
     */
    @Test
    void testIllegalArgumentExceptionOnRequiredFields() {

        assertThrows(IllegalArgumentException.class, () -> new MedicalProvider(null, "date ordered", "provider address",
                "provider fax", "provider email", "provider notes", "provider instructions"));

    }

    /**
     * Tests to make sure the null fields get normalized to an empty string. and also tests the toString() method
     */
    @Test
    void testToStringAndNullFields() {
        MedicalProvider provider = new MedicalProvider("Patient First", "01/15/2025",
                "PatientFirst\n123 Elden St\nHerndon, VA", null, null, null, null);

        assertEquals("", provider.fax());
        assertEquals("", provider.email());
        assertEquals("", provider.notes());
        assertEquals("", provider.instructions());
        assertTrue(provider.toString().contains("Date ordered: 01/15/2025"));
        assertTrue(provider.toString().contains("123 Elden St\nHerndon, VA"));
    }
}
