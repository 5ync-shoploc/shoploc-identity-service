package com.shoploc.shoplocidentityservice.profile;

/** Le mot de passe actuel fourni ne correspond pas à celui du compte. */
public class InvalidCurrentPasswordException extends RuntimeException {

    public InvalidCurrentPasswordException() {
        super("Mot de passe actuel incorrect");
    }
}
