package com.example;

import java.util.Scanner;
import java.util.Random;

public class Main {
    private static int contador = 0;
    private static Random rand = new Random();
    private static String RED = "\u001B[31m";
    private static String RESET = "\u001B[0m";
    private static String GREEN = "\u001B[32m";
    private static String YELLOW = "\u001B[33m";
    private static String BLUE = "\u001B[34m";
    public static String WHITE_BACKGROUND = "\u001B[47m";
    public static final String BLACK = "\u001B[30m";

    /**
     *
     * @param sc
     * @param situacao
     * @param textoOpcaoBoa
     * @param feedbackBom
     * @param textoOpcaoRuim
     * @param feedbackRuim
     */
    public static void fazerPergunta(Scanner sc, String situacao,
            String textoOpcaoBoa, String feedbackBom,
            String textoOpcaoRuim, String feedbackRuim) {

        System.out.println("-------------------------------------------------------");
        System.out.println(BLUE + situacao + RESET);

        boolean boaEhOpcaoA = rand.nextBoolean();

        if (boaEhOpcaoA) {
            System.out.println("Opção A: " + textoOpcaoBoa);
            System.out.println("Opção B: " + textoOpcaoRuim);
        } else {
            System.out.println("Opção A: " + textoOpcaoRuim);
            System.out.println("Opção B: " + textoOpcaoBoa);
        }

        String resposta = sc.nextLine();

        if (resposta.equalsIgnoreCase("A")) {
            if (boaEhOpcaoA) {
                System.out.println(GREEN + feedbackBom + RESET);
                contador += 2;
            } else {
                System.out.println(RED + feedbackRuim + RESET);
                contador -= 1;
            }
        } else if (resposta.equalsIgnoreCase("B")) {
            if (boaEhOpcaoA) {
                System.out.println(RED + feedbackRuim + RESET);
                contador -= 1;
            } else {
                System.out.println(GREEN + feedbackBom + RESET);
                contador += 2;
            }
        } else {
            System.out.println("Opção inválida. Por favor, escolha A ou B.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "A empresa 'TechNova' sofreu tentativas de invasão. Você é o analista de segurança responsável por proteger o ambiente e manter os serviços online.");

        fazerPergunta(sc,
                "Situação: o servidor está exposto à internet.\r\n" + "Você precisa decidir o primeiro passo:",
                "Fazer uma análise de riscos antes da publicação.",
                "Resposta correta! Analisar os riscos ajuda a identificar e mitigar possíveis ameaças.",
                "Publicar o sistema direto na nuvem, sem restrições",
                "Resposta incorreta. Publicar sem restrições pode expor o sistema a vulnerabilidades.");

        fazerPergunta(sc,
                "Situação: a equipe solicita acesso total aos servidores.",
                "Criar política de senhas, perfis e controle de acesso.",
                "Resposta correta! Políticas de acesso fortalecem a segurança do sistema.",
                "Conceder acesso irrestrito (mais rápido).",
                "Resposta incorreta. Acesso irrestrito pode levar a abusos e falhas de segurança.");

        fazerPergunta(sc,
                "Situação: um cliente exige comprovação de conformidade",
                "implementar controles baseados na ISO 27001 e LGPD.",
                "Resposta correta! Implementar controles ajuda a garantir conformidade e segurança.",
                "Ignorar normas, 'já temos antivírus'.",
                "Resposta incorreta. Ignorar normas pode resultar em multas e perda de confiança.");

        fazerPergunta(sc,
                "Situação: tráfego suspeito vindo do exterior.",
                "Configurar firewall e IDS para análise e bloqueio.",
                "Resposta correta! Firewalls e IDS ajudam a monitorar e proteger o sistema.",
                "Abrir todas as portas para facilitar a comunicação.",
                "Resposta incorreta. Abrir todas as portas pode expor o sistema a ataques.");

        fazerPergunta(sc,
                "Situação: um e-mail de 'fatura urgente' chega ao financeiro.",
                "Treinar a equipe sobre phishing.",
                "Resposta correta! Treinamento ajuda a equipe a identificar e evitar ameaças.",
                "O funcionário abre o anexo.",
                "Resposta incorreta. Abrir anexos suspeitos pode comprometer a segurança.");

        fazerPergunta(sc,
                "Situação: o site usa formulários sem validação.",
                "Implementar filtros e segurança IP",
                "Resposta correta! Filtros e segurança IP ajudam a proteger contra ataques.",
                "Ignorar, 'ninguém vai invadir'.",
                "Resposta incorreta. Formulários sem validação são vulneráveis a ataques.");

        fazerPergunta(sc,
                "Situação: dados de clientes são armazenados sem criptografia.",
                "Criptografar e usar chaves seguras.",
                "Resposta correta! Criptografia protege dados contra acessos não autorizados.",
                "Armazenar em texto simples.",
                "Resposta incorreta. Armazenar em texto simples expõe dados sensíveis.");

        fazerPergunta(sc,
                "Situação: o IDS detecta anomalias.",
                "Acionar o plano de resposta a incidentes.",
                "Resposta correta! Responder a incidentes ajuda a mitigar danos.",
                "Ignorar o alerta",
                "Resposta incorreta. Ignorar alertas pode levar a falhas de segurança.");

        System.out.printf("%50s%n",
                WHITE_BACKGROUND + BLACK + "=======================================================" + RESET);
        System.out.printf("%50s%n",
                WHITE_BACKGROUND + BLACK + "             Encerramento - Resultado da Missão        " + RESET);
        System.out.printf("%50s%n",
                WHITE_BACKGROUND + BLACK + "=======================================================" + RESET);

        if (contador >= 12) {
            System.out.println(GREEN + "\nVeredito: EMPRESA PROTEGIDA!" + RESET);
            System.out.println(GREEN + "Parabéns! Suas decisões estratégicas mantiveram a TechNova segura." + RESET);
        } else if (contador >= 8) {
            System.out.println(YELLOW + "\nVeredito: ANALISTA EM FORMAÇÃO" + RESET);
            System.out.println(YELLOW +
                    "Você se saiu bem, mas alguns riscos foram assumidos. A empresa sobreviveu, mas precisa de melhorias."
                    + RESET);
        } else {
            System.out.println(RED + "\nVeredito: EMPRESA COMPROMETIDA" + RED);
            System.out.println(RED +
                    "Oh, não! Múltiplos incidentes graves ocorreram. É hora de ativar o plano de recuperação de desastres."
                    + RESET);
        }
        System.out.println("=======================================================");

        sc.close();
    }
}