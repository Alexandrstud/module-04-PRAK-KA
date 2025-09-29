package prak_4_web;

public class Resumecreater extends DocumentCreater{

    @Override
    public Document CreateDocument() {
        return new Resume();
    }
}
