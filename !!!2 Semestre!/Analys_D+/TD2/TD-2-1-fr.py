# -*- coding: utf-8 -*-
"""
Created on Sun Feb  1 15:51:28 2026

@author: riv
"""

import numpy as np
import matplotlib.pyplot as plt

# 1. Définition de la fonction point fixe issue de l'Exercice 1
# L'équation x^3 + 2x^2 + 10x - 20 = 0 est réécrite x = Phi_0(x) [cite: 6, 14, 16]



def f(x):
    return x**3 + 2*x**2 + 10*x - 20


def phi_0(x):
    return 20 / (x**2 + 2*x + 10)



######################## riv (method fraphique)

############ dicho

# x_min = 0
# x_max = 10
# x_vals = np.linspace(x_min, x_max, 100)
# y_vals = f(x_vals)
# z_vals = x_vals * 0
# plt.plot(x_vals, y_vals)
# plt.plot(x_vals, z_vals)
# plt.show()


#################### point fixe

# x_min = 0
# x_max = 10
# x_vals = np.linspace(x_min, x_max, 100)
# y_vals = phi_0(x_vals)

# plt.plot(x_vals, y_vals)
# plt.plot(x_vals, x_vals)
# plt.show()






##############################################
# 1. Résolution d'équation f(x)=0. Méthode dichotomie.

def f(x):
    return x**3 + 2 * x**2 + 10 * x - 20
    # return x**3 - 2*x - 5
    # return x**2 - 2
    # return 2*cos(x)-sin(2*x)-1



def dichotomie(f, a, b, eps):
    if f(a) * f(b) >= 0:
        raise ValueError("La condition f(a) * f(b) < 0 n'est pas respectée.")

    iteration = 0
    while abs(b - a) > eps:
        iteration += 1
        m = (a + b) / 2
        if f(m) == 0:  # Solution exacte trouvée
            return m, iteration
        elif f(a) * f(m) < 0:
            b = m
        else:
            a = m
        
        w1 = [m, m]
        w2 = [0, -10]
        plt.plot(w1, w2)


    return (a + b) / 2, f(m), iteration




# # Test de la fonction
# a, b = 0.8, 1.5
# eps = 1e-3
# solution, res, iterations = dichotomie(f, a, b, eps)
# print(f"Solution approchée : {solution}")
# print(f'Fonction f(x) : {res}')
# print(f"Nombre d'itérations : {iterations}")


# xx = np.linspace(a, b, int((b-a)/eps))
# yy = f(xx)

# plt.xlim(a, b)
# plt.ylim(-10, 3)
# plt.plot(xx, yy)

# zz = 0 * xx
# plt.plot(xx,zz)
# plt.show()



######################################################

# 2. Paramètres initiaux (données du TD)
x_0 = 1.0  # Point de départ donné dans l'énoncé [cite: 16]
iterations = 10  # Nombre d'itérations pour la visualisation
alpha = 1.368808107  # Solution de Léonard de Pise (Fibonacci) [cite: 8]

# Préparation des données pour le graphique
x_vals = np.linspace(0.5, 2.0, 400)
y_phi = phi_0(x_vals)

plt.figure(figsize=(10, 8))
plt.plot(x_vals, y_phi, 'b', label=r'$\Phi_0(x) = \frac{20}{x^2 + 2x + 10}$', linewidth=2)
plt.plot(x_vals, x_vals, 'g--', label='$y = x$', linewidth=1.5)

# 3. Algorithme du point fixe et tracé de la "toile d'araignée" (Cobweb plot)
# x_{n+1} = Phi_0(x_n) [cite: 13, 16]
x_n = x_0
for i in range(iterations):
    y_n = phi_0(x_n)
    
    # Ligne verticale : du point (x_n, x_n) vers la courbe (x_n, Phi_0(x_n))
    plt.plot([x_n, x_n], [x_n, y_n], 'r', linestyle='-', alpha=0.6)
    # Ligne horizontale : de la courbe vers la droite y = x pour trouver le nouveau x_n
    plt.plot([x_n, y_n], [y_n, y_n], 'r', linestyle='-', alpha=0.6)
    
    # Affichage des valeurs dans la console
    print(f"Itération {i+1} : x_{i+1} = {y_n:.10f}")
    
    x_n = y_n

# 4. Mise en forme du graphique pour l'Analyse Numérique [cite: 5]
plt.scatter([alpha], [alpha], color='black', zorder=5, label=f'Point fixe α ≈ {alpha:.4f}')
plt.annotate(f'  α ≈ {alpha:.4f}', (alpha, alpha), fontsize=12, fontweight='bold')

plt.title('TD2 : Méthode du Point Fixe - Convergence vers α', fontsize=14)
plt.xlabel('$x_n$')
plt.ylabel('$f(x_n)$')
plt.legend(loc='upper right')
plt.grid(True, linestyle=':', alpha=0.7)

# Limites pour une meilleure visibilité de la convergence
plt.xlim(0.8, 1.8)
plt.ylim(0.8, 1.8)
plt.show()





    



