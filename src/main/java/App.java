import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld beanOne =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(beanOne.getMessage());

        HelloWorld beanTwo =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(beanTwo.getMessage());

        //Cat catBean = (Cat) applicationContext.getBean("cat");
        //Cat catBean = applicationContext.getBean("cat", Cat.class);
        Cat catBeanOne = (Cat) applicationContext.getBean("cat");
        System.out.println(catBeanOne.getName() + " : " + catBeanOne.getColor());

        Cat catBeanTwo = (Cat) applicationContext.getBean("cat");
        catBeanTwo.setName("Donald Trump");
        System.out.println(catBeanTwo.getName() + " : " + catBeanTwo.getColor());
        System.out.println(" ------ Сравнения -------");
        System.out.println("Сранения HelloWorld: " + (beanOne == beanTwo));
        System.out.println("Сранения Cat: " + (catBeanOne == catBeanTwo));

    }
}