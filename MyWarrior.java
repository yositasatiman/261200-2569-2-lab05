/**
 * 261200 Object-Oriented Programming - Lab 05
 * class MyWarrior = นักรบ
 *
 * extends BaseCharacter -> ได้ชื่อ, HP, โจมตี, ใส่ accessory มาฟรี (ไม่ต้องเขียนซ้ำ)
 * implements Warrior    -> ต้องเขียน powerStrike เพิ่มเอง
 */
public class MyWarrior extends BaseCharacter implements Warrior {

    /**
     * สร้างนักรบ: HP 150, พลังโจมตี 20, ความเร็ว 5
     * ใช้ super(...) เรียก constructor ของ BaseCharacter แทนการตั้งค่าซ้ำ
     */
    public MyWarrior(String name) {
        super(name, 150, 20, 5);
    }

    /** โจมตีแรง 2 เท่าของพลังโจมตี */
    @Override
    public void powerStrike(Character target) {
        target.takeDamage(getAttack() * 2);
    }

    /** ต่อท้ายอาชีพจาก toString ของ BaseCharacter (super.toString) */
    @Override
    public String toString() {
        return "[Warrior] " + super.toString();
    }
}
