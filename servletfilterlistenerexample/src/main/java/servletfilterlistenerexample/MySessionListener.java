package servletfilterlistenerexample;
 

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebListener;
//Count the number of users currently logged into the application.
@WebListener
public class MySessionListener implements HttpSessionListener 
{

    private static int userCount = 0;
    @Override
    public void sessionCreated(HttpSessionEvent event) {
        userCount++;
        System.out.println("New Session Created");
        System.out.println("Online Users: " + userCount );
    }
    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        userCount--;
        System.out.println("Session Destroyed");
        System.out.println("Online Users: " + userCount   );
    }
    
    public static int getUserCount() {         return userCount;     }
}