package com.VPI.VPI.Jwt;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(JwtResource.JWTS)
public class JwtResource {
    public static final  String  JWTS = "/jwts";
    public  static  final String  TOKEN = "/token";

   // @Autowired
    //private JwtService jwtService;
/*
    @PreAuthorize("authenticated")
    @PostMapping(value = TOKEN)
    public String login(@AuthenticationPrincipal User activeUser){
        List<String > roleList = activeUser.getAuthorities().stream().map
                (authority -> authority.getAuthority()).collect(Collectors.toList());
        return  jwtService.
    }*/
}
