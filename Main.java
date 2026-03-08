public class Main {
    public static void main(String[] args) {

        // ── Part 3:Create the chain
        TextFileHandler     textHandler     = new TextFileHandler();
        DocumentFileHandler documentHandler = new DocumentFileHandler();
        ImageFileHandler    imageHandler    = new ImageFileHandler();

        // Wire the chain: Text → Document → Image
        textHandler.setNextHandler(documentHandler);
        documentHandler.setNextHandler(imageHandler);
        // imageHandler has no successor — it is the end of the chain

        // ── Part 4: Create test files ─────────────────────────────────────────
        File textFile  = new File("README.txt",    "text",     "/home/docs");
        File docFile   = new File("Document.doc",  "document", "/home/docs");
        File imageFile = new File("Picture.jpg",   "image",    "/home/images");
        File audioFile = new File("Song.mp3",      "audio",    "/home/audio");

        // ── Part 4: Process files

        System.out.println("===========================================");
        System.out.println(" Chain: TextHandler → DocumentHandler → ImageHandler");
        System.out.println("===========================================\n");

        // text file → handled immediately by TextFileHandler
        System.out.println("Processing text file:");
        textHandler.process(textFile);
        System.out.println();

        // document file → skipped by Text, handled by DocumentFileHandler
        System.out.println("Processing document file:");
        textHandler.process(docFile);
        System.out.println();

        // image file → skipped by Text and Document, handled by ImageFileHandler
        System.out.println("Processing image file:");
        textHandler.process(imageFile);
        System.out.println();

        // audio file → skipped by all three handlers, no handler available
        System.out.println("Processing audio file:");
        textHandler.process(audioFile);
        System.out.println();
    }
}