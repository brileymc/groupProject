
public class Book {

	String title;
	String author;
	int isbn;
	int year;
	
	public Book (String title, String author, int isbn, int year) {
		this.title = title;
		this.author = author;
		 this.isbn = isbn;
		 this.year = year;
	}
	
	public String getTitle () {
		return title;
	}
	public String getAuthor() {
		return author;
	}
	public int getISBN() {
		return isbn;
	}
	public int getYear() {
		return year;
	}
	
}
