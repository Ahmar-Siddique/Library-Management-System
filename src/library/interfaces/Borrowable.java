package library.interfaces;

public interface Borrowable{

	int MAX_BORROW_DAYS=14;
	void borrow();
	void returnItem();
	boolean isAvailable();

	default String borrowingInfo(){
		return "Maximum borrowing period: "+ MAX_BORROW_DAYS + " days";

	}

	static String getPolicy(){
	
	return "Books must be returned within "+MAX_BORROW_DAYS+" days.";

	}


}