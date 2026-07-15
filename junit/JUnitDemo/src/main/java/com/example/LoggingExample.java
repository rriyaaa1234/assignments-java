import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//Logger factory creates logger whicg ceates logs
public class LoggingExample {
  //Create a logger for this class
  private static final Logger logger=LoggerFactory.getLogger(LoggingExample.class);
  public static void main(String [] args){
    logger.error("this si an errror essage");
    logger.warn("this is a warning message");
  }
  
}
//Before Java enters main(), it loads the class.
//Static variables are initialized first.+
