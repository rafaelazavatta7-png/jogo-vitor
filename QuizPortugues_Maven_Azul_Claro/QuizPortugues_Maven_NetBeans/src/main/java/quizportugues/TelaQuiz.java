package quizportugues;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class TelaQuiz extends JFrame {
    private final Color fundo = new Color(220, 242, 252);
    private final Color painel = new Color(244, 251, 255);
    private final Color destaque = new Color(135, 202, 235);
    private final Color texto = new Color(0, 0, 0);
    private final Color suave = new Color(45, 65, 78);

    private final List<Pergunta> perguntas = BancoDePerguntas.criarPerguntas();
    private int indiceAtual = 0;
    private int pontos = 0;
    private int segundos = 0;
    private boolean respondida = false;
    private Timer relogio;

    private JLabel rotuloPergunta, rotuloPontos, rotuloTempo, rotuloProgresso;
    private JLabel rotuloRetorno;
    private JProgressBar barraProgresso;
    private JButton[] botoes = new JButton[4];
    private JButton botaoProxima;
    private JPanel painelOpcoes;

    public TelaQuiz() {
        setTitle("Desafio de Português");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 650);
        setMinimumSize(new Dimension(760, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(fundo);
        criarInterface();
        mostrarPergunta();
        iniciarRelogio();
        configurarTeclado();
    }

    private void criarInterface() {
        JPanel principal = new JPanel(new BorderLayout(0, 22));
        principal.setBackground(fundo);
        principal.setBorder(new EmptyBorder(28, 38, 28, 38));
        setContentPane(principal);

        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);

        JPanel marca = new JPanel();
        marca.setOpaque(false);
        marca.setLayout(new BoxLayout(marca, BoxLayout.Y_AXIS));
        JLabel titulo = new JLabel("DESAFIO DE PORTUGUÊS");
        titulo.setForeground(texto);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel subtitulo = new JLabel("Teste seus conhecimentos, uma pergunta de cada vez.");
        subtitulo.setForeground(suave);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        marca.add(titulo);
        marca.add(Box.createVerticalStrut(5));
        marca.add(subtitulo);
        topo.add(marca, BorderLayout.WEST);

        JPanel placar = new JPanel(new GridLayout(1, 2, 12, 0));
        placar.setOpaque(false);
        rotuloPontos = criarIndicador("PONTOS", "0");
        rotuloTempo = criarIndicador("TEMPO", "00:00");
        placar.add(cartaoIndicador(rotuloPontos, "PONTOS"));
        placar.add(cartaoIndicador(rotuloTempo, "TEMPO"));
        topo.add(placar, BorderLayout.EAST);
        principal.add(topo, BorderLayout.NORTH);

        JPanel centro = new JPanel();
        centro.setOpaque(false);
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));

        JPanel cartao = new JPanel();
        cartao.setBackground(painel);
        cartao.setBorder(new EmptyBorder(26, 28, 25, 28));
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel linha = new JPanel(new BorderLayout());
        linha.setOpaque(false);
        rotuloProgresso = new JLabel("PERGUNTA 1 DE 20");
        rotuloProgresso.setForeground(new Color(20, 75, 105));
        rotuloProgresso.setFont(new Font("SansSerif", Font.BOLD, 12));
        linha.add(rotuloProgresso, BorderLayout.WEST);
        JLabel pontosPergunta = new JLabel("+1 PONTO POR ACERTO");
        pontosPergunta.setForeground(suave);
        pontosPergunta.setFont(new Font("SansSerif", Font.BOLD, 11));
        linha.add(pontosPergunta, BorderLayout.EAST);
        cartao.add(linha);
        cartao.add(Box.createVerticalStrut(18));

        barraProgresso = new JProgressBar(0, perguntas.size());
        barraProgresso.setValue(0);
        barraProgresso.setForeground(destaque);
        barraProgresso.setBackground(new Color(190, 222, 238));
        barraProgresso.setBorderPainted(false);
        barraProgresso.setPreferredSize(new Dimension(100, 7));
        barraProgresso.setMaximumSize(new Dimension(Integer.MAX_VALUE, 7));
        cartao.add(barraProgresso);
        cartao.add(Box.createVerticalStrut(25));

        rotuloPergunta = new JLabel();
        rotuloPergunta.setForeground(texto);
        rotuloPergunta.setFont(new Font("SansSerif", Font.BOLD, 23));
        rotuloPergunta.setAlignmentX(Component.LEFT_ALIGNMENT);
        cartao.add(rotuloPergunta);
        cartao.add(Box.createVerticalStrut(24));

        painelOpcoes = new JPanel(new GridLayout(2, 2, 12, 12));
        painelOpcoes.setOpaque(false);
        painelOpcoes.setAlignmentX(Component.LEFT_ALIGNMENT);
        for (int i = 0; i < 4; i++) {
            final int escolha = i;
            JButton botao = new JButton();
            botao.setFocusPainted(false);
            botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            botao.setHorizontalAlignment(SwingConstants.LEFT);
            botao.setFont(new Font("SansSerif", Font.PLAIN, 15));
            botao.setForeground(texto);
            botao.setBackground(new Color(210, 237, 250));
            botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(112, 177, 207), 1),
                new EmptyBorder(17, 16, 17, 12)));
            botao.addActionListener(e -> verificarResposta(escolha));
            botoes[i] = botao;
            painelOpcoes.add(botao);
        }
        cartao.add(painelOpcoes);
        cartao.add(Box.createVerticalStrut(18));

        rotuloRetorno = new JLabel("Escolha uma alternativa para responder.");
        rotuloRetorno.setForeground(suave);
        rotuloRetorno.setFont(new Font("SansSerif", Font.PLAIN, 13));
        rotuloRetorno.setAlignmentX(Component.LEFT_ALIGNMENT);
        cartao.add(rotuloRetorno);

        centro.add(cartao);
        centro.add(Box.createVerticalStrut(18));

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setOpaque(false);
        JLabel dica = new JLabel("ATALHOS: teclas 1, 2, 3 ou 4 para responder");
        dica.setForeground(suave);
        dica.setFont(new Font("SansSerif", Font.PLAIN, 12));
        rodape.add(dica, BorderLayout.WEST);

        botaoProxima = new JButton("PRÓXIMA PERGUNTA  →");
        estilizarBotaoPrincipal(botaoProxima);
        botaoProxima.setEnabled(false);
        botaoProxima.addActionListener(e -> avancarPergunta());
        rodape.add(botaoProxima, BorderLayout.EAST);
        centro.add(rodape);

        principal.add(centro, BorderLayout.CENTER);
    }

    private JLabel criarIndicador(String tipo, String valor) {
        JLabel label = new JLabel(valor);
        label.setForeground(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        return label;
    }

    private JPanel cartaoIndicador(JLabel valor, String titulo) {
        JPanel p = new JPanel();
        p.setBackground(painel);
        p.setBorder(new EmptyBorder(9, 16, 9, 16));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel t = new JLabel(titulo);
        t.setForeground(suave);
        t.setFont(new Font("SansSerif", Font.BOLD, 10));
        p.add(t);
        p.add(Box.createVerticalStrut(3));
        p.add(valor);
        return p;
    }

    private void estilizarBotaoPrincipal(JButton b) {
        b.setBackground(destaque);
        b.setForeground(Color.BLACK);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(13, 19, 13, 19));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void mostrarPergunta() {
        respondida = false;
        Pergunta p = perguntas.get(indiceAtual);
        rotuloProgresso.setText("PERGUNTA " + (indiceAtual + 1) + " DE " + perguntas.size());
        rotuloPergunta.setText("<html><div style='width:680px'>" + p.getEnunciado() + "</div></html>");
        barraProgresso.setValue(indiceAtual);
        String[] alternativas = p.getAlternativas();
        for (int i = 0; i < 4; i++) {
            botoes[i].setText((i + 1) + "   " + alternativas[i]);
            botoes[i].setEnabled(true);
            botoes[i].setBackground(new Color(210, 237, 250));
            botoes[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(112, 177, 207), 1),
                new EmptyBorder(17, 16, 17, 12)));
        }
        rotuloRetorno.setText("Escolha uma alternativa para responder.");
        rotuloRetorno.setForeground(suave);
        botaoProxima.setEnabled(false);
        botaoProxima.setText(indiceAtual == perguntas.size() - 1 ? "VER RESULTADO  →" : "PRÓXIMA PERGUNTA  →");
    }

    private void verificarResposta(int escolha) {
        if (respondida) return;
        respondida = true;
        Pergunta p = perguntas.get(indiceAtual);
        boolean acertou = escolha == p.getRespostaCorreta();
        if (acertou) {
            pontos++;
            rotuloPontos.setText(String.valueOf(pontos));
            botoes[escolha].setBackground(new Color(190, 232, 201));
            rotuloRetorno.setForeground(new Color(20, 105, 50));
            rotuloRetorno.setText("<html><b>Resposta correta!</b> " + p.getExplicacao() + "</html>");
        } else {
            botoes[escolha].setBackground(new Color(250, 205, 205));
            botoes[p.getRespostaCorreta()].setBackground(new Color(190, 232, 201));
            rotuloRetorno.setForeground(new Color(145, 35, 35));
            rotuloRetorno.setText("<html><b>Não foi dessa vez.</b> " + p.getExplicacao() + "</html>");
        }
        for (JButton b : botoes) b.setEnabled(false);
        botaoProxima.setEnabled(true);
        botaoProxima.requestFocusInWindow();
    }

    private void avancarPergunta() {
        if (indiceAtual < perguntas.size() - 1) {
            indiceAtual++;
            mostrarPergunta();
        } else {
            mostrarResultado();
        }
    }

    private void mostrarResultado() {
        if (relogio != null) relogio.stop();
        JPanel resultado = new JPanel();
        resultado.setBackground(fundo);
        resultado.setLayout(new BoxLayout(resultado, BoxLayout.Y_AXIS));
        resultado.setBorder(new EmptyBorder(70, 50, 50, 50));

        JLabel selo = new JLabel("✦ DESAFIO CONCLUÍDO ✦");
        selo.setForeground(new Color(20, 75, 105));
        selo.setFont(new Font("SansSerif", Font.BOLD, 14));
        selo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titulo = new JLabel("Seu resultado");
        titulo.setForeground(texto);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 34));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel total = new JLabel(pontos + " / " + perguntas.size() + " pontos");
        total.setForeground(new Color(20, 105, 50));
        total.setFont(new Font("SansSerif", Font.BOLD, 29));
        total.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tempoFinal = new JLabel("Tempo total: " + formatarTempo(segundos));
        tempoFinal.setForeground(suave);
        tempoFinal.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tempoFinal.setAlignmentX(Component.CENTER_ALIGNMENT);

        String mensagem = pontos >= 17 ? "Excelente! Você domina muito bem a matéria."
            : pontos >= 12 ? "Muito bom! Continue praticando."
            : pontos >= 7 ? "Bom esforço! Revisar ajuda a melhorar."
            : "Continue estudando: cada tentativa é aprendizado!";
        JLabel avaliacao = new JLabel(mensagem);
        avaliacao.setForeground(texto);
        avaliacao.setFont(new Font("SansSerif", Font.PLAIN, 15));
        avaliacao.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton reiniciar = new JButton("JOGAR NOVAMENTE");
        estilizarBotaoPrincipal(reiniciar);
        reiniciar.setAlignmentX(Component.CENTER_ALIGNMENT);
        reiniciar.addActionListener(e -> reiniciarJogo());

        resultado.add(selo);
        resultado.add(Box.createVerticalStrut(22));
        resultado.add(titulo);
        resultado.add(Box.createVerticalStrut(18));
        resultado.add(total);
        resultado.add(Box.createVerticalStrut(10));
        resultado.add(tempoFinal);
        resultado.add(Box.createVerticalStrut(20));
        resultado.add(avaliacao);
        resultado.add(Box.createVerticalStrut(35));
        resultado.add(reiniciar);
        setContentPane(resultado);
        revalidate();
        repaint();
    }

    private void reiniciarJogo() {
        indiceAtual = 0;
        pontos = 0;
        segundos = 0;
        rotuloPontos.setText("0");
        rotuloTempo.setText("00:00");
        perguntas.clear();
        perguntas.addAll(BancoDePerguntas.criarPerguntas());
        criarInterface();
        mostrarPergunta();
        iniciarRelogio();
        configurarTeclado();
        revalidate();
        repaint();
    }

    private void iniciarRelogio() {
        relogio = new Timer(1000, e -> {
            segundos++;
            rotuloTempo.setText(formatarTempo(segundos));
        });
        relogio.start();
    }

    private String formatarTempo(int totalSegundos) {
        return String.format("%02d:%02d", totalSegundos / 60, totalSegundos % 60);
    }

    private void configurarTeclado() {
        InputMap mapa = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap acoes = getRootPane().getActionMap();
        for (int i = 0; i < 4; i++) {
            final int escolha = i;
            mapa.put(KeyStroke.getKeyStroke(String.valueOf(i + 1)), "resposta" + i);
            acoes.put("resposta" + i, new AbstractAction() {
                @Override public void actionPerformed(ActionEvent e) { verificarResposta(escolha); }
            });
        }
        mapa.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "proxima");
        acoes.put("proxima", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (respondida && botaoProxima.isEnabled()) avancarPergunta();
            }
        });
    }
}