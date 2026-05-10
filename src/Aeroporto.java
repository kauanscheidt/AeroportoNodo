public class Aeroporto {

    private Fila filaA1;
    private Fila filaA2;
    private Fila filaD1;
    private Fila filaD2;

    private int idA = 1;
    private int idD = 2;

    private int pousos = 0;
    private int decolagens = 0;
    private int emergencias = 0;

    private int esperaPouso = 0;
    private int tempoDecol = 0;

    public Aeroporto() {
        filaA1 = new Fila();
        filaA2 = new Fila();
        filaD1 = new Fila();
        filaD2 = new Fila();
    }

    public void addAterrissagem(int combustivel, int tempo) {
        if (filaA1.getTamanho() <= filaA2.getTamanho()) {
            filaA1.enqueue(idA, combustivel, tempo);
        } else {
            filaA2.enqueue(idA, combustivel, tempo);
        }
        System.out.println("Aviao " + idA + " entrou na fila de pouso");
        idA += 2;
    }

    public void addDecolagem(int tempo) {
        if (filaD1.getTamanho() <= filaD2.getTamanho()) {
            filaD1.enqueue(idD, -1, tempo);
        } else {
            filaD2.enqueue(idD, -1, tempo);
        }
        System.out.println("Aviao " + idD + " entrou na fila de decolagem");
        idD += 2;
    }

    public void gastarCombustivel() {
        Nodo aux = filaA1.getInicio();
        while (aux != null) {
            aux.setCombustivel(aux.getCombustivel() - 1);
            aux = aux.getProximo();
        }

        aux = filaA2.getInicio();
        while (aux != null) {
            aux.setCombustivel(aux.getCombustivel() - 1);
            aux = aux.getProximo();
        }
    }

    private Nodo buscarMaiorEmergencia(Fila fila) {
        Nodo aux = fila.getInicio();
        Nodo maisUrgente = null;

        while (aux != null) {
            if (aux.getCombustivel() <= 0) {
                if (maisUrgente == null || aux.getCombustivel() < maisUrgente.getCombustivel()) {
                    maisUrgente = aux;
                }
            }
            aux = aux.getProximo();
        }
        return maisUrgente;
    }

    public void usarPista(int pista, int tempo) {
        Fila aterrissagem;
        Fila decolagem;

        if (pista == 1) {
            aterrissagem = filaA1;
            decolagem = filaD1;
        } else {
            aterrissagem = filaA2;
            decolagem = filaD2;
        }

        Nodo emergencia = buscarMaiorEmergencia(aterrissagem);

        boolean pistaUsada = false;

        if (emergencia != null) {
            aterrissagem.removerPorId(emergencia.getId());

            System.out.println("EMERGENCIA: aviao " + emergencia.getId() + " pousou na pista " + pista);
            pousos++;
            emergencias++;
            esperaPouso += (tempo - emergencia.getTempoEntrada());
            pistaUsada = true;
        }

        if (!pistaUsada) {
            if (!decolagem.vazia() && (aterrissagem.vazia() || decolagem.getTamanho() >= aterrissagem.getTamanho() * 2)) {
                Nodo aviao = decolagem.dequeue();
                System.out.println("Aviao " + aviao.getId() + " decolou na pista " + pista);
                decolagens++;
                tempoDecol += (tempo - aviao.getTempoEntrada());
                pistaUsada = true;
            } else if (!aterrissagem.vazia()) {
                Nodo aviao = aterrissagem.dequeue();
                System.out.println("Aviao " + aviao.getId() + " pousou na pista " + pista);
                pousos++;
                esperaPouso += (tempo - aviao.getTempoEntrada());
                pistaUsada = true;
            } else if (!decolagem.vazia()) {
                Nodo aviao = decolagem.dequeue();
                System.out.println("Aviao " + aviao.getId() + " decolou na pista " + pista);
                decolagens++;
                tempoDecol += (tempo - aviao.getTempoEntrada());
            }
        }
    }

    public void mostrar() {
        System.out.println("\nFila pouso pista 1:");
        if (filaA1.vazia()) {
            System.out.println("[ vazia ]");
        } else {
            Nodo aux = filaA1.getInicio();
            while (aux != null) {
                System.out.print("ID " + aux.getId() + " (C:" + aux.getCombustivel() + ") -> ");
                aux = aux.getProximo();
            }
            System.out.println("fim");
        }

        System.out.println("Fila pouso pista 2:");
        if (filaA2.vazia()) {
            System.out.println("[ vazia ]");
        } else {
            Nodo aux = filaA2.getInicio();
            while (aux != null) {
                System.out.print("ID " + aux.getId() + " (C:" + aux.getCombustivel() + ") -> ");
                aux = aux.getProximo();
            }
            System.out.println("fim");
        }

        System.out.println("Fila decolagem pista 1:");
        if (filaD1.vazia()) {
            System.out.println("[ vazia ]");
        } else {
            Nodo aux = filaD1.getInicio();
            while (aux != null) {
                System.out.print("ID " + aux.getId() + " -> ");
                aux = aux.getProximo();
            }
            System.out.println("fim");
        }

        System.out.println("Fila decolagem pista 2:");
        if (filaD2.vazia()) {
            System.out.println("[ vazia ]");
        } else {
            Nodo aux = filaD2.getInicio();
            while (aux != null) {
                System.out.print("ID " + aux.getId() + " -> ");
                aux = aux.getProximo();
            }
            System.out.println("fim");
        }

        System.out.println("\nEmergencias totais: " + emergencias);

        if (pousos > 0) {
            System.out.println("Tempo medio espera pouso: " + (double) esperaPouso / pousos);
        }
        if (decolagens > 0) {
            System.out.println("Tempo medio espera decolagem: " + (double) tempoDecol / decolagens);
        }
    }
}