/*		Bataille navale
-Maël Maillet
-
-*/



public class BN1 {
	
	Matrice mat = new Matrice();

	public void show () { // Affiche la grille
		System.out.println("    A   B   C   D   E   F   G   H   I   J");
		System.out.println("  ╔═══════════════════════════════════════╗");
		for (int row=0; row<9; row++) {
			System.out.print((row+1)+" ║");
			for (int column=0; column<9; column++) {
				System.out.print(" "+this.mat.visible(column,row)+" │");
			}
			System.out.print(" "+this.mat.visible(9,row)+" ║");
		System.out.println();
		System.out.println("  ║───┼───┼───┼───┼───┼───┼───┼───┼───┼───║");
		}
		System.out.print(10+"║");
		for (int column=0; column<9; column++) {
			System.out.print(" "+this.mat.visible(column,9)+" │");
		}
		System.out.print(" "+this.mat.visible(9,9)+" ║");
		System.out.println();
		System.out.println("  ╚═══════════════════════════════════════╝");
	}


	public void proba () { // Affiche la heatmap
		System.out.println("    A   B   C   D   E   F   G   H   I   J");
		System.out.println("  ╔═══════════════════════════════════════╗");
		for (int row=0; row<9; row++) {
			System.out.print((row+1)+" ║");
			for (int column=0; column<9; column++) {
				System.out.print(" "+this.mat.read(column,row)+" │");
			}
			System.out.print(" "+this.mat.read(9,row)+" ║");
		System.out.println();
		System.out.println("  ║───┼───┼───┼───┼───┼───┼───┼───┼───┼───║");
		}
		System.out.print(10+"║");
		for (int column=0; column<9; column++) {
			System.out.print(" "+this.mat.read(column,9)+" │");
		}
		System.out.print(" "+this.mat.read(9,9)+" ║");
		System.out.println();
		System.out.println("  ╚═══════════════════════════════════════╝");
	}
	

	public void flood () { // Rempli la grille d'eau
		int i,j;
		for (i=0; i<10; i++) {
			for (j=0; j<10; j++) {
				this.mat.write(i,j,0);
			}
		}
	}
	
	
	
	public void placeline (int x1, int y1, int x2, int y2, int type) { // Place un bateau entre (x1,y1) et (x2,y2)
		int len = type/10;
		if (x1-x2==0) {
			int edge = Math.min(y1,y2);
			for (int i=edge; i<edge+len; i++) {
				this.mat.write(x1,i,type);
			}
		} else if (y1-y2==0) {
			int edge = Math.min(x1,x2);
			for (int i=edge; i<edge+len; i++) {
				this.mat.write(i,y1,type);
			}
		}
	}
	
	

	public int checkplace (int x1, int y1, int x2, int y2, int type) { // Renvoie 0 si le placement est bon, 1 si c'est pas aligné, 2 si c'est hors limite, 3 si c'est pas la bonne taille, 4 si ya dejà un bateau dans la zone
		int width = x1-x2;
		int height = y1-y2;
		if (height!=0 && width!=0) {
			return 1;
		}
		int len;
		if (height==0) {
			len = Math.abs(width)+1;
		} else {
			len = Math.abs(height)+1;
		}
		if (len != type/10) {
			return 3;
		}
		int i;
		int j;
		for (i=-1; i<2; i++) {
			for(j=-1; j<2; j++) {
			if (this.mat.read(x1+i,y1+j) != 0 || this.mat.read(x2+i,y2+j) != 0) {
				return 4;
			}
		}}
			
		
		int edge;
		if (height==0) {
			edge = Math.min(x1,x2);
			for (i=edge; i<edge+len; i++) {
				if (this.mat.read(i,y1-1) != 0 ||this.mat.read(i,y1) != 0 || this.mat.read(i,y1+1) != 0) {
					return 4;
				}
			}
		} else {
			edge = Math.min(y1,y2);
			for (i=edge; i<edge+len; i++) {
				if (this.mat.read(x1-1,i) != 0 || this.mat.read(x1,i) != 0 || this.mat.read(x1+1,i) != 0) {
					return 4;
				}
			}
		}
		return 0;
	}

	public int attack (int x, int y) { // Renvoie 0 si touche rien, 1 si touche un bateau, 2 si c'est touché coulé
		if (this.mat.read(x,y)==0) {
			this.mat.write(x,y,110);
			return 0;
		}
		int destroyed = this.mat.read(x,y);
		this.mat.write(x,y,100);
		if (this.mat.search(destroyed)) {
			return 1;
		}
		return 2;
	}

	public int read(int x, int y) {
		return this.mat.read(x,y);
	}

	public void write(int x, int y, int val) {
		this.mat.write(x,y,val);
	}
	
	public boolean estTermine() {
        for (int i=0; i<10; i++) {
            for (int j=0; j<10; j++) {
                int val = this.mat.read(i,j);
                // Si la case n'est pas de l'eau (0) 
                // ET n'est pas un tir touché/raté (100 ou 110 comme dans attack)
                if (val != 0 && val != 100 && val != 110) {
                    // Alors il reste un morceau de bateau vivant !
                    return false; 
                }
            }
        }
	return true;
}
	
	
}

