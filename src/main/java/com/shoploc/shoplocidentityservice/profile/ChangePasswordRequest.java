package com.shoploc.shoplocidentityservice.profile;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Changement du mot de passe : l'ancien mot de passe prouve que c'est bien
 * le titulaire du compte qui effectue l'opération.
 */
public record ChangePasswordRequest(
        @Schema(description = "Mot de passe actuel du compte", example = "motdepasse")
        @NotBlank String currentPassword,

        @Schema(description = "Nouveau mot de passe (8 caractères minimum)", example = "nouveaumotdepasse")
        @NotBlank @Size(min = 8, max = 128) String newPassword) {
}
