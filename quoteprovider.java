import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class quoteprovider {
    private static Map<String, String[]> moodQuotes = new HashMap<>();

    static {
        moodQuotes.put("happy", new String[]{
            "Happiness is not something ready made. It comes from your own actions.",
            "The purpose of our lives is to be happy."
        });
        moodQuotes.put("sad", new String[]{
            "Sadness flies away on the wings of time.",
            "Every day may not be good, but there is something good in every day."
        });
        moodQuotes.put("anxious", new String[]{
            "You don’t have to control your thoughts. You just have to stop letting them control you.",
            "Just when the caterpillar thought the world was over, it became a butterfly."
        });
        moodQuotes.put("angry", new String[]{
            "For every minute you are angry you lose sixty seconds of happiness.",
            "Anger doesn’t solve anything. It builds nothing, but it can destroy everything."
        });
        moodQuotes.put("excited", new String[]{
            "The excitement of learning separates youth from old age.",
            "Let your excitement be contagious!"
        });
        moodQuotes.put("bored", new String[]{
            "Boredom is the root of all evil—the despairing refusal to be oneself.",
            "Boredom always precedes a period of great creativity."
        });
        moodQuotes.put("stressed", new String[]{
            "The greatest weapon against stress is our ability to choose one thought over another.",
            "Keep calm and carry on."
        });
        moodQuotes.put("calm", new String[]{
            "Calm mind brings inner strength and self-confidence.",
            "Peace comes from within. Do not seek it without."
        });
        moodQuotes.put("tired", new String[]{
            "Rest when you’re weary. Refresh and renew yourself.",
            "Fatigue is the best pillow."
        });
        moodQuotes.put("motivated", new String[]{
            "The secret of getting ahead is getting started.",
            "Push yourself, because no one else is going to do it for you."
        });
    }

    public String getQuoteForMood(String mood) {
        String[] quotes = moodQuotes.get(mood.toLowerCase());
        if (quotes != null && quotes.length > 0) {
            Random rand = new Random();
            return quotes[rand.nextInt(quotes.length)];
        } else {
            return "Keep going, you're doing great!";
        }
    }
}