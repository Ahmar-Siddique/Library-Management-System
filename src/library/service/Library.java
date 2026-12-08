
package library.service;

import library.model.LibraryItem;
import library.exceptions.LibraryException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collection;
import java.util.List;

public class Library<T extends LibraryItem> {

	private final ArrayList<T> items = new ArrayList<>();

	public void add(T item) throws LibraryException {
		if (item == null) {
			throw new LibraryException("Book cannot be null.");
	}

		if (findById(item.getId()) != null) {
			throw new LibraryException("Duplicate book ID.");
	}

		items.add(item);
    }

	public boolean removeById(int id) {
		return items.removeIf(item -> item.getId() == id);
	}

	public T findById(int id) {
		for (T item : items) {
			if (item.getId() == id) {
				return item;
		}
	}

		return null;
	}

	public ArrayList<T> searchByTitle(String title) {

		ArrayList<T> results = new ArrayList<>();

		for (T item : items) {
			if (item.getTitle().toLowerCase().contains(title.toLowerCase())) {
				results.add(item);
		}
	}

		return results;
	}

	public ArrayList<T> getAll() {
		return new ArrayList<>(items);
	}

	public int count() {
		return items.size();
	}

	public long availableCount() {

	return items.stream().filter(LibraryItem::isAvailable).count();
	}

	public long issuedCount() {
		return count() - availableCount();
	}

	public void clear() {
		items.clear();
	}

	public void sortByTitle() {

	items.sort(Comparator.comparing(LibraryItem::getTitle,String.CASE_INSENSITIVE_ORDER));
	}

	public static <E extends LibraryItem> void printItems(Collection<? extends E> collection) {

		for (E item : collection) {
			System.out.println(item.getDisplayInfo());
		}
	}
	
	public static void displayAny(Collection<?> collection) {

		for (Object item : collection) {
		System.out.println(item);
		}
	}

	public void copyTo(Collection<? super T> destination) {
		destination.addAll(items);
	}

}
