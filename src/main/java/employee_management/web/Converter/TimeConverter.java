package employee_management.web.Converter;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import employee_management.web.models.TimeSelection;

@Component
public class TimeConverter implements Converter<LocalTime, TimeSelection> {

	private Map<LocalTime, TimeSelection> timeMap = new HashMap<>();

	public TimeConverter() {
		timeMap.put(LocalTime.of(0, 0), new TimeSelection(LocalTime.of(0, 0), "12:00 AM"));

		timeMap.put(LocalTime.of(1, 0), new TimeSelection(LocalTime.of(1, 0), "1:00 AM"));

		timeMap.put(LocalTime.of(2, 0), new TimeSelection(LocalTime.of(2, 0), "2:00 AM"));

		timeMap.put(LocalTime.of(3, 0), new TimeSelection(LocalTime.of(3, 0), "3:00 AM"));

		timeMap.put(LocalTime.of(4, 0), new TimeSelection(LocalTime.of(4, 0), "4:00 AM"));

		timeMap.put(LocalTime.of(5, 0), new TimeSelection(LocalTime.of(5, 0), "5:00 AM"));

		timeMap.put(LocalTime.of(6, 0), new TimeSelection(LocalTime.of(6, 0), "6:00 AM"));

		timeMap.put(LocalTime.of(7, 0), new TimeSelection(LocalTime.of(7, 0), "7:00 AM"));

		timeMap.put(LocalTime.of(8, 0), new TimeSelection(LocalTime.of(8, 0), "8:00 AM"));

		timeMap.put(LocalTime.of(9, 0), new TimeSelection(LocalTime.of(9, 0), "9:00 AM"));

		timeMap.put(LocalTime.of(10, 0), new TimeSelection(LocalTime.of(10, 0), "10:00 AM"));

		timeMap.put(LocalTime.of(11, 0), new TimeSelection(LocalTime.of(11, 0), "11:00 AM"));

		timeMap.put(LocalTime.of(12, 0), new TimeSelection(LocalTime.of(12, 0), "12:00 PM"));

		timeMap.put(LocalTime.of(13, 0), new TimeSelection(LocalTime.of(13, 0), "1:00 PM"));

		timeMap.put(LocalTime.of(14, 0), new TimeSelection(LocalTime.of(14, 0), "2:00 PM"));

		timeMap.put(LocalTime.of(15, 0), new TimeSelection(LocalTime.of(15, 0), "3:00 PM"));

		timeMap.put(LocalTime.of(16, 0), new TimeSelection(LocalTime.of(16, 0), "4:00 PM"));

		timeMap.put(LocalTime.of(17, 0), new TimeSelection(LocalTime.of(17, 0), "5:00 PM"));

		timeMap.put(LocalTime.of(18, 0), new TimeSelection(LocalTime.of(18, 0), "6:00 PM"));

		timeMap.put(LocalTime.of(19, 0), new TimeSelection(LocalTime.of(19, 0), "7:00 PM"));

		timeMap.put(LocalTime.of(20, 0), new TimeSelection(LocalTime.of(20, 0), "8:00 PM"));

		timeMap.put(LocalTime.of(21, 0), new TimeSelection(LocalTime.of(21, 0), "9:00 PM"));

		timeMap.put(LocalTime.of(22, 0), new TimeSelection(LocalTime.of(22, 0), "10:00 PM"));

		timeMap.put(LocalTime.of(23, 0), new TimeSelection(LocalTime.of(23, 0), "11:00 PM"));

	}

	@Override
	public TimeSelection convert(LocalTime value) {
		return timeMap.get(value);
	}
}
