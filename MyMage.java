/**
 * 261200 Object-Oriented Programming - Lab 05
 * class MyMage = นักเวท
 *
 * extends BaseCharacter -> ได้ส่วนกลางมาฟรี
 * implements Mage       -> เพิ่ม mana และ castFireball
 */
public class MyMage extends BaseCharacter implements Mage {

    public static final int FIREBALL_COST = 10;    // mana ที่ใช้ต่อครั้ง
    public static final int FIREBALL_DAMAGE = 25;  // ดาเมจของเวท

    // mana มีเฉพาะนักเวท จึงเก็บที่นี่ ไม่ใส่ใน BaseCharacter
    private int mana;

    /**
     * สร้างนักเวท: HP 100, พลังโจมตี 8, ความเร็ว 4, mana 30
     */
    public MyMage(String name) {
        super(name, 100, 8, 4);
        this.mana = 30;
    }

    @Override
    public int getMana() {
        return mana;
    }

    /**
     * ใช้ mana 10 โจมตีด้วยเวท (ดาเมจ 25)
     * return : false ถ้า mana ไม่พอ (ไม่หัก mana และไม่โจมตี)
     */
    @Override
    public boolean castFireball(Character target) {
        if (mana < FIREBALL_COST) {
            return false;
        }
        mana -= FIREBALL_COST;
        target.takeDamage(FIREBALL_DAMAGE);
        return true;
    }

    /** เพิ่ม mana ต่อท้าย toString ของ BaseCharacter */
    @Override
    public String toString() {
        return "[Mage] " + super.toString() + " | MP " + mana;
    }
}
