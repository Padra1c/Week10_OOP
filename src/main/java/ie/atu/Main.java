package ie.atu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args)
    {
        Person firstperson =  new Person();
        firstperson.setName("Padraic");
        firstperson.setAddress("Lettermore");
        firstperson.setPhoneNumber("123456");

        System.out.println(firstperson.toString());
        Customer customer = new Customer();
    }
}