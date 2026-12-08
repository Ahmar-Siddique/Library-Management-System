package library.model;

public abstract class LibraryItem{

	protected int id;
	protected String title;

	private boolean available;
	
	public LibraryItem(){
		this.id=0;
		this.title="Untitled";
		this.available=true;


	}

	public LibraryItem(int id,String title){
		this.id=id;
		this.title=title;
		this.available=true;


	}
	public boolean isAvailable(){ return available;}
	public int getId(){ return id; }
	public int getTitle(){ return title; }
	
	public void setTitle(String title){this.title=title;}
	public void setAvailable(boolean available){ this.available=available;}

	public abstract String getDisplayInfo();

	public void showBasicInfo(){ System.out.println(id +" - "+title); }





}