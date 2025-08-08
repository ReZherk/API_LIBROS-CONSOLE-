package com.rezherk.libreria.model;

public enum Idioma {
    EN("en", "Inglés"),
    ES("es", "Español"),
    FR("fr", "Francés"),
    DE("de", "Alemán"),
    IT("it", "Italiano"),
    PT("pt", "Portugués");

    private final String codigoJson;
    private final String nombreEspanol;

    Idioma(String codigoJson, String nombreEspanol) {
        this.codigoJson = codigoJson;
        this.nombreEspanol = nombreEspanol;
    }

    public String getCodigoJson() {
        return codigoJson;
    }

    public String getNombreEspanol() {
        return nombreEspanol;
    }

    public static Idioma fromJson(String text) {
        for (Idioma idioma : Idioma.values()) {
            if (idioma.codigoJson.equalsIgnoreCase(text)) {
                return idioma;
            }
        }
        throw new IllegalArgumentException("Idioma no reconocido: " + text);
    }
}