


public class test_final {
	
	public static void main (String[] args) {
		
		int i, j, S, n, c;
		System.out.println("donnez un n");
		n = Lire.i();
		while (n<0 || n>250){
			System.out.println("donnez un nouveau n");
			n = Lire.i();
		}
		c = 0;
		for(i=1;i<=(n/2+1);i++){
			j = i+1;
			S = i;
			while (S<n){
				S += j;
				j += 1;
				}
			if (S==n){
				c += 1;
				S = i;
				j = i+1;
				System.out.println(n+":"+i);
				while (S != n ){
					System.out.println(j);
					j += 1;
					S += j;
					}
				}
			}
		System.out.println(c);
	}
}

