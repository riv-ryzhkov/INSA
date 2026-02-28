/*		Bataille navale
-Maël Maillet
-
-*/



public class Matrice {

    int[][] grille = {{0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0},
					  {0,0,0,0,0,0,0,0,0,0}};

    
    public int read (int x, int y) {
		if (x >= 0 && x <= 9 && y >= 0 && y <= 9) {
			return this.grille[y][x];
		}
		return 0;
    }

    public void write (int x, int y, int value) {
        this.grille[y][x] = value;
    }

    public boolean search (int value) {
		for (int i=0;i<10;i++) {
			for (int j=0;j<10;j++) {
				if (this.grille[i][j]==value) {
					return true;
				}
			}
		}
		return false;
	}

    public String visible (int x, int y) {
        int type = read(x,y)/10;
        if (type>0 && type<5) {
            return "■";
        }
        switch (type) {
            case 0 :
                return "~";
            
            case 10 :
                return "x";

            case 11 :
                return "o";
        }
        return "?";
    }		
}
