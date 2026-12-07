package re.forestier.edu.characters;

public class Adventurer implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 10.0f;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }
}