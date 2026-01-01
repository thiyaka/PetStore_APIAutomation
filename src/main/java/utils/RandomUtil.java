package utils;

import java.util.concurrent.ThreadLocalRandom;

public final class RandomUtil {

	private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

	// Prevent instantiation
	private RandomUtil() {
	}

	/**
	 * Generates a random alphabetic name of given length Example: Brian, Tom, Alex
	 */
	public static String generateName(int length) {

		if (length <= 0) {
			throw new IllegalArgumentException("Length must be greater than zero");
		}

		StringBuilder sb = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int index = ThreadLocalRandom.current().nextInt(ALPHABET.length());
			sb.append(ALPHABET.charAt(index));
		}

		// Capitalize first letter (name-style)
		sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));

		return sb.toString();
	}

	public static int generateid(int min, int max) {

		if (min >= max) {
			throw new IllegalArgumentException("Min must be less than Max");
		}

		return ThreadLocalRandom.current().nextInt(min, max);
	}

	public static String generateName(String property) {
		// TODO Auto-generated method stub
		return null;
	}
}
