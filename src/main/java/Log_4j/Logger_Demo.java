package Log_4j;
import org.apache.logging.log4j.*;
public class Logger_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Logger log=LogManager.getLogger("Logger_Demo");
System.out.println("this is logger demo");
log.info("for info only");
log.debug("for debug");
log.error("error message");
log.warn("warning message");
log.fatal("fetal message");

	}
	
	

}
