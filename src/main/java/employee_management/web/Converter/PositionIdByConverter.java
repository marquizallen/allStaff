package employee_management.web.Converter;

import java.util.HashMap;
import java.util.Map;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import employee_management.web.models.Positions;
import employee_management.web.models.PositionsOptions;

@Component
public class PositionIdByConverter implements Converter<String, PositionsOptions> {

	private Map<String, PositionsOptions> positionMap = new HashMap<>();

	public PositionIdByConverter() {
		positionMap.put("ASM", new PositionsOptions("ASM", "Assistant Store Manager", Positions.ASSISTANT_MANAGER));
		positionMap.put("COORD", new PositionsOptions("COORD", "Coordinator", Positions.COORDINATOR));
		positionMap.put("ASSOC", new PositionsOptions("ASSOC", "Associate", Positions.ASSOCIATE));
		positionMap.put("LEAD", new PositionsOptions("LEAD", "Lead", Positions.LEAD));
	}

	@Override
	public PositionsOptions convert(String id) {
		return positionMap.get(id);
	}

}
