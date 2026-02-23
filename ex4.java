import javax.swing.JOptionPane;

public class ex4 {

    public static void main(String[] args) 
    {

    	int tam, cont;
		tam = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero para o tamanho do vetor: "));
        int vet[ ] = new int[tam]; 
        
        for (cont = 0; cont < tam ; cont++)
        {
        	vet[cont] = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor inteiro, positivo ou negativo:"));
        }

        int totalNegativos = contarNegativos(vet, vet.length);

        System.out.println("Total de elementos negativos: " + totalNegativos);
    }

    public static int contarNegativos(int[] vetor, int n) 
    {
        /*
         * CONDIÇÃO DE PARADA:
         * Quando n for igual a 0, significa que todos os elementos do vetor já foram analisados.
         * Retorna 0 
         */
    	
        if (n == 0) 
        {
            return 0;
        }

        /*
         * Como escrever a função para o termo n em função do termo anterior:
         * A quantidade de negativos até a posição n 
         * é igual à quantidade de negativos até (n - 1)
         * somada a 1 se o elemento atual (vetor[n - 1]) for negativo,
         * ou somada a 0 se não for negativo.
         */

        if (vetor[n - 1] < 0) 
        {
            return 1 + contarNegativos(vetor, n - 1);
        } 
        
        else 
        {
            return contarNegativos(vetor, n - 1);
        }
    }
}