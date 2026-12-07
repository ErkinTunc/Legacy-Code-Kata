
package re.forestier.edu.items;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {

    // ----------- Item Creation Tests -----------

    @Test
    @DisplayName("Item properties match its type")
    void testItemProperties() {
        Item item = new Item(ItemType.LOOKOUT_RING);

        assertThat(item.getName(), is("Lookout Ring"));
        assertThat(item.getDescription(), is("Prevents surprise attacks"));
        assertThat(item.getWeight(), is(0.1f));
        assertThat(item.getValue(), is(120));
    }

    @Test
    @DisplayName("All known items have valid properties")
    void testKnownItemsHaveValidProperties() {
        Map<ItemType, String> expectedNames = Map.of(
                ItemType.LOOKOUT_RING, "Lookout Ring",
                ItemType.SCROLL_OF_STUPIDITY, "Scroll of Stupidity",
                ItemType.DRAUPNIR, "Draupnir",
                ItemType.MAGIC_CHARM, "Magic Charm",
                ItemType.RUNE_STAFF_OF_CURSE, "Rune Staff of Curse",
                ItemType.COMBAT_EDGE, "Combat Edge",
                ItemType.HOLY_ELIXIR, "Holy Elixir",
                ItemType.MAGIC_BOW, "Magic Bow");

        for (ItemType type : ItemType.values()) {
            Item item = new Item(type);

            assertThat(item.getName(), is(expectedNames.get(type)));
            assertFalse(item.getDescription().isBlank());
            assertTrue(item.getWeight() >= 0.1f);
            assertTrue(item.getValue() > 0);
        }
    }

    @Test
    @DisplayName("Rejects item creation with a null type")
    void testItemWithNullType() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Item(null));
    }

}
