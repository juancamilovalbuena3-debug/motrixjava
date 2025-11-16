package templates;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistroController {

    // Mostrar el formulario de registro
    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro"; 
    }

    // Procesar el formulario de registro
    @PostMapping("/registrar")
    public String registrarUsuario(
            @RequestParam("nombre") String nombre,
            @RequestParam("correo") String correo,
            @RequestParam("password") String password,
            RedirectAttributes redirectAttributes) {

        // Aquí puedes guardar el usuario en la base de datos
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Password: " + password);

        // Mensaje de éxito
        redirectAttributes.addFlashAttribute("mensaje", "Usuario registrado con éxito");

        // Redirigir al login
        return "redirect:/login.html";
    }
}
