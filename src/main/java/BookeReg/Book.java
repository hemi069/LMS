package BookeReg;

public class Book {
	private String bKIsbn;
	
	private String author;
	private String title;
	private String yearpub;
	
	
	public Book(String bKIsbn, String author, String title, String yearpub) {
		super();
		this.bKIsbn = bKIsbn;
		this.author = author;
		this.title = title;
		this.yearpub = yearpub;
	}
	public String getbKIsbn() {
		return bKIsbn;
	}
//	public void setbKIsbn(String bKIsbn) {
//		this.bKIsbn = bKIsbn;
//	}
	public String getAuthor() {
		return author;
	}
//	public void setAuthor(String author) {
//		this.author = author;
//	}
	public String getTitle() {
		return title;
	}
//	public void setTitle(String title) {
//		this.title = title;
//	}
	public String getYearpub() {
		return yearpub;
	}
//	public void setYearpub(String yearpub) {
//		this.yearpub = yearpub;
//	}
	@Override
	public String toString() {
		return "Book [bKIsbn=" + bKIsbn + ", author=" + author + ", title=" + title + ", yearpub=" + yearpub + "]";
	}
		


}
