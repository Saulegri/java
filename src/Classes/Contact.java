package Classes;

import java.util.HashSet;
import java.util.Set;

public class Contact {
    private String name;
    private Set<String> phones = new HashSet<>();
    private Set<String> emails = new HashSet<>();

    public Contact(String name) {
        this(name,null);
    }
    public Contact(String name, String email) {
        this(name,email,0);
    }
    public Contact(String name, long phone) {
        this(name,null,phone);
    }
    public Contact(String name, String email, long phone) {
        this.name = name;
        if (email != null) {
            emails.add(email);
        }
        if (phone > 0) {
            String p = String.valueOf(phone);
            p = "+" + p.substring(0,3) + "-" + p.substring(3,6) + "-" + p.substring(6,10);
            phones.add(p);
        }
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Classes.Contact: " + name + ", phones: " + phones + ", emails: " + emails;
    }

    @Override
    public int hashCode() {
        return 31 * getName().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contact contact = (Contact) obj;
        return getName().equals(contact.getName());
    }
}
