import java.util.Timer;
import java.util.TimerTask;

public class UpdateChecker {
    static void getstamp(User user1){
            String url, oldstamp, newstamp, frequency;
            url = user1.geturl();
            frequency = user1.getfrequency();
            newstamp = "923";
            oldstamp = "921";
            checkforupdate(oldstamp, newstamp, url, user1);
    }

     static void checkforupdate(String oldstamp, String newstamp, String url, User user1){
         if(!newstamp.equals(oldstamp)){
             oldstamp = newstamp;
             Notification.notificationgeneration(user1, url);
         }
     }
}
