package RMI;

import java.io.Serial;
import java.io.Serializable;

public class Customer implements Serializable {
    public int id;
    public String code, name, dayOfBirth, userName;

    @Serial
    private static final long serialVersionUID = 20170711L;

    public Customer(int id, String code, String name, String dayOfBirth, String userName){
        this.id = id;
        this.code = code;
        this.name = name;
        this.dayOfBirth = dayOfBirth;
        this.userName = userName;
    }

    public void formatName(){
        String[] words = name.toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder(words[words.length - 1].toUpperCase()).append(", ");

        for (int i = 0; i < words.length - 1; i++){
            result.append(Character.toUpperCase(words[i].charAt(0))).append(words[i].substring(1)).append(" ");
        }
        this.name = result.toString().trim();
    }

    public void formatDayOfBirth(){
        String[] words = dayOfBirth.split("-");
        this.dayOfBirth = words[1] + "/" + words[0] + "/" + words[2];
    }

    public void generateUsername(){
        String[] words = name.toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length - 1; i++){
            result.append(words[i].charAt(0));
        }
        this.userName = result.append(words[words.length - 1]).toString();
    }
}
