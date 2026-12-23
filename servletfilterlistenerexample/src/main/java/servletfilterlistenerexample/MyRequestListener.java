package servletfilterlistenerexample;
 

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class MyRequestListener    implements ServletRequestListener {

    @Override
    public void requestInitialized(  ServletRequestEvent event) 
    {

        System.out.println( "New Request Received");
    }

    @Override
    public void requestDestroyed( ServletRequestEvent event) 
    {

        System.out.println( "Request Processing Completed"   );
    }
}
