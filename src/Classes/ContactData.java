package Classes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ContactData {
    private static final String phoneData = """
            Marta Tamm: 3725551234
            Marta Tamm: 3725555678
            Liis Saar: 3725559012
            Karl Rebane: 3725553456
            Liis Saar: 3725557890
            Toomas Tamm: 3725552345
            Mari Kivi: 3725556789
            Peeter Kivi: 3725550123
            Anna Kadak: 3725554567
            Karl Rebane: 3725558901
            """;

    private static final String emailData = """
            Marta Tamm: marta.tamm@mail.ee
            Marta Tamm: marta.tamm@gmail.ee
            Toomas Tamm: toomas.tamm@mail.ee
            Mari Kivi: mari.kivi@mail.ee
            Peeter Kivi: peeter.kivi@mail.ee
            Anna Kadak: anna.kadak@mail.ee
            Jõhvika Jook: j6hvika.jook@mail.ee
            """;

    public static List<Classes.Contact> getData(String type) {
        List<Classes.Contact> contacts = new ArrayList<>();
        Scanner scanner = new Scanner(type.equals("phone") ? phoneData : emailData);
        while (scanner.hasNext()) {
            String[] data = scanner.nextLine().split(":");
            Arrays.asList(data).replaceAll(String::trim);
            if (type.equals("phone")) {
                contacts.add(new Classes.Contact(data[0],Long.parseLong(data[1])));
            } else if (type.equals("email")) {
                contacts.add(new Classes.Contact(data[0],data[1]));
            }
        }
        return contacts;
    }

}
