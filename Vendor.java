public class Vendor {
    private String name;
    private String service;

    public Vendor(String name, String service) {
        this.name = name;
        this.service = service;
    }

    public String getName() { return name; }
    public String getService() { return service; }
}