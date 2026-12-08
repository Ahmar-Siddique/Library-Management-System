
package library.service;

public final class LibraryRules {

	public static final int MAX_TITLE_LENGTH = 80;

	private LibraryRules() {

    }

	public static void validateTitle(String title) {

		if (title == null || title.trim().isEmpty()) {
			throw new IllegalArgumentException("Title cannot be empty.");
	}

		if (title.length() > MAX_TITLE_LENGTH) {
			throw new IllegalArgumentException("Title is too long.");
		}
	}

}
