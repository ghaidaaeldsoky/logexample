package ghaidaa.com.logexample;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    private static final Logger logger = LoggerFactory.getLogger(HelloController.class);

    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "Ghaidaa") String name) {
        System.out.println(">>> HELLO endpoint called with name=" + name);
        MDC.put("name", name);
    try {
        logger.error("greeting requested (error-level test)"); 
        logger.info("greeting requested");
        return "Hello " + name;
    } finally {
        MDC.remove("name");
    }
        // logger.info("greeting requested", kv("name", name));
        // return "Hello " + name;
    }

    private Object kv(String k, String v) {
        // helper for structured message fields if needed (optional)
        return null;
    }
}
