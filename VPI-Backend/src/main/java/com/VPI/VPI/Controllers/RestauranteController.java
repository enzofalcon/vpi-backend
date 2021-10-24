package com.VPI.VPI.Controllers;

import com.VPI.VPI.Dtos.*;
import com.VPI.VPI.Services.IClienteService;
import com.VPI.VPI.Services.IRestauranteService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping(value = "/restaurante")
@Api( tags = "Restaurante")
public class RestauranteController{

    @Autowired
    IRestauranteService restauranteService;
    @Autowired
    IClienteService clienteService ;

    @PostMapping("/altaAgregado")
    public ResponseEntity<?> altaAgregado (@RequestBody AltaAgregadoDto agregadoDto){
        String idRest = agregadoDto.getRestaurante();
        restauranteService.altaAgregado(agregadoDto,idRest);
        return new ResponseEntity(HttpStatus.OK);
    }
    @PostMapping("abrirCerrar")
    public ResponseEntity<?> abrirCerrarRestaurante(@RequestBody AbiertoDto abiertoDto){

        return new ResponseEntity(this.restauranteService.abrirCerrar(abiertoDto),HttpStatus.OK);
    }

    @GetMapping("/getPedidos")
    public List<PedidoDto> getPedidos(String idRestaurante) {
        return restauranteService.pedidoByRestaurante(idRestaurante);
    }

    @PostMapping("/pagoEnEfectivo")
    public ResponseEntity<?> pagoEnEfectivo(@RequestBody Integer idPedido) {
        restauranteService.pagoEnEfectivo(idPedido);
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("confirmarPedido")
    public ResponseEntity<?> confirmarPedido(@RequestBody ConfirmarPedidoDto confirmarPedidoDto){
        restauranteService.confirmarPedido(confirmarPedidoDto.getIdPedido(),confirmarPedidoDto.getTiempoE());
        return new ResponseEntity(HttpStatus.OK);
    }
    @PostMapping("/aceptarReclamo")
    public ResponseEntity<?> aceptarReclamo(@RequestBody AceptaReclamoDto aceptaReclamoDto) {
        restauranteService.aceptarReclamo(aceptaReclamoDto.getIdReclamo(), aceptaReclamoDto.getTipo());
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("/rechazarReclamo")
    public ResponseEntity<?> rechazarReclamo (@Valid @RequestBody RechazoReclamoDto rechazoReclamoDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        restauranteService.rechazarReclamo(rechazoReclamoDto.getIdReclamo(),rechazoReclamoDto.getMotivoRechazo());
        return new ResponseEntity(HttpStatus.OK);
    }

    @GetMapping("/getPedidosPendientes")
    public List<PedidoDto> getPedidosPendientes(String idRestaurante) {
        return restauranteService.pedidosPendienteRestaurante(idRestaurante);
    }
    @PostMapping("/listarReclamos")
    public ResponseEntity<List<ReclamoDto>> listarReclamos (@Valid @RequestBody BusquedaReclamoDto busquedaReclamoDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        restauranteService.listarReclamos(busquedaReclamoDto);
        return new ResponseEntity(HttpStatus.OK);
    }

    @GetMapping("/isAbierto")
    public Boolean isAbierto(String idRestaurante) {
        return restauranteService.isAbierto(idRestaurante);
    }

    @GetMapping("/getAllReclamos")
    public List<ReclamoDto> getAllReclamos(String idRestaurante) {
        return restauranteService.listarAllReclamos(idRestaurante);
    }

    @GetMapping("/getPedidosSinPendientes")
    public List<PedidoDto> getPedidosSinPendientes(String idRestaurante) {
        return restauranteService.pedidosSinPendienteRestaurante(idRestaurante);
    }

    @GetMapping("/getMenus")
    public List<MenuDto> getMenus(String idRestauarante) {
        return restauranteService.listMenus(idRestauarante);
    }

    @PostMapping("/calificarCliente")
    public ResponseEntity<?> calificarCliente (@Valid @RequestBody CalificacionDto calificacionDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        restauranteService.calificarCliente(calificacionDto);
        return new ResponseEntity(HttpStatus.OK);
    }
    @PostMapping("eliminarCalificacion")
    public ResponseEntity<?> eliminarCalificacionCliente (@Valid @RequestBody CalificacionDto calificacionDto, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return  new ResponseEntity(("Datos invalidos"), HttpStatus.BAD_REQUEST);

        restauranteService.eliminarCalificacionCliente(calificacionDto);
        return new ResponseEntity(HttpStatus.OK);
    }

    @GetMapping("obtenerMiCalificacion/{id}")
    public Double obtenerCalificacionGlobal(@PathVariable("id") String id){

        return restauranteService.obtenerCalificacionGlobal(id);

    }

    @PostMapping("eliminarAgregado/{id}")
    public ResponseEntity<?> eliminarAgregado (@PathVariable("id") Integer id){

        restauranteService.eliminarAgregado(id);
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("modificarAgregado")
    public ResponseEntity<?> modificarAgregado ( @RequestBody ModificacionAgregadoDto modificarAgregadoDto){

        restauranteService.modificarAgregado(modificarAgregadoDto);
        return new ResponseEntity(HttpStatus.OK);
    }

    @GetMapping("listarAgregados/{id}")
    public List<AltaAgregadoDto> listarAgregados(@PathVariable("id") String id){

        return restauranteService.listarAgregados(id);
    }

    @PostMapping("eliminarMenu/{id}")
    public  ResponseEntity<?> eliminarMenu (@PathVariable("id") Integer id){

        restauranteService.eliminarMenu(id);

        return  new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("obtenerMisDatos/{email}")
    public RestauranteDto obtenerMisDatos(@PathVariable("email") String email ){

        return restauranteService.obtenerMisDatos(email);

    }
}
