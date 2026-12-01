package quizportugues;

public class Pergunta {
    private final String enunciado;
    private final String[] alternativas;
    private final int respostaCorreta;
    private final String explicacao;

    public Pergunta(String enunciado, String[] alternativas, int respostaCorreta, String explicacao) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
        this.explicacao = explicacao;
    }

    public String getEnunciado() { return enunciado; }
    public String[] getAlternativas() { return alternativas; }
    public int getRespostaCorreta() { return respostaCorreta; }
    public String getExplicacao() { return explicacao; }
}