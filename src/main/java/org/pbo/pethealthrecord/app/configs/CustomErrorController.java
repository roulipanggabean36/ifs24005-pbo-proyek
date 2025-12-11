package org.pbo.pethealthrecord.app.configs;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
// import org.springframework.stereotype.Controller; // DIKOMENTARI AGAR TIDAK BENTROK
import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.RequestMapping; // DIKOMENTARI AGAR TIDAK BENTROK

/**
 * Controller ini dinonaktifkan sementara karena bentrok dengan
 * BasicErrorController bawaan Spring Boot 4.
 *
 * Spring Boot secara otomatis akan mencari file "error.html"
 * di folder templates jika terjadi error, jadi kita tidak wajib
 * memiliki controller ini secara manual.
 */
// @Controller 
public class CustomErrorController { 

    // @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        
        if (status != null) {
            try {
                int statusCode = Integer.parseInt(status.toString());
                model.addAttribute("errorCode", statusCode);
                
                if (statusCode == 404) {
                    model.addAttribute("errorMessage", "Halaman yang kamu cari tidak ditemukan.");
                } else if (statusCode == 500) {
                    model.addAttribute("errorMessage", "Terjadi kesalahan pada server internal.");
                } else if (statusCode == 403) {
                    model.addAttribute("errorMessage", "Akses ditolak! Kamu harus login.");
                } else {
                    model.addAttribute("errorMessage", "Terjadi kesalahan tidak diketahui.");
                }
            } catch (NumberFormatException e) {
                model.addAttribute("errorCode", "Unknown");
                model.addAttribute("errorMessage", "Terjadi kesalahan format.");
            }
        } else {
            model.addAttribute("errorCode", "Unknown");
            model.addAttribute("errorMessage", "Tidak ada status error yang terdeteksi.");
        }
        
        return "error"; 
    }
}