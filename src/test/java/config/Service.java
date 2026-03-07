package config;

public enum Service {
    REQRES,
    SELENOID;

    @Override
    public String toString() {
        return super.name().toLowerCase();
    }
}
