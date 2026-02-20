import java.util.Scanner;
public class MoodTracker {
    public String askMood(Scanner sc,user user){
        System.out.println("Hi "+user.getName()+", how are you feeling today?");
        System.out.println("Options:");
        String[] moods={"Happy","Sad","Anxious","Angry","Excited","Bored","Stressed","Calm", "Tired","Motivated"};
        for(int i=0;i<moods.length;i++){
            System.out.println((i+1)+". "+moods[i]);
        }
        System.out.println("Your Mood: ");
        String mood=sc.nextLine();
        return mood;
    }
    
}
