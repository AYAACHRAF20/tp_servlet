// EXERCICE 3

/*package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/CalculDeMonImc")
public class CalculDeMonImc extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Récupérer les paramètres de l'URL
        String poids = request.getParameter("poids");
        String taille = request.getParameter("taille");
        
        // 2. Dire au navigateur qu'on va envoyer du HTML
        response.setContentType("text/html");
        
        // 3. Récupérer l'écrivain pour écrire la réponse
        PrintWriter out = response.getWriter();
        
        // 4. Écrire la page HTML
        out.println("<html>");
        out.println("<head><title>Mon IMC</title></head>");
        out.println("<body>");
        
        // 5. Calculer et afficher l'IMC
        double p = Double.parseDouble(poids);
        double t = Double.parseDouble(taille);
        double imc = p / (t * t);
        
        out.println("<h2>Votre IMC est : " + imc + "</h2>");
        
        out.println("</body>");
        out.println("</html>");
    }
}
*/


// EXERCICE 4
package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import com.metier.Imc;

@WebServlet("/CalculDeMonImc")
public class CalculDeMonImc extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String poidsStr = request.getParameter("poids");
        String tailleStr = request.getParameter("taille");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        
        if(poidsStr != null && tailleStr != null) {
            double poids = Double.parseDouble(poidsStr);
            double taille = Double.parseDouble(tailleStr);
            
            Imc monImc = new Imc(taille, poids);
            double resultat = monImc.calcul();
            
            out.println("<h2>Poids : " + monImc.getPoids() + " kg</h2>");
            out.println("<h2>Taille : " + monImc.getTaille() + " m</h2>");
            out.println("<h2>Votre IMC est : " + resultat + "</h2>");
        }
        
        out.println("</body></html>");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}