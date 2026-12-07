/**
 * 261200 Object-Oriented Programming - Lab 05
 * interface Character = สิ่งที่ตัวละครทุกอาชีพต้องทำได้ (ออกแบบไว้ใน Lab 04)
 */
public interface Character {

    /** ชื่อตัวละคร */
    String getName();

    /** HP ปัจจุบัน */
    int getHp();

    /** พลังโจมตี (รวมโบนัสจาก Ring) */
    int getAttack();

    /** ความเร็ว (รวมโบนัสจาก Boots) */
    int getSpeed();

    /** โจมตีปกติ: เป้าหมายเสีย HP เท่าพลังโจมตี */
    void attack(Character target);

    /** โดนโจมตี: HP ลดลง (ไม่ต่ำกว่า 0) */
    void takeDamage(int damage);

    /** ใส่ accessory ได้สูงสุด 2 ชิ้น เต็มแล้วคืน false */
    boolean equip(Accessory a);
}
