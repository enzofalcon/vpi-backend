package com.VPI.VPI.Views;

import javax.validation.constraints.NotBlank;

public class ChangePassView {

    @NotBlank
    private String password;
    @NotBlank
    private String confirmPass;
    @NotBlank
    private String tokenPassword;

    public ChangePassView() {
    }

    public ChangePassView(String password, String confirmPass, String tokenPassword) {
        this.password = password;
        this.confirmPass = confirmPass;
        this.tokenPassword = tokenPassword;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPass() {
        return confirmPass;
    }

    public void setConfirmPass(String confirmPass) {
        this.confirmPass = confirmPass;
    }

    public String getTokenPassword() {
        return tokenPassword;
    }

    public void setTokenPassword(String tokenPassword) {
        this.tokenPassword = tokenPassword;
    }
}
