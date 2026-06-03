package es.studium.chatquiz;
public class Quiz {
    int idPregunta;
    String tituloPelicula;
    String pregunta;
    String respuestaCorrecta;
    String opcionA;
    String opcionB;
    String opcionC;
    String opcionD;
    String urlTrailer;
    public Quiz(int idPregunta, String tituloPelicula, String pregunta, String respuestaCorrecta, String opcionA, String opcionB, String opcionC, String opcionD, String urlTrailer) {
        this.idPregunta = idPregunta;
        this.tituloPelicula = tituloPelicula;
        this.pregunta = pregunta;
        this.respuestaCorrecta = respuestaCorrecta;
        this.opcionA = opcionA;
        this.opcionB = opcionB;
        this.opcionC = opcionC;
        this.opcionD = opcionD;
        this.urlTrailer = urlTrailer;
    }
    public int getIdPregunta() { return idPregunta; }
    public String getTituloPelicula() { return tituloPelicula; }
    public String getPregunta() { return pregunta; }
    public String getRespuestaCorrecta() { return respuestaCorrecta; }
    public String getOpcionA() { return opcionA; }
    public String getOpcionB() { return opcionB; }
    public String getOpcionC() { return opcionC; }
    public String getOpcionD() { return opcionD; }
    public String getUrlTrailer() { return urlTrailer; }
}