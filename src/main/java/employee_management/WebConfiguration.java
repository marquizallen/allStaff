package employee_management;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*
 * Configures view controller mappings for handling requests that do not
 * require additional controller logic.
 */
@Configuration
public class WebConfiguration implements WebMvcConfigurer {

	public void addViewControllers(ViewControllerRegistry registry) {
		registry.addViewController("/").setViewName("logInPage");
		registry.addViewController("/login");
	}
}