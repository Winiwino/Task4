@DeprecatedEx(message = "Используйте класс NewClass")
public class OldClass {

    @DeprecatedEx(message = "Используйте метод newMethod()")
    public void OldMethod() {
        System.out.println("старый метод!!!!!!!!!!!!!!");
    }

    public void normalMethod() {
        System.out.println("нормальный метод рабочий");
    }
}
