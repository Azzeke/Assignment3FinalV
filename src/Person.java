import java.util.Objects;

public abstract class Person {
    private final String id;
    private String fullName;

    protected Person(String id, String fullName) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id cannot be empty");
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("fullName cannot be empty");
        this.id = id;
        this.fullName = fullName;
    }

    public final String getId() {
        return id;
    }

    public final String getFullName() {
        return fullName;
    }

    public final void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("fullName cannot be empty");
        this.fullName = fullName;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + "{id='" + id + "', fullName='" + fullName + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
