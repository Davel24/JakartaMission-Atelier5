package com.jakarta.udbl.jakartamission.beans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("navigationController")
@RequestScoped
public class NavigationBean {

    public String voirApropos() {
        return "a_propos";
    }
}