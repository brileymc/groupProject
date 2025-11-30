import java.util.ArrayList;

public class Base {

ArrayList<Book> books; //array of book items (library)


	public void addBook(Book x) {
		books.add(x);
	} // adds books to a library (in an array)

	//searching methods
	
	public ArrayList<Book> titleSearch (String title){
		ArrayList<Book> titles = new ArrayList<>();
		for (Book x : books) {
			if (x.getTitle().equalsIgnoreCase(title)) {
				titles.add(x);
			}
		}
		return titles;
	}
	public ArrayList<Book> firstLetterSearch (char a){
		ArrayList<Book> search = new ArrayList<>();
		for (Book x : books) {
			if (Character.toLowerCase(x.getTitle().charAt(0)) == Character.toLowerCase(a)) {
				search.add(x);
			}
		}
		return search;
	}
	public ArrayList<Book> authorSearch (String author){
		ArrayList<Book> authors = new ArrayList<>();
		for (Book x : books) {
			if (x.getAuthor().equalsIgnoreCase(author)) {
				authors.add(x);
			}
		}
		return authors;
	}
	public ArrayList<Book> isbnSearch (int isbn){
		ArrayList<Book> isbns = new ArrayList<>();
		for (Book x : books) {
			if (x.getISBN() == isbn) {
				isbns.add(x);
			}
		}
		return isbns;
	}
	public ArrayList<Book> yearSearch (int year){
		ArrayList<Book> years = new ArrayList<>();
		for (Book x : books) {
			if (x.getYear() == year) {
				years.add(x);
			}
		}
		return years;
	}

}
