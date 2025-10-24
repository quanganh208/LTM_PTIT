package UDP;

import java.io.Serial;
import java.io.Serializable;

public class Book implements Serializable {
    public String id, title, author, isbn, publishDate;
    @Serial
    private static final long serialVersionUID = 20251107L;

    public Book(String id, String title, String author, String isbn, String publishDate){
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishDate = publishDate;
    }

    public void formatTitle(){
        String[] words = title.toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String s: words)
            result.append(Character.toUpperCase(s.charAt(0))).append(s.substring(1)).append(" ");

        this.title = result.toString().trim();
    }

    public void formatAuthor(){
        String[] words = author.toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder((words[0].charAt(0) + words[0].substring(1)).toUpperCase()).append(", ");
        for (int i = 1; i < words.length; i++){
            result.append(Character.toUpperCase(words[i].charAt(0))).append(words[i].substring(1)).append(" ");
        }
        this.author = result.toString().trim();
    }

    public void formatISBN(){
        this.isbn = isbn.substring(0, 3) + '-' + isbn.charAt(3) + '-' + isbn.substring(4, 6) + '-' + isbn.substring(6, 12) + '-' + isbn.charAt(12);
    }

    public void formatPublishDate(){
        String[] words = publishDate.split("-");
        this.publishDate = words[1] + "/" + words[0];
    }
}
