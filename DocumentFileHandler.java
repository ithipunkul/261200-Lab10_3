
public class DocumentFileHandler implements Handler {
    private final String name;
    private Handler nextHandler;

    public DocumentFileHandler() {
        this.name = "DocumentFileHandler";
    }


    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }


    @Override
    public void process(File file) {
        if ("document".equalsIgnoreCase(file.getType())) {
            System.out.println("[" + name + "] Processing document file: "
                    + file.getName() + " at " + file.getPath());
        } else {
            System.out.println("[" + name + "] Cannot handle '" + file.getType()
                    + "' file. Forwarding to next handler...");
            if (nextHandler != null) {
                nextHandler.process(file);
            } else {
                System.out.println("[" + name + "] No handler available for file type: "
                        + file.getType());
            }
        }
    }
}