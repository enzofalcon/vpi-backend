package com.VPI.VPI.Services;


import com.VPI.VPI.Entities.UsuarioEntity;
import com.VPI.VPI.Repositories.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

@Service

public class UsuarioService implements IUsuarioService {
    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<UsuarioEntity> getAllUsuarios() {

        return usuarioRepository.findAll();
    }


    public UsuarioEntity createUsuario(UsuarioEntity usuario) {
        String pass = usuario.getPassWord();
        String passEncript = passwordEncoder.encode(pass);

        UsuarioEntity usuarioEntity = new UsuarioEntity();
        usuarioEntity.setEmail(usuario.getEmail());
        usuarioEntity.setPassWord(passEncript);
       // usuarioEntity.setNombre(usuario.getNombre());
        //usuarioEntity.setApellido(usuario.getApellido());
       // usuarioEntity.setActive(true);
        usuarioEntity.setRol(usuario.getRol());
        //usuarioEntity.setTokenPassWord(usuario.getTokenPassWord());

        return usuarioRepository.save(usuarioEntity);
    }

    public UsuarioEntity createUsuarioAFuego( ) {
        String pass = "1234";
        String passEncript = passwordEncoder.encode(pass);
        Date currentSqlDate = new Date(System.currentTimeMillis());

        UsuarioEntity usuarioEntity = new UsuarioEntity();
        usuarioEntity.setEmail("Admin");
        usuarioEntity.setPassWord(passEncript);
        usuarioEntity.setRol(UsuarioEntity.Rol.Admin);
        usuarioEntity.setPasswordTemporal(null);
        usuarioEntity.setFecha(currentSqlDate);

        return usuarioRepository.save(usuarioEntity);
    }

    @Override
    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    @Override
    public Optional<UsuarioEntity> findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    public Optional<UsuarioEntity> findByPassWordTemporal(String passWordTemporal) {
        return usuarioRepository.findByPasswordTemporal(passWordTemporal);
    }


   
/*
    @RequestMapping(method = RequestMethod.GET, value = "/employees/{id}")
    public ResponseEntity<Employee> getEmployeeByIdsq(@PathVariable(value = "id") Long employeeId)
        throws ResourceNotFoundException {
        Employee employee = employeeRepository.findById(employeeId)
          .orElseThrow(() -> new ResourceNotFoundException("Employee not found for this id :: " + employeeId));
        return ResponseEntity.ok().body(employee);
    }
    


    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable(value = "id") Long employeeId,
         @Valid @RequestBody Employee employeeDetails) throws ResourceNotFoundException {
        Employee employee = employeeRepository.findById(employeeId)
        .orElseThrow(() -> new ResourceNotFoundException("Employee not found for this id :: " + employeeId));

        employee.setEmailId(employeeDetails.getEmailId());
        employee.setLastName(employeeDetails.getLastName());
        employee.setFirstName(employeeDetails.getFirstName());
        final Employee updatedEmployee = employeeRepository.save(employee);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/employees/{id}")
    public Map<String, Boolean> deleteEmployee(@PathVariable(value = "id") Long employeeId)
         throws ResourceNotFoundException {
        Employee employee = employeeRepository.findById(employeeId)
       .orElseThrow(() -> new ResourceNotFoundException("Employee not found for this id :: " + employeeId));

        employeeRepository.delete(employee);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return response;
    }*/
    
}