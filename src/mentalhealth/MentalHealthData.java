/*
 * Author:  Shane Smyth
 * Shared data - holds one MoodManager for all screens
 * This is a shared instance (a simple singleton):
 * every screen uses the same MoodManager object
 */

package mentalhealth;

public class MentalHealthData {
    
    // shared instance: one MoodManager for the whole app
    // static = belongs to the class, made only once
    private static final MoodManager manager = new MoodManager();
    // getter so other classes can use it
    public static MoodManager getManager() {
        // return the shared manager
        return manager;
    }
    
}
