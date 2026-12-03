package helpers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Process {
	private static DateTimeFormatter fmTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	private static final StringBuilder sb = new StringBuilder(5);

	private Process() {
	}

	public static String formatTime(int minutes, int seconds) {
		sb.setLength(0);
		if (minutes < 10) {
			sb.append('0');
		}
		sb.append(minutes);
		sb.append(':');
		if (seconds < 10) {
			sb.append('0');
		}
		sb.append(seconds);
		return sb.toString();
	}

	public static int formatMinutes(String formatTime) {
		return Integer.parseInt(formatTime.substring(0, 2));
	}

	public static int formatSeconds(String formatTime) {
		return Integer.parseInt(formatTime.substring(3));
	}

	public static String getDateTimeFomat() {
		return LocalDateTime.now().format(Process.fmTimeFormatter);
	}

}
