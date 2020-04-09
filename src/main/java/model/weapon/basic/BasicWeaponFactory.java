package model.weapon.basic;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

import model.weapon.basic.BasicWeapon.StandardProjectileTemplate;
import utilities.exception.IllegalInitializationException;

/**
 * Models a factory of BasicWeapon, capable of building different variants of BasicWeapon.
 */
public class BasicWeaponFactory {

    private static final Map<BasicWeaponVariant, BasicWeapon> BASICWEAPON_TABLE = new EnumMap<>(BasicWeaponVariant.class);

    static {
        initializeData();
    }

    /**
     * Returns a BasicWeapon with the properties associated to the specified variant. 
     * @param variant : the specified variant of BasicWeapon.
     * @return a BasicWeapon with the properties associated to the specified variant. 
     */
    public BasicWeapon build(final BasicWeaponVariant variant) {
        return BASICWEAPON_TABLE.get(variant);
    }

    /**
     * Initialises the tables that map each BasicWeaponVariant to their respective BasicWeapon.
     */
    //TODO: @SuppressWarnings("checkstyle:magicnumber"), maybe modifying .checkstyle
    private static void initializeData() {
        BASICWEAPON_TABLE.putAll(Map.ofEntries(
                /*BasicWeapon(StandardProjectileTemplate(speed, radius, damage), rateOfFire)*/
                Map.entry(BasicWeaponVariant.DEFAULT_WEAPON, new BasicWeapon()),
                Map.entry(BasicWeaponVariant.SLOW_HARD_HITTER, new BasicWeapon(new StandardProjectileTemplate(1, 0.4, 60), 80)),
                Map.entry(BasicWeaponVariant.FAST_SOFT_HITTER, new BasicWeapon(new StandardProjectileTemplate(2.5, 0.4, 15), 6))
        ));
        if (!BASICWEAPON_TABLE.keySet().containsAll(Set.of(BasicWeaponVariant.values()))) {
            throw new IllegalInitializationException("BasicWeaponFactory.initializeData: the basic weapon table doesn't have a key for each possible basic weapon variant.");
        }
    }

    public enum BasicWeaponVariant {
        /**Refers to a BasicWeapon with default properties.*/
        DEFAULT_WEAPON,

        /**Refers to a BasicWeapon that shoots slowly but has projectiles with high damage.*/
        SLOW_HARD_HITTER,

        /**Refers to a BasicWeapon that shoots fast but has projectiles with low damage.*/
        FAST_SOFT_HITTER
    }
}
