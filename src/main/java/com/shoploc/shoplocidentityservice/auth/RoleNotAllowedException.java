package com.shoploc.shoplocidentityservice.auth;

import com.shoploc.shoplocidentityservice.user.Role;

/**
 * Rôle refusé à l'inscription publique : seuls CLIENT et COMMERCANT peuvent s'inscrire.
 * Les comptes COLLECTIVITE (super admin de ShopLoc) et ADMIN sont créés depuis la console Keycloak.
 */
public class RoleNotAllowedException extends RuntimeException {

    public RoleNotAllowedException(Role role) {
        super("Le rôle " + role + " ne peut pas être choisi à l'inscription (rôles acceptés : CLIENT, COMMERCANT)");
    }
}
