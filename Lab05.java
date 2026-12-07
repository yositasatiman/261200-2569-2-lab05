/**
 * 261200 Object-Oriented Programming - Lab 05
 * class Lab05 = แสดงการโต้ตอบระหว่างตัวละคร
 *
 * วิธีอ่านผล: แต่ละบรรทัดพิมพ์ "ค่าที่ได้" คู่กับ "(expected ...)"
 */
public class Lab05 {

    public static void main(String[] args) {

        System.out.println("===== 1) สร้างตัวละคร =====");
        MyWarrior arthur = new MyWarrior("Arthur");
        MyMage merlin = new MyMage("Merlin");
        System.out.println(arthur + "  (expected HP 150, ATK 20, SPD 5)");
        System.out.println(merlin + "  (expected HP 100, ATK 8, SPD 4, MP 30)");

        System.out.println();
        System.out.println("===== 2) ใส่ accessory =====");
        MyRing powerRing = new MyRing("Power Ring", 5);
        MyBoots swiftBoots = new MyBoots("Swift Boots", 3);
        System.out.println("ใส่ " + powerRing + " -> " + arthur.equip(powerRing) + "  (expected true)");
        System.out.println("ใส่ " + swiftBoots + " -> " + arthur.equip(swiftBoots) + "  (expected true)");
        System.out.println(arthur + "  (expected ATK 25, SPD 8)");
        MyRing ironRing = new MyRing("Iron Ring", 2);
        System.out.println("ใส่ชิ้นที่ 3 " + ironRing + " -> " + arthur.equip(ironRing) + "  (expected false ช่องเต็ม)");

        System.out.println();
        System.out.println("===== 3) Arthur โจมตีปกติ =====");
        arthur.attack(merlin);
        System.out.println("HP Merlin = " + merlin.getHp() + "  (expected 75)");

        System.out.println();
        System.out.println("===== 4) Merlin ใช้ Fireball =====");
        System.out.println("สำเร็จ? " + merlin.castFireball(arthur) + "  (expected true)");
        System.out.println("HP Arthur = " + arthur.getHp() + ", MP Merlin = " + merlin.getMana()
                + "  (expected 125, 20)");

        System.out.println();
        System.out.println("===== 5) Arthur ใช้ Power Strike =====");
        arthur.powerStrike(merlin);
        System.out.println("HP Merlin = " + merlin.getHp() + "  (expected 25, โดน 25 x 2 = 50)");

        System.out.println();
        System.out.println("===== 6) Subtype polymorphism =====");
        // ตัวแปรชนิด Character เก็บได้ทั้ง Warrior และ Mage
        Character[] party = { arthur, merlin };
        for (Character c : party) {
            // เรียก toString ของ class จริง (dynamic type) อัตโนมัติ
            System.out.println(c);
        }
        System.out.println("(expected [Warrior] Arthur HP 125 ... และ [Mage] Merlin HP 25 ... MP 20)");
    }
}
