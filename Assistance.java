import java.util.Scanner;
public class Assistance {
    private user user;
    private CalmActivity ca;
    private quoteprovider qp;
    private MoodTracker mt;
    Assistance(user user){
        this.user = user;
        ca = new CalmActivity();
        qp = new quoteprovider();
        mt = new MoodTracker();
    }
    public void startSession(Scanner sc){
        String mood = mt.askMood(sc, user);
        System.out.println("Logging the mood history");
        user.addMoodHistory(mood);
        System.out.println("Motivational Quote:");
        System.out.println(qp.getQuoteForMood(mood));
        System.out.println("Would you like to do some exercises to help you feel better? (yes/no)");
        String ans = sc.nextLine().trim().toLowerCase();
        if(ans.equals("yes")){
            ca.suggestExercise(mood);
        } else {
            System.out.println("No worries! Remember, I'm here if you need me.");
        }
    }
    public void showMoodHistory(){
    System.out.print("Mood History: ");
    System.out.println(String.join(",",user.getMoodHistory()));
}
}