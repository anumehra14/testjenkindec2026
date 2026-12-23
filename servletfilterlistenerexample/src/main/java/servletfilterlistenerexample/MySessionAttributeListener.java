package servletfilterlistenerexample;
 

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebListener;
 

@WebListener
public class MySessionAttributeListener       implements HttpSessionAttributeListener {

    @Override
    public void attributeAdded(   HttpSessionBindingEvent event) 
      {

        System.out.println(   "Attribute Added: " +  event.getName() + " = " +   event.getValue()     );
    }

    @Override
    public void attributeReplaced(         HttpSessionBindingEvent event)
    {

        System.out.println(    "Attribute Replaced: " +   event.getName()       );

        System.out.println(  "Old Value: " + event.getValue()       );
    }

    @Override
    public void attributeRemoved(         HttpSessionBindingEvent event) {

        System.out.println( "Attribute Removed: " +       event.getName()       );
    }
}