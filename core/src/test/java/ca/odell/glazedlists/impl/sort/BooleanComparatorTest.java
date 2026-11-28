package ca.odell.glazedlists.impl.sort;

import ca.odell.glazedlists.BasicEventList;
import ca.odell.glazedlists.SortedList;

import org.junit.Test;

import static org.junit.Assert.*;

public class BooleanComparatorTest {
    @Test
    public void testComparator() {
        SortedList<Boolean> booleanList = new SortedList<>(new BasicEventList<Boolean>(), new BooleanComparator());
        booleanList.add(Boolean.TRUE);
        booleanList.add(null);
        booleanList.add(Boolean.FALSE);

        assertEquals(null, booleanList.get(0));
        assertEquals(Boolean.FALSE, booleanList.get(1));
        assertEquals(Boolean.TRUE, booleanList.get(2));
    }

    /**
     * All BooleanComparators are equal, so they must have the same hash code.
     */
    @Test
    public void testEqualsAndHashCode() {
        final BooleanComparator comparator = new BooleanComparator();
        final BooleanComparator other = new BooleanComparator();

        assertEquals(comparator, other);
        assertEquals(comparator.hashCode(), other.hashCode());
        assertNotEquals(comparator, new ComparableComparator());
        assertNotEquals(comparator, null);
    }
}
