package insa.bataillenavale.avance;

/**
 * [NOUVEAU] : Énumération des niveaux de difficulté pour l'IA.
 * 
 * Cette enum définit les différents comportements de l'IA :
 * 
 * - FACILE : L'IA tire complètement au hasard, sans stratégie.
 * 
 * - MOYEN : L'IA utilise la stratégie chasse-ciblage de base. Quand elle touche
 * un bateau, elle cherche autour.
 * 
 * - DIFFICILE : L'IA utilise chasse-ciblage + optimisations. Elle évite les
 * cases inutiles et utilise des patterns.
 * 
 * Utilisation : Difficulte niveau = Difficulte.MOYEN; IA ordi = new IA(plateau,
 * niveau);
 */
public enum Difficulte {

	FACILE_SANS_DEDOUBLONNAGE_TIR("Trés Facile", "Tirs aléatoires sans dédoublonnage des tirs"),

	FACILE("Facile", "Tirs aléatoires uniquement"),

	MOYEN("Moyen", "Stratégie chasse-ciblage"),

	DIFFICILE("Difficile", "Chasse-ciblage avancé avec patterns");

	// [NOUVEAU] : Attributs pour l'affichage
	private final String nom;
	private final String description;

	/**
	 * [NOUVEAU] : Constructeur de l'enum
	 * 
	 * @param nom         le nom affiché du niveau
	 * @param description une description du comportement de l'IA
	 */
	Difficulte(String nom, String description) {
		this.nom = nom;
		this.description = description;
	}

	/**
	 * @return le nom (ex: "Facile", "Moyen", "Difficile")
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * @return la description du comportement de l'IA
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * [NOUVEAU] : Affiche tous les niveaux disponibles (utile pour les menus)
	 */
	public static void afficherNiveaux() {
		System.out.println("Niveaux de difficulté disponibles :");
		int i = 0;
		for (Difficulte d : Difficulte.values()) {
			System.out.println("  " + i + ". " + d.getNom() + " - " + d.getDescription());
			i++;
		}
	}

	/**
	 * [NOUVEAU] : Retourne le niveau correspondant à un numéro (1, 2 ou 3)
	 * 
	 * @param choix le numéro du choix (0 = FACILE_SANS_DEDOUBLONNAGE_TIR, 1 = FACILE, 2 = MOYEN, 3 = DIFFICILE)
	 * @return le niveau de difficulté correspondant
	 */
	public static Difficulte depuisChoix(int choix) {
		switch (choix) {
		case 0:
			return FACILE_SANS_DEDOUBLONNAGE_TIR;
		case 1:
			return FACILE;
		case 2:
			return MOYEN;
		case 3:
			return DIFFICILE;
		default:
			return MOYEN; // Par défaut, niveau moyen
		}
	}
}