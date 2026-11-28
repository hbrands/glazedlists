/* Glazed Lists                                                 (c) 2003-2026 */
/* http://publicobject.com/glazedlists/                      publicobject.com,*/
/*                                                     O'Dell Engineering Ltd.*/
package ca.odell.glazedlists.impl.sort;

import org.junit.Test;

import static org.junit.Assert.*;

public class ComparableComparatorTest {

    /**
     * All ComparableComparators are equal, so they must have the same hash code.
     */
    @Test
    public void testEqualsAndHashCode() {
        final ComparableComparator comparator = new ComparableComparator();
        final ComparableComparator other = new ComparableComparator();

        assertEquals(comparator, other);
        assertEquals(comparator.hashCode(), other.hashCode());
        assertNotEquals(comparator, new BooleanComparator());
        assertNotEquals(comparator, null);
    }
}
