package fake.linearity.fakeaspects;

public record AspectResourceLocation(String namespace, String path) {
    public static AspectResourceLocation of(String namespace, String path) {
        return new AspectResourceLocation(namespace, path);
    }
    public String getNamespace() {
        return namespace;
    }
    public String getPath() {
        return path;
    }
}
