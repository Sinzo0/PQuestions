public class Main {
    public static void main(String[] args) {

        EBook ebook = new EBook();
        PhysicalBook pbook = new PhysicalBook();

        ebook.search("Java");
        pbook.search("Java");
    }
}
