package org.example.demojsfcore;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Named;
import java.util.Date;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;

@Named("userBean")
@SessionScoped
public class Bean_Exercice2 implements Serializable {
    private String prenom;
    private String nom;
    private Date datenaissance;
    private String email;
    private String genre;

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDatenaissance() {
        return datenaissance;
    }

    public void setDatenaissance(Date datenaissance) {
        this.datenaissance = datenaissance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void validateEmail(FacesContext context, UIComponent toValidate,
                              Object value) throws ValidatorException {

        String email = (String) value;
        String emailRegex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";
        if (!email.matches(emailRegex)) {
            FacesMessage message = new FacesMessage("Ce n'est pas un format e-mail valide");
            throw new ValidatorException(message);
        }
    }
}
