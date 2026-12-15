package employee_management.web.models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

import lombok.Data;

@Data
public class Schedule {
	private LocalDate date;

	public Schedule(LocalDate date) {
		this.date = date;
	}

	public String getDayName() {
		return date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

	}

	public String getDisplayDate() {
		return date.format(DateTimeFormatter.ofPattern("MM/dd"));
	}

	public int getMonth() {
		return date.getMonthValue();
	}

	public int getDay() {
		return date.getDayOfMonth();
	}

	public int getYear() {
		return date.getYear();
	}

}
