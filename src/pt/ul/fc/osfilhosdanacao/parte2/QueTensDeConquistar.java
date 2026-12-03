package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class QueTensDeConquistar {

    public static void queTensDeConquistar() {
        System.out.println("Que tens de conquistar");
        // Este compasso de espera estava aqui para testar o programa com muita carga. E para
        // apagar antes de correr a serio! Caso contrario demora imenso tempo!
        /*
        long fim = System.nanoTime() + 10_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
         */
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
        adultosParaSempre();
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
        // Pausa curtíssima, não é problema
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Ja em modo rapido.
        seACruzESalvacao(true);
        velhoCumpliceDaDecisao();
    }

    public static void seACruzESalvacao() {
        // TODO: Sem argumentos, corre em modo lento, que e apenas para testes. Em producao
        // e preciso passar true.
        seACruzESalvacao(true);
    }

    public static void seACruzESalvacao(boolean rapido) {
        System.out.println("Se a cruz é salvação");
        if (!rapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 64_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        poesAsCenasSemNadaParaTemer();
    }

    public static void poesAsCenasSemNadaParaTemer() {
        // Modo de depuracao ja desligado aqui
        System.out.println("Pões as cenas sem nada para temer");
    }

    public static void velhoCumpliceDaDecisao() {
        System.out.println("Velho cúmplice da decisão");
        presaEUmaOrdem();
    }

    public static void presaEUmaOrdem() {
        System.out.println("Presa é uma ordem");
        // Este atraso so foi posto para testes. Mudar para 0 quando acabarem os testes,
        // senao fica tudo lentissimo...
        QueNaoPodesQuebrar.queNaoPodesQuebrar(0 /* 1000 * 5 */);
        QueNaoPodesQuebrar.oDesfacinadoOficioDaVitoria();
    }
}
