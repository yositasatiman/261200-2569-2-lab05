/**
 * interface Mage = นักเวท (เป็น Character ด้วย)
 */
public interface Mage extends Character {

    /** mana ปัจจุบัน */
    int getMana();

    /** ใช้ mana 10 โจมตีด้วยเวท ถ้า mana ไม่พอคืน false */
    boolean castFireball(Character target);
}
