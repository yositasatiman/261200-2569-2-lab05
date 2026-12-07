/**
 * 261200 Object-Oriented Programming - Lab 05
 * class MyRing = แหวน เพิ่มพลังโจมตี
 */
public class MyRing extends BaseAccessory implements Ring {

    private int attackBonus;

    public MyRing(String name, int attackBonus) {
        super(name);                                  // ตั้งชื่อผ่าน BaseAccessory
        this.attackBonus = Math.max(attackBonus, 0);  // โบนัสติดลบไม่ได้
    }

    @Override
    public int getAttackBonus() {
        return attackBonus;
    }

    @Override
    public String toString() {
        return super.toString() + " (+" + attackBonus + " ATK)";
    }
}
