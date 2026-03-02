package view;
import javax.swing.JOptionPane;
import java.util.Arrays;
import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao  operacao = new Operacao();
		int[] vetor = new int[20];
		int n, tamanho;
		do 
		{
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite a posição a ser encontrada: "));
		}
		while (n < 0 || n > 19);
		vetor = operacao.fibonacci(vetor);
		tamanho = vetor.length - 1;
		System.out.println(Arrays.toString(vetor));
		System.out.println("O valor na posição " + n + " corresponde a " + operacao.posicao(vetor,tamanho, n));
	}
}
