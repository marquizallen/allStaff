package employee_management.web.Converter;

import java.util.HashMap;
import java.util.Map;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import employee_management.web.models.EmploymentType;
import employee_management.web.models.EmploymentOptions;

@Component
public class EmploymentTypeByIdConverter implements Converter<String, EmploymentOptions> {

	private Map<String, EmploymentOptions> employmentMap = new HashMap<>();

	public EmploymentTypeByIdConverter() {
		employmentMap.put("FT", new EmploymentOptions("FT", "Full Time", EmploymentType.FULL_TIME));
		employmentMap.put("PT", new EmploymentOptions("PT", "Part Time", EmploymentType.PART_TIME));
		employmentMap.put("SEAS", new EmploymentOptions("SEAS", "Seasonal", EmploymentType.SEASONAL));
	}

	@Override
	public EmploymentOptions convert(String id) {
		return employmentMap.get(id);
	}

}
