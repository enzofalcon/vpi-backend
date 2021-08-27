package com.VPI.VPI.Security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    UserDetailsService userDetailsServiceImpl;



    @Override
    public void configure(AuthenticationManagerBuilder auth) throws  Exception {
        auth.userDetailsService(userDetailsServiceImpl).passwordEncoder(passwordEncoder());

    }
  @Bean
    public PasswordEncoder passwordEncoder(){
        return  new BCryptPasswordEncoder();

    }


    @Override
    protected void configure(HttpSecurity http) throws Exception {{
        http.authorizeRequests()
            .antMatchers("/index.html", "/", "/home", "/login").permitAll()//acceso sin login
            .anyRequest().authenticated()
            .and().formLogin()
           // .and().csrf().disable();//habilita los post sin token (formularios falcificados)
            .and().csrf()//falsificacion de solicitudes entre sitios
                .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse());
            /*ver prePostEnabled para limitar el acceso a los recursos*/


    }
    }

   /*
   @Bean
   public org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder bCryptPasswordEncoder(){
       return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
   }
*/

}
