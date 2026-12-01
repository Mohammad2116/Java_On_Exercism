class Fighter {
    private static final int DEFAULT_DAMAGE = 1;
    boolean isVulnerable() {
        return true;
    }

    int getDamagePoints(Fighter fighter) {
        return DEFAULT_DAMAGE;
    }
}

class Warrior extends  Fighter {
    private static final int DAMAGE_VS_VULNERABLE = 10;
    private static final int DAMAGE_VS_NON_VULNERABLE = 6;
    @Override
    public String toString() {
        return "Fighter is a Warrior";
    }

    @Override
    boolean isVulnerable() {
        return false;
    }

    @Override
    int getDamagePoints(Fighter fighter) {
        if(fighter.isVulnerable()) {
            return DAMAGE_VS_VULNERABLE;
        }
        return DAMAGE_VS_NON_VULNERABLE;
    }
}

class Wizard extends Fighter {
    private static final int DAMAGE_VS_VULNERABLE = 12;
    private static final int DAMAGE_VS_NON_VULNERABLE = 3;
    private boolean preparedSpell = false;

    @Override
    public String toString() {
        return "Fighter is a Wizard";
    }

    @Override
    boolean isVulnerable() {
        return !preparedSpell && super.isVulnerable();
    }

    public void prepareSpell(){
        preparedSpell = true;
    }

    @Override
    int getDamagePoints(Fighter fighter) {
        return preparedSpell ? DAMAGE_VS_VULNERABLE : DAMAGE_VS_NON_VULNERABLE;
    }

}
