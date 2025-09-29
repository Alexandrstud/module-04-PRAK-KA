package prak_4_web;

public class ReportCreater extends DocumentCreater{
    @Override
    public Document CreateDocument() {
        return new Report();
    }
}
