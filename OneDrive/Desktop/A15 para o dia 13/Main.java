import java.util.Random;
import java.util.Stack;

public class Main {

    private static final int NUMERO_SORTEIOS_FASE_1 = 100;
    private static final int NUMERO_SORTEIOS_FASE_2 = 100;

    static class Pilha {
        private Stack<Integer> stack = new Stack<>();
        private String nome;

        public Pilha(String nome) {
            this.nome = nome;
        }

        public void empilhar(int numero) {
            stack.push(numero);
        }

        public int desempilhar() {
            if (!stack.isEmpty()) {
                return stack.pop();
            }
            return -1; 
        }

        public int topo() {
            if (!stack.isEmpty()) {
                return stack.peek();
            }
            return -1; 
        }

        public boolean estaVazia() {
            return stack.isEmpty();
        }

        public int tamanho() {
            return stack.size();
        }

        public void imprimir() {
            Stack<Integer> tempStack = (Stack<Integer>) stack.clone(); 
            System.out.println("Pilha " + nome + ": (" + tamanho() + " elementos)");
            while (!tempStack.isEmpty()) {
                System.out.println(tempStack.pop());
            }
            System.out.println("---");
        }
    }

    public static void main(String[] args) {
        Pilha pilha1 = new Pilha("1");
        Pilha pilha2 = new Pilha("2");
        Pilha pilha3 = new Pilha("3");

        Random random = new Random();

        // FASE 1: Distribuição Inicial
        System.out.println("## 🚀 FASE 1: Distribuição Inicial (100 Sorteios de 1 a 9) ##");
        System.out.println("---");

        for (int i = 0; i < NUMERO_SORTEIOS_FASE_1; i++) {
            int numSorteado = random.nextInt(9) + 1; 

            if (numSorteado >= 1 && numSorteado <= 3) {
                pilha1.empilhar(numSorteado);
            } else if (numSorteado >= 4 && numSorteado <= 6) {
                pilha2.empilhar(numSorteado);
            } else { 
                pilha3.empilhar(numSorteado);
            }
        }
        
        System.out.println("✅ Distribuição inicial concluída. Tamanhos:");
        System.out.println("Pilha 1: " + pilha1.tamanho());
        System.out.println("Pilha 2: " + pilha2.tamanho());
        System.out.println("Pilha 3: " + pilha3.tamanho());
        System.out.println("---");


        // FASE 2: Movimentação entre Pilhas
        System.out.println("\n## 🔄 FASE 2: Movimentação (100 Sorteios de 1 a 3) ##");
        System.out.println("---");

        int i = 0;
        while (i < NUMERO_SORTEIOS_FASE_2 && !pilha1.estaVazia() && !pilha2.estaVazia() && !pilha3.estaVazia()) {
            
            int pilhaRecebedora = random.nextInt(3) + 1; 
            
            Pilha pilhaCeder1 = null;
            Pilha pilhaCeder2 = null;
            
            switch (pilhaRecebedora) {
                case 1:
                    pilhaCeder1 = pilha2;
                    pilhaCeder2 = pilha3;
                    break;
                case 2:
                    pilhaCeder1 = pilha1;
                    pilhaCeder2 = pilha3;
                    break;
                case 3:
                    pilhaCeder1 = pilha1;
                    pilhaCeder2 = pilha2;
                    break;
            }

            if (pilhaCeder1 != null && !pilhaCeder1.estaVazia() &&
                pilhaCeder2 != null && !pilhaCeder2.estaVazia()) {
                
                int numCeder1 = pilhaCeder1.desempilhar();
                int numCeder2 = pilhaCeder2.desempilhar();

                System.out.println(String.format("🔄 Sorteio %d (Pilha Recebedora: %d): Empilhando os números %d e %d na pilha %d", 
                                                    i + 1, pilhaRecebedora, numCeder1, numCeder2, pilhaRecebedora));

                Pilha pilhaRecebe = null;
                if (pilhaRecebedora == 1) pilhaRecebe = pilha1;
                else if (pilhaRecebedora == 2) pilhaRecebe = pilha2;
                else if (pilhaRecebedora == 3) pilhaRecebe = pilha3;
                
                pilhaRecebe.empilhar(numCeder1);
                pilhaRecebe.empilhar(numCeder2); 

                i++;
            }
        }

        // Impressão Final e Mensagem de Encerramento
        System.out.println("\n## 🏁 ENCERRAMENTO ##");
        
        String motivoEncerramento = "";
        if (i == NUMERO_SORTEIOS_FASE_2) {
            motivoEncerramento = "O programa foi encerrado porque o total de " + NUMERO_SORTEIOS_FASE_2 + " números sorteados na Fase 2 foi atingido.";
        } else if (pilha1.estaVazia()) {
            motivoEncerramento = "O programa foi encerrado porque a Pilha 1 está vazia.";
        } else if (pilha2.estaVazia()) {
            motivoEncerramento = "O programa foi encerrado porque a Pilha 2 está vazia.";
        } else if (pilha3.estaVazia()) {
            motivoEncerramento = "O programa foi encerrado porque a Pilha 3 está vazia.";
        }

        System.out.println(motivoEncerramento);
        System.out.println("---");
        
        // Imprime o estado final das pilhas
        System.out.println("### Estado Final das Pilhas: ###");
        pilha1.imprimir();
        pilha2.imprimir();
        pilha3.imprimir();
    }
}