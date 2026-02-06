public class User {

    private final String id;
    private final String fullName;

    public User(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }
    private String getInitialsAndSurname(String fullName) {
        String[] parts = fullName.split(" ");
        if (parts.length == 1) {
            return parts[0]; // Only one name
        } else {
            String initials = "";
            for (int i = 0; i < parts.length - 1; i++) {
                initials += parts[i].charAt(0) + ". ";
            }
            String surname = parts[parts.length - 1];
            return initials + surname;
        }
    }

}
