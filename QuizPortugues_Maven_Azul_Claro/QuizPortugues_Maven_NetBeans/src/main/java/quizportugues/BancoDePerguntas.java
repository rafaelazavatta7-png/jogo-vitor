package quizportugues;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BancoDePerguntas {
    public static List<Pergunta> criarPerguntas() {
        List<Pergunta> perguntas = new ArrayList<>();

        perguntas.add(new Pergunta("Qual palavra é um substantivo próprio?",
            new String[]{"cidade", "Brasil", "menina", "escola"}, 1,
            "Brasil é substantivo próprio porque nomeia um país específico."));
        perguntas.add(new Pergunta("Qual alternativa apresenta um verbo no infinitivo?",
            new String[]{"cantando", "cantou", "cantar", "cantava"}, 2,
            "Cantar está no infinitivo, forma nominal terminada em -ar."));
        perguntas.add(new Pergunta("Qual é o plural correto de “cidadão”?",
            new String[]{"cidadões", "cidadães", "cidadãos", "cidadãoses"}, 2,
            "O plural de cidadão é cidadãos."));
        perguntas.add(new Pergunta("Em “A menina estudiosa leu o livro”, qual palavra é um adjetivo?",
            new String[]{"menina", "estudiosa", "leu", "livro"}, 1,
            "Estudiosa caracteriza o substantivo menina; por isso é adjetivo."));
        perguntas.add(new Pergunta("Qual alternativa está escrita corretamente?",
            new String[]{"excessão", "exceção", "escessão", "ecessão"}, 1,
            "A grafia correta é exceção, com xc e ç."));
        perguntas.add(new Pergunta("Qual sinal deve encerrar uma pergunta direta?",
            new String[]{"Ponto-final (.)", "Vírgula (,)", "Ponto de interrogação (?)", "Dois-pontos (:)"},
            2, "Perguntas diretas terminam com ponto de interrogação."));
        perguntas.add(new Pergunta("Na frase “Pedro e Ana viajaram”, qual é o sujeito?",
            new String[]{"viajaram", "Pedro e Ana", "Ana viajaram", "Pedro"}, 1,
            "Pedro e Ana praticam a ação indicada pelo verbo; formam o sujeito."));
        perguntas.add(new Pergunta("Qual palavra é um pronome pessoal?",
            new String[]{"bonito", "nós", "ontem", "rapidamente"}, 1,
            "Nós é pronome pessoal do caso reto."));
        perguntas.add(new Pergunta("Qual alternativa apresenta uma palavra oxítona?",
            new String[]{"lâmpada", "mesa", "café", "árvore"}, 2,
            "Café é oxítona porque a sílaba tônica é a última."));
        perguntas.add(new Pergunta("Em “Estudei bastante, portanto fui bem”, a palavra “portanto” indica:",
            new String[]{"oposição", "conclusão", "explicação", "alternância"}, 1,
            "Portanto é uma conjunção coordenativa conclusiva."));
        perguntas.add(new Pergunta("Qual é o antônimo de “generoso”?",
            new String[]{"bondoso", "solidário", "egoísta", "gentil"}, 2,
            "Egoísta expressa uma ideia contrária à de generoso."));
        perguntas.add(new Pergunta("Qual alternativa apresenta um advérbio de tempo?",
            new String[]{"cuidadosamente", "amanhã", "longe", "muito"}, 1,
            "Amanhã indica quando uma ação acontecerá."));
        perguntas.add(new Pergunta("Qual frase usa corretamente a crase?",
            new String[]{"Vou à escola.", "Vou à pé.", "Entreguei à ele.", "Cheguei à casa de qualquer pessoa."},
            0, "Em “Vou à escola”, ocorre a fusão da preposição a com o artigo a."));
        perguntas.add(new Pergunta("Qual alternativa apresenta um sujeito oculto?",
            new String[]{"Os alunos chegaram.", "Choveu ontem.", "Fomos ao cinema.", "A porta abriu."},
            2, "Em “Fomos”, o sujeito nós está indicado pela terminação verbal, mas não aparece escrito."));
        perguntas.add(new Pergunta("A palavra “infelizmente” é formada por:",
            new String[]{"composição", "derivação prefixal e sufixal", "abreviação", "onomatopeia"},
            1, "A palavra reúne o prefixo in- e o sufixo -mente em torno de feliz."));
        perguntas.add(new Pergunta("Qual alternativa apresenta uma metáfora?",
            new String[]{"O menino correu como o vento.", "Aquela notícia foi um balde de água fria.",
             "O céu está azul.", "Ela chegou às oito horas."}, 1,
            "“Um balde de água fria” é uma expressão figurada, não literal."));
        perguntas.add(new Pergunta("Em “Embora estivesse cansada, continuou”, a oração introduzida por “embora” expressa:",
            new String[]{"causa", "concessão", "finalidade", "condição"}, 1,
            "Embora introduz uma ideia de concessão, isto é, um fato contrário à expectativa."));
        perguntas.add(new Pergunta("Qual alternativa apresenta concordância verbal correta?",
            new String[]{"Fazem dois anos que não o vejo.", "Houveram muitos problemas.",
             "Existem boas soluções.", "A gente fomos ao parque."}, 2,
            "O verbo existir concorda com o sujeito plural: existem boas soluções."));
        perguntas.add(new Pergunta("Qual é a função da linguagem predominante em “Compre agora e aproveite a oferta!”?",
            new String[]{"Referencial", "Emotiva", "Conativa (apelativa)", "Metalinguística"}, 2,
            "A função conativa procura influenciar o comportamento do interlocutor."));
        perguntas.add(new Pergunta("Qual alternativa apresenta discurso indireto?",
            new String[]{"Maria disse: “Estou feliz.”", "Maria disse que estava feliz.",
             "“Estou feliz”, disse Maria.", "Maria: “Feliz!”"}, 1,
            "No discurso indireto, a fala é recontada pelo narrador, sem reprodução literal."));

        Collections.shuffle(perguntas);
        return perguntas;
    }
}