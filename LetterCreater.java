package prak_4_web;

public class LetterCreater extends DocumentCreater {

    @Override
    public Document CreateDocument() {
        return new Letter();
    }
}
