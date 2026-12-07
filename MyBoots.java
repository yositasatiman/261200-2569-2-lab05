/**
 * 261200 Object-Oriented Programming - Lab 05
 * class MyBoots = รองเท้า เพิ่มความเร็ว
 */
public class MyBoots extends BaseAccessory implements Boots {

    private int speedBonus;

    public MyBoots(String name, int speedBonus) {
        super(name);                                // ตั้งชื่อผ่าน BaseAccessory
        this.speedBonus = Math.max(speedBonus, 0);  // โบนัสติดลบไม่ได้
    }

    @Override
    public int getSpeedBonus() {
        return speedBonus;
    }

    @Override
    public String toString() {
        return super.toString() + " (+" + speedBonus + " SPD)";
    }
}
