package com.VPI.VPI.Services;


import com.VPI.VPI.Models.UsuarioModel;
import com.VPI.VPI.Repositories.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class UsuarioService implements IUsuarioService {
    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<UsuarioModel> getAllUsuarios() {

        return usuarioRepository.findAll();
    }


    public UsuarioModel createUsuario( UsuarioModel usuario) {
        String pass = usuario.getPassWord();
        String passEncript = passwordEncoder.encode(pass);

        UsuarioModel usuarioModel = new UsuarioModel();
        usuarioModel.setEmail(usuario.getEmail());
        usuarioModel.setPassWord(passEncript);
        usuarioModel.setFirstName(usuario.getFirstName());
        usuarioModel.setLastName(usuario.getLastName());
        usuarioModel.setActive(true);
        usuarioModel.setRol(usuario.getRol());

        //return usuarioRepository.save(usuarioModel);

        return usuarioRepository.save(usuarioModel);
    }

    public UsuarioModel createUsuarioAFuego( ) {
        String pass = "1234";
        String passEncript = passwordEncoder.encode(pass);

        UsuarioModel usuarioModel = new UsuarioModel();
        usuarioModel.setEmail("Admin");
        usuarioModel.setPassWord(passEncript);
        usuarioModel.setFirstName("Admin");
        usuarioModel.setLastName("Admin");
        usuarioModel.setActive(true);
        usuarioModel.setRol(UsuarioModel.Rol.Admin);

        return usuarioRepository.save(usuarioModel);
    }


   
/*
    @RequestMapping(method = RequestMethod.GET, value = "/employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable(value = "id") Long employeeId)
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