package org.example.demojsfcore;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("user")
@SessionScoped                        // change to SessionScoped
public class UserBean implements Serializable {  // add Serializable
    private String name;

    @Inject
    private Bean_Exercice2 userBean;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String returnAction() {
        System.out.println("je suis dans returnAction, name=" + name);
        if (userBean.getEmail() != null && name.equals(userBean.getEmail())) {
            return "compte?faces-redirect=true";
        }
        return null;
    }
}