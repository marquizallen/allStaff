package employee_management;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import employee_management.Repository.Entities.ManagementAccount;
import employee_management.Repository.RepositoryInterfaces.ManagementUsersRepository;

@Configuration
public class SecurityConfig {

	/*
	 * Defines the password encoding mechanism throughout the application.
	 * 
	 * Uses BCryptPasswordEncoder to securely hash passwords before they are stored
	 * and to verify submitted passwords during authentication.
	 * 
	 */
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/*
	 * Configures the UserDetailsService used by Spring Security to retrieve user
	 * account information during authentication.
	 * 
	 * Searches for a management account using the supplied username through the
	 * ManagementUsersRepository.
	 * 
	 */
	@Bean
	public UserDetailsService userDetailsService(ManagementUsersRepository repo) {
		return username -> {
			ManagementAccount user = repo.findByUsername(username);
			if (user == null) {
				throw new UsernameNotFoundException("User " + username + "not found");
			}
			return org.springframework.security.core.userdetails.User.builder().username(user.getUsername())
					.password(user.getPassword()).build();
		};
	}

	/*
	 * Configures the application's HTTP security rules and authentication flow.
	 *
	 * Allows unauthenticated access to the root URL and styling resources.
	 * 
	 * All other requests require an authenticated user.
	 *
	 * Configures the custom login page, login processing URL, successful
	 * authentication redirect, and logout behavior.
	 *
	 * Returns the built SecurityFilterChain used by Spring Security to enforce the
	 * configured security rules.
	 */

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(
				auth -> auth.requestMatchers("/styling/**", "/").permitAll().anyRequest().authenticated())

				.formLogin(
						form -> form.loginPage("/").loginProcessingUrl("/login").defaultSuccessUrl("/dashboard", true))
				.logout(logout -> logout.logoutSuccessUrl("/").permitAll());
		return http.build();
	}

}
