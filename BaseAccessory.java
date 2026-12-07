/**
 * 261200 Object-Oriented Programming - Lab 05
 * abstract class BaseAccessory = ส่วนที่ accessory ทุกชิ้นมีเหมือนกัน (ชื่อ)
 * Ring กับ Boots จะ extends class นี้ จะได้ไม่ต้องเขียน getName ซ้ำ
 */
public abstract class BaseAccessory implements Accessory {

    protected String name;

    protected BaseAccessory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
