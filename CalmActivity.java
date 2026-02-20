public class CalmActivity {
    public void suggestExercise(String mood) {
        switch (mood.toLowerCase()) {
            case "anxious":
                breathingExercise();
                break;
            case "sad":
                gratitudeExercise();
                break;
            case "angry":
                countingExercise();
                break;
            case "tired":
                stretchExercise();
                break;
            case "confused":
                journalingExercise();
                break;
            case "stressed":
                visualizationExercise();
                break;
            case "happy":
                celebrationExercise();
                break;
            case "excited":
                creativeExercise();
                break;
            case "bored":
                learningExercise();
                break;
            case "calm":
                mindfulnessExercise();
                break;
            default:
                System.out.println("Take a moment to relax and do something you enjoy!");
        }
    }

    private void breathingExercise() {
        System.out.println("Let's do a simple breathing exercise.");
        try {
            for (int i = 0; i < 3; i++) {
                System.out.println("Breathe in... (4 seconds)");
                Thread.sleep(4000);
                System.out.println("Hold... (4 seconds)");
                Thread.sleep(4000);
                System.out.println("Breathe out... (4 seconds)");
                Thread.sleep(4000);
            }
        } catch (InterruptedException e) {
            System.out.println("Exercise interrupted.");
        }
        System.out.println("Great job! Hope you feel more relaxed now.");
    }

    private void gratitudeExercise() {
        System.out.println("Gratitude Exercise:");
        System.out.println("Think of three things you're grateful for and write them down.");
        System.out.println("Reflect on why they matter to you.");
    }

    private void countingExercise() {
        System.out.println("Counting Exercise:");
        System.out.println("Count slowly from 1 to 20, focusing on each number.");
        System.out.println("This can help calm your mind.");
    }

    private void stretchExercise() {
        System.out.println("Stretching Exercise:");
        System.out.println("Stand up and stretch your arms above your head.");
        System.out.println("Hold for 10 seconds, then relax. Repeat 3 times.");
    }

    private void journalingExercise() {
        System.out.println("Journaling Exercise:");
        System.out.println("Take a few minutes to write down your thoughts.");
        System.out.println("Sometimes putting things on paper helps clarify your mind.");
    }
    private void visualizationExercise() {
        System.out.println("Visualization Exercise:");
        System.out.println("Close your eyes and imagine a peaceful place. Focus on the details and let your stress melt away.");
    }
    private void mindfulnessExercise() {
        System.out.println("Mindfulness Exercise:");
        System.out.println("Sit quietly and focus on your breath for a few minutes. Notice how calm you feel.");
    }
    private void learningExercise() {
        System.out.println("Learning Exercise:");
        System.out.println("Try learning something new—read an article, watch a documentary, or explore a new hobby.");
    }
    private void creativeExercise() {
        System.out.println("Creative Exercise:");
        System.out.println("Channel your excitement into a creative activity like drawing, writing, or dancing.");
    }
    private void celebrationExercise() {
        System.out.println("Celebration Exercise:");
        System.out.println("Celebrate your happiness! Share your joy with a friend or treat yourself to something you love.");
    }
}