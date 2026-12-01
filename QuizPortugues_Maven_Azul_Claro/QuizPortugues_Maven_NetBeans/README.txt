QUIZ DE PORTUGUÊS — PROJETO MAVEN PARA NETBEANS

IMPORTANTE:
Este projeto agora contém o arquivo pom.xml. O Maven usa esse arquivo para
configurar a compilação. A pasta target NÃO precisa vir dentro do ZIP:
ela é criada automaticamente pelo Maven quando o projeto é compilado.

COMO ABRIR NO NETBEANS:
1. Extraia o ZIP em uma pasta do computador.
2. Abra o Apache NetBeans.
3. Clique em File (Arquivo) > Open Project (Abrir Projeto).
4. Selecione a pasta QuizPortugues_Maven_NetBeans, onde está o pom.xml.
5. Clique em Open Project.
6. Aguarde o NetBeans carregar/baixar os plugins Maven, se necessário.
7. Clique com o botão direito no projeto e escolha Clean and Build.
8. Depois clique com o botão direito e escolha Run.

CLASSE PRINCIPAL:
quizportugues.Main

ONDE FICA O CÓDIGO:
src/main/java/quizportugues/
  Main.java
  TelaQuiz.java
  Pergunta.java
  BancoDePerguntas.java

SE APARECER "BUILD FAILED":
- Confira se o NetBeans está usando um JDK instalado (JDK 8 ou superior).
- No NetBeans, abra Tools > Java Platforms e confira se existe um JDK.
- Confira se o computador está conectado à internet na primeira compilação,
  pois o Maven pode precisar baixar os plugins.
- Abra a janela Output e copie a primeira mensagem que começa com [ERROR].
  Envie essa mensagem ou uma captura de tela para identificar o problema.

O jogo usa Java Swing e não precisa de bibliotecas externas.
