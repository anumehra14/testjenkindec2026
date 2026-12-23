package servletfilterlistenerexample;

import jakarta.servlet.ServletContextAttributeEvent;
import jakarta.servlet.ServletContextAttributeListener;
import jakarta.servlet.annotation.*;

@WebListener
public class MyContextAttributeListener
        implements ServletContextAttributeListener {

    @Override
    public void attributeAdded( ServletContextAttributeEvent event) {

        System.out.println("Context Attribute Added: " + event.getName()   );
    }

    @Override
    public void attributeReplaced( ServletContextAttributeEvent event) {

        System.out.println("Context Attribute Replaced: " + event.getName()  );
    }

    @Override
    public void attributeRemoved(  ServletContextAttributeEvent event) {

        System.out.println( "Context Attribute Removed: " +   event.getName() );
    }
}