
package re.forestier.edu.rpg;

import org.junit.jupiter.api.Test;
import re.forestier.edu.rpg.Item;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {

    // ----------- Item Creation Tests -----------

    @Test
    void testItemProperties() {
        Item item = new Item(ItemType.LOOKOUT_RING);

        assertThat(item.getName(), is("Lookout Ring"));
        assertThat(item.getDescription(), is("Prevents surprise attacks"));
        assertThat(item.getWeight(), is(0.1f));
        assertThat(item.getValue(), is(120));
    }

    @Test
    void testKnownItemsHaveValidProperties() {
        for (ItemType type : ItemType.values()) {
            Item item = new Item(type);

            assertThat(item.getName(), is(type.getName()));
            assertFalse(item.getDescription().isBlank());
            assertTrue(item.getWeight() >= 0.1f);
            assertTrue(item.getValue() > 0);
        }
    }

    @Test
    void testItemWithNullType() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Item(null));
    }

}
