package GreenerAIr.Hplus.MeaLog.resources

import java.util.Locale

class StringRepository {
    private val resources = mapOf(
        "en" to mapOf(
            "welcome" to "Welcome!",
            "noAccount" to "Don't have an Account yet?",
            "noEnP" to "Enter both email and password",
            "username" to "Username",
            "login" to "Login",
            "email" to "Email",
            "password" to "Password",
            "passwordConfirm" to "Confirm Password",
            "submit" to "Submit",
            "settings" to "Settings",
            "profile" to "Profile",
            "logout" to "Logout",
            "error" to "An error occurred",
            "success" to "Success!",
            "loading" to "Loading...",
            "save" to "Save",
            "cancel" to "Cancel",
            "delete" to "Delete",
            "confirm" to "Confirm"
        ),
        "es" to mapOf(
            "welcome" to "¡Bienvenido!",
            "NoAccount" to "¿Aún no tienes una cuenta?",
            "username" to "Nombre de usuario",
            "login" to "Iniciar Sesión",
            "email" to "E-mail",
            "password" to "Contraseña",
            "passwordConfirm" to "Confirma Contraseña",
            "submit" to "Enviar",
            "settings" to "Configuración",
            "profile" to "Perfil",
            "logout" to "Cerrar Sesión",
            "error" to "Ocurrió un error",
            "success" to "¡Éxito!",
            "loading" to "Cargando...",
            "save" to "Guardar",
            "cancel" to "Cancelar",
            "delete" to "Eliminar",
            "confirm" to "Confirmar"
        ),
        "ca" to mapOf(
            "welcome" to "¡Benvingut!",
            "NoAccount" to "¿Encara no tens un compte?",
            "username" to "Nom d'usuari",
            "login" to "Iniciar Sessió",
            "email" to "Correu electrònic",
            "password" to "Contrasenya",
            "passwordConfirm" to "Confirma Contrasenya",
            "submit" to "Enviar",
            "settings" to "Configuració",
            "profile" to "Perfil",
            "logout" to "Tancar Sessió",
            "error" to "S'ha produït un error",
            "success" to "¡Èxit!",
            "loading" to "Carregant...",
            "save" to "Desar",
            "cancel" to "Cancel·lar",
            "delete" to "Eliminar",
            "confirm" to "Confirmar"
        ),
        "fr" to mapOf(
            "welcome" to "Bienvenue!",
            "login" to "Connexion",
            "email" to "E-mail",
            "password" to "Mot de passe",
            "submit" to "Soumettre",
            "settings" to "Paramètres",
            "profile" to "Profil",
            "logout" to "Se déconnecter",
            "error" to "Une erreur est survenue",
            "success" to "Succès!",
            "loading" to "Chargement...",
            "save" to "Sauvegarder",
            "cancel" to "Annuler",
            "delete" to "Supprimer",
            "confirm" to "Confirmer"
        ),
        "de" to mapOf(  // GERMAN
            "welcome" to "Willkommen!",
            "login" to "Anmelden",
            "email" to "E-Mail",
            "password" to "Passwort",
            "submit" to "Absenden",
            "settings" to "Einstellungen",
            "profile" to "Profil",
            "logout" to "Abmelden",
            "error" to "Ein Fehler ist aufgetreten",
            "success" to "Erfolg!",
            "loading" to "Lädt...",
            "save" to "Speichern",
            "cancel" to "Abbrechen",
            "delete" to "Löschen",
            "confirm" to "Bestätigen"
        ),
        "it" to mapOf(  // ITALIAN
            "welcome" to "Benvenuto!",
            "login" to "Accedi",
            "email" to "Email",
            "password" to "Password",
            "submit" to "Invia",
            "settings" to "Impostazioni",
            "profile" to "Profilo",
            "logout" to "Disconnetti",
            "error" to "Si è verificato un errore",
            "success" to "Successo!",
            "loading" to "Caricamento...",
            "save" to "Salva",
            "cancel" to "Annulla",
            "delete" to "Elimina",
            "confirm" to "Conferma"
        ),
        "pt" to mapOf(  // PORTUGUESE
            "welcome" to "Bem-vindo!",
            "login" to "Entrar",
            "email" to "E-mail",
            "password" to "Senha",
            "submit" to "Enviar",
            "settings" to "Configurações",
            "profile" to "Perfil",
            "logout" to "Sair",
            "error" to "Ocorreu um erro",
            "success" to "Sucesso!",
            "loading" to "Carregando...",
            "save" to "Salvar",
            "cancel" to "Cancelar",
            "delete" to "Excluir",
            "confirm" to "Confirmar"
        )
    )

    fun getString(key: String): String {
        val systemLanguage = Locale.getDefault().language
        return resources[systemLanguage]?.get(key)
            ?: resources["en"]?.get(key)
            ?: key // Fallback
    }

    fun getString(key: String, vararg args: Any): String {
        val template = getString(key)
        return template.format(*args)
    }
}