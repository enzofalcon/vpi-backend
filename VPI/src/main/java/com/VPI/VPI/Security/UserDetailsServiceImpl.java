package com.VPI.VPI.Security;

import com.VPI.VPI.Models.UsuarioModel;
import com.VPI.VPI.Repositories.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Optional;

@Service
@Transactional
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    IUsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       Optional<UsuarioModel> user = usuarioRepository.findByEmail(email);

       user.orElseThrow(() -> new UsernameNotFoundException("Not found: " + email));

       return user.map(MyUserDetails::new).get();
    }



}
