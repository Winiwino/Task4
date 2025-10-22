import java.lang.reflect.Method;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) throws Exception {

        System.out.println();
        System.out.println("Задание 1.1");

        Printable printable = () -> System.out.println("Что-то печатаем");
        printable.print();

        System.out.println();
        System.out.println("Задание 1.2");


        Predicate<String> notNull = str -> str != null;
        Predicate<String> notEmpty = str -> !str.isEmpty();
        Predicate<String> notNullAndnotEmpty = notNull.and(notEmpty);

        // проверка notNull
        System.out.println("Не null: " + notNull.test(""));
        System.out.println("Null: " + notNull.test(null));

        // проверка notEmpty
        System.out.println("Непустая строка: " + notEmpty.test("ezvznvznvzlj"));
        System.out.println("Пустая строка: " + notEmpty.test(""));

        // проверка notNullAndnotEmpty
        System.out.println("Проверяем пустую строку: " + notNullAndnotEmpty.test(""));       
        System.out.println("Проверяем null: " + notNullAndnotEmpty.test(null)); 
        
        System.out.println();
        System.out.println("Задание 1.3");

        Predicate<String> startsWithJ = s -> s.startsWith("J");
        Predicate<String> startsWithN = s -> s.startsWith("N");

        Predicate<String> endsWithA = s -> s.endsWith("A");

        Predicate<String> allTogether = (startsWithJ.or(startsWithN)).and(endsWithA);

        // проверочка
        System.out.println("Jooooooa -> " + allTogether.test("Jooooooa")); 
        System.out.println("Nooooooa -> " + allTogether.test("Nooooooa"));   
        System.out.println("Dooooooe -> " + allTogether.test("Doooooooe"));   
        System.out.println("Aoaoaoa -> " + allTogether.test("Aoaoaoa"));  
    
        System.out.println();
        System.out.println("Задание 2.1");
    
        processAnnotations(OldClass.class);
    }

    public static void processAnnotations(Class<?> c) {
  
        if (c.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx annotation = c.getAnnotation(DeprecatedEx.class);
            System.out.printf("! класс '%s' устарел – альтернатива: '%s'%n",
                    c.getName(), annotation.message());
        }

        for (Method method : c.getDeclaredMethods()) {
            if (method.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx annotation = method.getAnnotation(DeprecatedEx.class);
                System.out.printf("! метод '%s' устарел – альтернатива: '%s'%n",
                        method.getName(), annotation.message());
            }
        }
    }
}
