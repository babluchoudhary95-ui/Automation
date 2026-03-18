package com.Loggers.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4j2Demo {

	public static void main(String[] args) {
		Logger log = LogManager.getFormatterLogger();
		
		log.fatal("this is a demo fatal log");
		log.error("this is a demo error log");
		log.warn("this is a demo warn log");
		log.info("this is a demo info log");
		log.debug("this is a demo debug log");
		log.trace("this is a demo trace log");
	}

}
