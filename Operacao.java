package controller;
public class Operacao {
	public Operacao()
	{
		super();
	}
	public int[] fibonacci(int[] vetor)
	{
		int i;
		vetor[0] = 1;
		vetor[1] = 1;
		for (i = 2; i < 20; i ++)
		{
			vetor[i] = vetor[i - 1] + vetor[i - 2];
		}
		return vetor;
	}
	public int posicao(int[] vetor, int tamanho, int n)
	{
		if (tamanho >= 0)
		{
			if (tamanho == n)
			{
				return vetor[tamanho]; //condicao de parada
			}
			return posicao(vetor, tamanho - 1, n); //chamada de passo
		}
		else //chamada de passo
		{
			return posicao(vetor, tamanho - 1, n);
		}
	}
}
