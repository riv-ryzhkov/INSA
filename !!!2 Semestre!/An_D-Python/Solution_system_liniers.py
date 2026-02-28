# -*- coding: utf-8 -*-
"""
Created on Thu Jan  2 21:57:49 2025

@author: 1
"""

#####################################################
# Méthode avec NumPy


# import numpy as np



# def solve_linear_system(A, B):
#     """
#     Résout un système linéaire A * X = B.

#     Paramètres :
#     - A : matrice des coefficients (numpy array).
#     - B : vecteur des constantes (numpy array).

#     Retourne :
#     - X : vecteur solution.
#     """
#     try:
#         X = np.linalg.solve(A, B)
#         return X
#     except np.linalg.LinAlgError:
#         return "Le système n'a pas de solution unique (matrice singulière)."



# # Exemple d'utilisation
# if __name__ == "__main__":
#     # Définir la matrice A et le vecteur B
    
#     A = np.array([[2, 1, -1],
#                   [-3, -1, 2],
#                   [-2, 1, 2]])
    

    
#     B = np.array([8, -11, -3])

#     # Résolution
#     solution = solve_linear_system(A, B)
    
#     print("Solutions :", solution)

#########################################################

# Méthode manuelle

# def gaussian_elimination(A, B):
#     """
#     Implémente l'élimination de Gauss pour résoudre A * X = B.

#     Paramètres :
#     - A : matrice des coefficients.
#     - B : vecteur des constantes.

#     Retourne :
#     - X : vecteur solution.
#     """
#     n = len(B)
#     # Transformation en matrice augmentée
#     for i in range(n):
#         A[i].append(B[i])
    
#     # Élimination directe
#     for i in range(n):
#         for j in range(i+1, n):
#             ratio = A[j][i] / A[i][i]
#             for k in range(i, n+1):
#                 A[j][k] -= ratio * A[i][k]

#     # Remontée pour trouver les solutions
#     X = [0 for _ in range(n)]
#     for i in range(n-1, -1, -1):
#         X[i] = A[i][n]
#         for j in range(i+1, n):
#             X[i] -= A[i][j] * X[j]
#         X[i] = X[i] / A[i][i]

#     return X

# # Exemple d'utilisation
# if __name__ == "__main__":
#     # Définir le système
#     A = [[2, 1, -1],
#          [-3, -1, 2],
#          [-2, 1, 2]]
#     B = [8, -11, -3]

#     # Résolution
#     solution = gaussian_elimination(A, B)
#     print("Solutions :", solution)
