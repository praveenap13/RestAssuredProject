package lombokUse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AppLoggerExampl {

    public static void main(String[] args) {
        log.info("Application Started");
        log.debug("Debugging details here");
        log.warn("This is a warning");
        log.error("An error occurred");
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            log.error("Exception caught: ", e);
        }

    }


}
