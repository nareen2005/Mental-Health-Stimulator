import java.util.Scanner;
public class Executer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Hi! I'm your mental health assistant. What's your name?");
        String name=sc.nextLine();
        user user=new user(name);
        Assistance assistance=new Assistance(user);
        while(true){
            System.out.println("Check in Menu ");
            System.out.println("1. Start a new session");
            System.out.println("2. View Mood History");
            System.out.println("3. Exit");
            String ch=sc.nextLine();
            switch(ch){
                case "1":
                    assistance.startSession(sc);
                    break;
                case "2":
                     assistance.showMoodHistory();
                     break;
                case "3":
                        System.out.println("Take care! Remember, I'm always here if you need me.");
                        return ;
                default:
                    System.out.println("Wrong input. Please try again.");
                    break;
            }
        }
    }
}
