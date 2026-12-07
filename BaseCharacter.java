/**
 * 261200 Object-Oriented Programming - Lab 05
 * abstract class BaseCharacter = ส่วนที่ตัวละครทุกอาชีพทำเหมือนกัน
 *
 * ทำไมต้องมี: Warrior กับ Mage มีชื่อ, HP, โจมตี, รับดาเมจ, ใส่ accessory เหมือนกัน
 * ถ้าเขียนในแต่ละอาชีพจะได้โค้ดซ้ำ จึงรวมไว้ที่นี่ที่เดียว แล้วให้อาชีพต่างๆ extends
 *
 * เป็น abstract เพราะ "ตัวละครที่ไม่มีอาชีพ" ไม่ควรถูกสร้างขึ้นมาตรงๆ
 */
public abstract class BaseCharacter implements Character {

    // จำนวนช่อง accessory ของทุกตัวละคร (ค่าคงที่)
    public static final int MAX_ACCESSORIES = 2;

    // protected = class ลูก (MyWarrior, MyMage) ใช้ได้ แต่ข้างนอกใช้ไม่ได้
    protected String name;
    protected int hp;
    protected int baseAttack;
    protected int baseSpeed;
    protected Accessory[] accessories = new Accessory[MAX_ACCESSORIES];
    protected int accessoryCount = 0;

    /**
     * constructor ส่วนกลาง: class ลูกเรียกผ่าน super(...)
     * protected = สร้างได้เฉพาะจาก class ลูก
     */
    protected BaseCharacter(String name, int hp, int baseAttack, int baseSpeed) {
        this.name = name;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.baseSpeed = baseSpeed;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHp() {
        return hp;
    }

    /** return : true ถ้า HP มากกว่า 0 */
    public boolean isAlive() {
        return hp > 0;
    }

    /**
     * พลังโจมตี = ค่าพื้นฐาน + โบนัสจากแหวนทุกวงที่ใส่อยู่
     */
    @Override
    public int getAttack() {
        int total = baseAttack;
        for (int i = 0; i < accessoryCount; i++) {
            if (accessories[i] instanceof Ring r) {   // เฉพาะชิ้นที่เป็นแหวน
                total += r.getAttackBonus();
            }
        }
        return total;
    }

    /**
     * ความเร็ว = ค่าพื้นฐาน + โบนัสจากรองเท้าที่ใส่อยู่
     */
    @Override
    public int getSpeed() {
        int total = baseSpeed;
        for (int i = 0; i < accessoryCount; i++) {
            if (accessories[i] instanceof Boots b) {  // เฉพาะชิ้นที่เป็นรองเท้า
                total += b.getSpeedBonus();
            }
        }
        return total;
    }

    /** โจมตีปกติ: เป้าหมายเสีย HP เท่าพลังโจมตีของเรา */
    @Override
    public void attack(Character target) {
        target.takeDamage(getAttack());
    }

    /** โดนโจมตี: HP ลดลง แต่ไม่ต่ำกว่า 0 */
    @Override
    public void takeDamage(int damage) {
        hp = Math.max(hp - Math.max(damage, 0), 0);
    }

    /**
     * ใส่ accessory
     * return : false ถ้าช่องเต็ม หรือ a เป็น null
     */
    @Override
    public boolean equip(Accessory a) {
        if (a == null || accessoryCount >= MAX_ACCESSORIES) {
            return false;
        }
        accessories[accessoryCount] = a;
        accessoryCount++;
        return true;
    }

    /**
     * override toString ของ Object
     * ทำให้ System.out.println(ตัวละคร) แสดงสถานะได้เลย
     */
    @Override
    public String toString() {
        return name + " | HP " + hp + " | ATK " + getAttack() + " | SPD " + getSpeed();
    }
}
