//Taichak chaiprakarn 680610749
public class Main {
    public static void main(String[] args) {
        User john = new User("John",1954,2,18) ;
        System.out.println(john.getInfo());
        Admin nicolas = new Admin("Nicolas",1964,1,7);
        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getInfo(false));

    }
}
