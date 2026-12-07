package re.forestier.edu.rpg;

class Goblin implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 12.0f;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }
}   