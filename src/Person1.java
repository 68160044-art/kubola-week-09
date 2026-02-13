public class Person1 {
    int id;
    String firstname;
    String lastname;
    int age;
    int count = 0;

    public Person1(String fn, String ln, int a) {
        firstname = fn;
        lastname = ln;
        age = a;
        count++;
        id = count;
    }

    public void show() {
        System.out.println("Id : " + id + " Name : " + firstname + " " + lastname + " Age : " + age);
    }
}
class ShowInfo {

    public static void main(String[] args) {
        Person1 p1;
        Person1 p2;
        Person1 p3;

        p1 = new Person1("nid", "kubola", 25);
        p2 = new Person1("john", "peterson", 37);


        p1.show();
        p2.show();

    }
}



