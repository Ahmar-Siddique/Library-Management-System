package library.model;


import library.interfaces.Borrowable;
import library.interfaces.Searchable;
import java.time.LocalDate;
import java.util.Objects;

public class Book extends LibraryItem implements Borrowable,Searchable<String>{

	private String author;
	private final int regNumber;
	private static int bookCount=0;
	private LocalDate issueDate;

	private BookStatus status;

	public Book(){
		this(0,"Untitled","Unknown");


	}

	public Book(int id, String title){
		this(id,title,"Unknown");


	}


	public Book(int id, String title,String author){
		this(id,title);
		this.author=author;
		this.regNumber=id;
		this.issueDate=null;
		this.status=BookStatus.Available;

		bookCount++;

	}


	public String getAuthor(){return author;}
	public void setAuthor(String author){this.author=author;}
	public BookStatus getStatus(){ return status;}

	public LocalDate getIssueDate(){return issueDate;}
	public LocalDate getRegNo(){return regNumber;}

	public static int getBookCount(){return bookCount;}

	@Override

	public void borrow() {
		if (isAvailable()) {
			setAvailable(false);
			status = BookStatus.ISSUED;
			issueDate = LocalDate.now();
		}
	}


	@Override
	public void returnItem() {
		if (!isAvailable()) {
			setAvailable(true);
			status = BookStatus.AVAILABLE;
			issueDate = null;
		}
	}



	@Override
	public boolean isAvailable() {
		return super.isAvailable();
	}


	@Override
	public boolean matches(String query) {
		return query != null && (String.valueOf(getId()).equalsIgnoreCase(query) || getTitle().toLowerCase().contains(query.toLowerCase()));
    }


	public boolean matches(int searchId) {
		return getId() == searchId;
	}


	@Override
	public String getDisplayInfo() {
		return getId() + " | " + getTitle()+ " | " + author + " | " + status;
    }


	@Override
	public String toString() {
		return getDisplayInfo();
		}


	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
	}

		if (!(obj instanceof Book)) {
			return false;
	}

		Book other = (Book) obj;

		return getId() == other.getId();
	}



	@Override
	public int hashCode() {
		return Objects.hash(getId());
		}
	






}
