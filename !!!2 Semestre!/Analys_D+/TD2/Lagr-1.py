import numpy as np
import matplotlib.pyplot as plt

def f(x):
    """Fonction f(x) = x^2 - 2 (Exercice 2 du TD)"""
    return x**2 - 2

def visualisation_lagrange(f, a, b, n_iters):
    # Préparation des données pour le tracé de la courbe
    x_vals = np.linspace(a - 0.2, b + 0.2, 500)
    y_vals = f(x_vals)
    
    plt.figure(figsize=(12, 8))
    plt.plot(x_vals, y_vals, 'red', label='f(x) = x² - 2', linewidth=2)
    plt.axhline(0, color='black', linewidth=1)  # Axe des abscisses
    plt.axvline(0, color='black', linewidth=1)  # Axe des ordonnées
    
    x_k = a
    fb = f(b)
    
    # Dégradé de couleurs pour visualiser la progression des itérations
    couleurs = plt.cm.viridis(np.linspace(0, 0.8, n_iters))

    print(f"{'Itération':<10} | {'x_k (Approximation)':<20}")
    print("-" * 35)

    for i in range(n_iters):
        fk = f(x_k)
        print(f"{i:<10} | {x_k:<20.10f}")
        
        # 1. Tracé de la corde entre (x_k, f(x_k)) et (b, f(b))
        plt.plot([x_k, b], [fk, fb], color=couleurs[i], linestyle='--', alpha=0.8, 
                 label=f'Corde {i}' if i < 3 else "")
        
        # 2. Calcul du point suivant via l'intersection avec y=0
        # Formule : x_{k+1} = (x_k*f(b) - b*f(x_k)) / (f(b) - f(x_k))
        x_next = (x_k * fb - b * fk) / (fb - fk)
        
        # 3. Marquage du nouveau point sur l'axe
        plt.scatter([x_next], [0], color=couleurs[i], s=40, zorder=5)
        
        x_k = x_next

    # Configuration esthétique du graphique
    plt.title('Méthode de Lagrange (Méthode des Cordes) : Convergence vers $\sqrt{2}$', fontsize=14)
    plt.xlabel('x')
    plt.ylabel('f(x)')
    plt.legend(loc='lower right')
    plt.grid(True, linestyle=':', alpha=0.6)
    
    # Annotations des points fixes du TD
    plt.annotate(f'b = {b}', (b, fb), textcoords="offset points", xytext=(5,10), ha='center')
    plt.annotate(f'x_0 = {a}', (a, f(a)), textcoords="offset points", xytext=(0,-15), ha='center')
    
    plt.show()

# Lancement de la simulation pour 6 itérations (pour la clarté visuelle)
visualisation_lagrange(f, a=0, b=2, n_iters=8)