package employee_management.web.Converter;

import java.util.HashMap;
import java.util.Map;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import employee_management.web.models.Departments;
import employee_management.web.models.DepartmentOptions;

@Component
public class DepartmentByIdConverter implements Converter<String, DepartmentOptions> {

	private Map<String, DepartmentOptions> departmentMap = new HashMap<>();

	public DepartmentByIdConverter() {
		departmentMap.put("MGMT", new DepartmentOptions("MGMT", "Management", Departments.MANAGEMENT));
		departmentMap.put("ELEC", new DepartmentOptions("ELEC", "Electronics", Departments.ELECTRONICS));
		departmentMap.put("FRONT", new DepartmentOptions("FRONT", "Front End", Departments.FRONT_END));
		departmentMap.put("HARD", new DepartmentOptions("HARD", "Hardware", Departments.HARDWARE));
		departmentMap.put("APP", new DepartmentOptions("APP", "Appliances", Departments.APPLIANCES));
		departmentMap.put("STOCK", new DepartmentOptions("STOCK", "Stock Room", Departments.STOCK_ROOM));
		departmentMap.put("CUST", new DepartmentOptions("CUST", "Custodian", Departments.CUSTODIAN));

	}

	@Override
	public DepartmentOptions convert(String id) {
		return departmentMap.get(id);
	}

}
