package buble;

public class Buble {
	public static void ordenacao_bubbleSort(int[ ] vetor)   {
        int out, in;
        int nElems = vetor.length;
        int temp = 0;
        for(out=nElems-1; out>0; out--) // loop externo (trás para frente)
            for(in=0; in<out; in++) // loop interno (em frente)
	            if( vetor[in] < vetor[in+1] ) { // fora de ordem?
	        	 	temp = vetor[in];
	        	 	vetor[in] = vetor[in+1];
	        	 	vetor[in+1] = temp;         
	            }
} // fim bubbleSort()
	public static void main(String argv[])   {
		
		int[ ] vetor1 = new int[ ] {77,99,44,55,22,88,11,27,66,33};
		System.out.println("Antes da ordenação: ");
		for (int i=0;i<vetor1.length;i++)
		         System.out.print(" " + vetor1[i]);
		System.out.println();
		ordenacao_bubbleSort(vetor1);
		System.out.println("Depois da ordenação: ");
		for (int i=0;i<vetor1.length;i++)
		         System.out.print(" " + vetor1[i]);
	}
}
