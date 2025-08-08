public class InfoLogProcessor extends  LogProcessor{

    public InfoLogProcessor(LogProcessor logProcessor) {
        super(logProcessor);
    }
    public void log (int logLevel , String message) {
        if ( logLevel == INFO ) {
            System.out.println(message);
        }
        else {
            System.out.println("Log level is not info ");
            super.log(logLevel , message) ;
        }
    }



}
