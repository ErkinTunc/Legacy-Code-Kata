package re.forestier.edu.characters;

public class Dwarf implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 8.0f;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }
}