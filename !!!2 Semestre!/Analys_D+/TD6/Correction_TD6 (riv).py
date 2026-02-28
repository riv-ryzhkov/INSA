#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Created on Wed Apr  6 13:07:24 2022

@author: Mathieu
"""



# #########################################################
# ###########          Exercice 1               ###########
# #########################################################


import numpy as np
import matplotlib.pyplot as plt


#################### riv

# def affiche_m(m):
#     for row in m:
#         print(*row, sep=' \t')




######################################################
######   construction de matrices
######################################################

M = [[1,2,3], [4,5,6]]
N = [[1,0], [2,1], [3,2]]


# print(*M, sep='\n')
# print()
# print(*N, sep='\n')
# print()


# print((M + N), sep='\n')

# print(N * M)

# print('='*40)

# ################

# M = np.array(M)
# N = np.array(N)

# print(M)
# print(N)

# print(M + M)

# print(M * N)

# print('.'*40)

# print(np.dot(M, N))
# print()

# print(np.dot(N, M))
# print('.'*40)


# #####################################################

# a0 = np.zeros(4)
# print(a0, type(a0))


# a1 = np.ones(4)
# print(a1, type(a1))


# a00 = np.zeros((4, 4))
# print(a00, type(a00))


# a11 = np.ones((4, 4))
# print(a11)



# ad0 = np.diag(a1)
# print(ad0)

# ad1 = 2 * np.diag(a1)
# print(ad1)

# ad0_ = np.diag(ad0)
# print(ad0_)


# ad1_ = np.diag(ad1)
# print(ad1_)

# ################################################







# def Matrice(n):
#     C = np.zeros((n, n))
#     for i in range(n):
#         # C[i][i] = 1
#         C[i, i] = 1
#     return C


# print(Matrice(5))

















# def Matrice(n):
#     C = np.zeros((n, n))
#     for i in range(n):
#         C[i][n-1-i] = 1
#     return C


# print(Matrice(5))

















# def Matrice(n):
#     C = np.zeros((n, n))
#     for i in range(n):
#         C[i] = (i + 1) * np.ones((1, n))
#     return C


# print(Matrice(5))












# def Matrice(n):
#     C = np.zeros((n, n))
#     for i in range(n):
#             for j in range(n):
#                 C[i][j] = 1 + abs(j-i)
#     return C


# print(Matrice(5))













# def Matrice(n):
#     C = np.zeros((n, n))
#     for i in range(n):
#             for j in range(n):
#                 C[i][j] = n - abs(j-i)
#     return C


# print(Matrice(5))













# def Matrice(n):
#     d = [-2 for i in range(n)]
#     up = [1 for i in range(n-1)]
#     C = np.diag(d) + np.diag(up, 1) + np.diag(up, -1)
#     return C


# print(Matrice(5))







############# 1. Equation de Poisson


# def create_an(n):
#     an = [[0]*n for i in range(n)]
#     for i in range(n):
#         an[i][i] = 2
#         if i > 0:
#             an[i][i-1] = -1
#         if i < n - 1:
#             an[i][i+1] = -1
#     an = np.array(an)
#     return an


# print(create_an(5))







# def create_an(n):
#     an = []
#     for i in range(n):
#         an.append([0]*(i-1)+[-1]*(i>0)+[2]+[-1]*(i<n-1)+[0]*(n-i-2))
#     an = np.array(an)
#     return an


# print(create_an(5))



# def create_an(n):
#     an = np.zeros((n, n))
#     for i in range(n):
#         an[i, i] = 2
#         if i > 0:
#             an[i, i-1] = -1
#         if i < n - 1:
#             an[i, i+1] = -1
#     return an



# A = create_an(5)
# print(A)
# print('='*40)










def create_an(n):
    an = 2*np.diag(np.ones(n)) - np.diag(np.ones(n-1), -1) - np.diag(np.ones(n-1), 1)
    return an


# A = create_an(5)
# B = create_an(5)

# print(A)
# print('='*40)

# print(A*3)

# print(np.dot(A,B))






####################################################

# # Question 1.1 :
#######################


# n = 100
# an = create_an(n)
# print(np.linalg.cond(an))


#  [2, 1000]   pas = 100












# n_values = range(2, 1001, 100)  #  N [2; 1000]
# cond_values = []


# for n in n_values:
#     an = create_an(n)
#     cond_values.append(np.linalg.cond(an))

# plt.plot(n_values, cond_values ,marker='o', label='cond(AN)')
# plt.plot(n_values, [4*n**2/(np.pi**2) for n in n_values], label='4*N^2/pi^2')
# plt.xlabel('N')
# plt.ylabel('cond(AN)')
# plt.legend()
# plt.show()

####################################################

# # Question 1.2 (ver.2):


import numpy as np
import matplotlib.pyplot as plt
import numpy.linalg as alg    


# m = 8
# absc = np.zeros(m)
# ordo = np.zeros(m)
# ver = np.zeros(m) 
# for j in range(m):
#     n = 10 * 2**j # 
#     an = create_an(n)
#     absc[j] = n
#     ordo[j] = alg.cond(an)
#     ver[j] = 4 * n**2 /(np.pi**2)             # riv

# plt.title("Exercice 1, question 1")
# plt.plot(absc, ordo, color='b',marker='o',label='Conditionnement en fonction de n')
# plt.plot(absc, ver, color='r', marker='+', label='n^2')             # riv
# plt.legend()
# plt.grid()
# plt.show()






######################################
# # Question 1.3
######################################

# def f1(x):
#     return x**(-2)

# def f2(x):
#     return x**2


# x = np.linspace(3, 15, 50)
# y1 = f1(x)*2000
# y2 = f2(x)
# y = y1 + y2

# plt.plot(x, y1, label="l'error de la méthode des différences finies")   # l'error de la méthode des différences finies 
# plt.plot(x, y2, label="l'error à cause des effets d'arrondi")   # l'error à cause des effets d'arrondi
# plt.plot(x, y, label="l'error d'approximation")    # l'error d'approximation

# # plt.plot(np.log(x), np.log(y), label="l'error d'approximation logarithmique")

# plt.legend()
# # plt.grid()
# plt.show()




# # #########################################################
# # ###########          Exercice 2               ###########
# # #########################################################

import random


# La norme infinie correspond à la valeur absolue maximale parmi tous les éléments.

# def norm_infiny(tableau):
#     n = len(tableau)
#     z = np.abs(tableau[0])
#     for i in range(1, n):
#         if np.abs(tableau[i]) > z:
#             z = np.abs(tableau[i])
#     return z


##################################################

# a = ['2', '-45', 34, 67.667]

# print(list(map(int, a)))



########################################

# def norm_infiny(tableau):                 # riv
#     return max(map(abs, tableau))

def norm_infiny(tableau):                 # riv
    return np.linalg.norm(tableau, np.inf)

# t = [random.randint(-99, 99) for i in range(10)]
# print(t)
# print('norm_infiny =', norm_infiny(t))



##############################
# # Question 2.1.b. :
    
def jacobi(eps, x0, A, b):

    D = np.diag(np.diag(A))
    N = D - A
    DInv = alg.inv(D)
    xnm1 = x0
    xn = np.dot(np.dot(DInv, N), xnm1) + np.dot(DInv, b)
    n = 1
    s = norm_infiny(xn-xnm1) / norm_infiny(xn)
    Ms = [s]                        # riv
    while (s > eps):
        xnm1 = xn
        xn = np.dot(np.dot(DInv, N), xnm1) + np.dot(DInv, b)
        n = n + 1
        s = norm_infiny(xn-xnm1) / norm_infiny(xn)
        Ms.append(s)                # riv
        
    # plt.title("Exercice 1, question 1.b erreur")
    # plt.plot(Ms, color='b', marker='o', label='Erreur Jacobi')                    # riv
    # plt.grid()
    # plt.show()
    
    # plt.title("Exercice 1, question 1.b log erreur")
    # plt.plot(np.log(Ms), color='r', marker='o', label='Log Erreur Jacobi')           # riv
    # print('s=', s)                  # riv
    # print('xnm1=', xnm1[-1], sep='\n')             # riv
    # print('xn=', xn[-1], sep='\n')                 # riv
    # print('xn-xnm1=', (xn[-1]-xnm1[-1]), sep='\n')     # riv
    # plt.grid()
    # plt.show()
    
    return n, xn


t = 20
A = create_an(t)
b = np.zeros(t)
b[0] = 1
b[t-1] = 1
x0 = np.zeros(t) 
n, xn = jacobi(10**(-12), x0, A, b)

print('jacobi n=', n)






# # Question 2.2 :
    
def GaussSeidel(eps, x0, A, b):
    D = np.diag(np.diag(A))
    E = -np.tril(A, -1)  # tril(low) permet d'extraire la partie triangulaire inférieure de A.
    F = -np.triu(A, 1) # triu(up) permet d'extraire la partie triangulaire supérieure de A.
 
    M = D - E
    # print('M=D-E=', *M, sep='\n')
    
    MInv = alg.inv(M)
    # print('M-1=', *MInv, sep='\n')
    
    xnm1 = x0
    xn = np.dot(np.dot(MInv, F), xnm1) + np.dot(MInv, b)
    
    n = 1
    s = norm_infiny(xn-xnm1) / norm_infiny(xn)
    
    while (s > eps):
        xnm1 = xn
        xn = np.dot(np.dot(MInv, F), xnm1) + np.dot(MInv, b)
        n = n + 1
        s = norm_infiny(xn-xnm1) / norm_infiny(xn)
    return n, xn




t = 20
# t = 5
A = create_an(t)
b = np.zeros(t)
b[0] = 1
b[t-1] = 1
x0 = np.zeros(t)
n, xn = GaussSeidel(10**(-12), x0, A, b)

print('GaussSeidel n=', n)




# # # Question 3. :
# import numpy as np


def jacobi2(n, x0, A, b):
    D = np.diag(np.diag(A))
    N = D - A
    DInv = np.linalg.inv(D)
    xn = x0
    for i in range(n):
        xn = np.dot(np.dot(DInv, N), xn) + np.dot(DInv, b)
    return xn

# n = 50
# t = 20
# A = create_an(t)
# b = np.zeros(t)
# b[0] = 1
# b[-1] = 1
# x0 = np.zeros(t)
# print(jacobi2(n, x0, A, b))








def GaussSeidel2(n, x0, A, b):
    D = np.diag(np.diag(A))
    E = -np.tril(A, -1)  # tril permet d'extraire la partie triangulaire inférieure de A.
    F = -np.triu(A, 1) # triu permet d'extraire la partie triangulaire supérieure de A.
    M = D - E
    MInv = alg.inv(M)
    xn = x0
    for i in range(n):
        xn = np.dot(np.dot(MInv, F), xn) + np.dot(MInv, b)
    return xn





M = 50
t = 20
xe = np.ones(t)  #  la solution exacte [1. 1. 1. 1. 1. 1.]
A = create_an(t)
b = np.zeros(t)
b[0] = 1
b[t-1] = 1
x0 = np.zeros(t)
errjac = np.zeros(M)
errGS = np.zeros(M)

for i in range(M):
    xn = jacobi2(i+1, x0, A, b)
    errjac[i] = norm_infiny(xn-xe)
    xn = GaussSeidel2(i+1, x0, A, b)
    errGS[i] = norm_infiny(xn-xe)
    
    
# plt.title("Exercice 2, question 3 erreur")
# plt.plot(errjac, color='b', marker='o', label='Erreur Jacobi')
# plt.plot(errGS, color='r', marker='o', label='Erreur GS')
# plt.legend()
# plt.grid()
# plt.show()


# plt.title("Exercice 2, question 3 log(erreur)")
# plt.plot(np.log(errjac), color='b', marker='o', label='Log erreur Jacobi')
# plt.plot(np.log(errGS), color='r', marker='o', label='Log erreur GS')
# plt.legend()
# plt.grid()
# plt.show()

# La convergence des 2 méthodes est géométrique. Ce n'est pas étonnant
# puisque la construction des deux algorithmes est basée sur le 
# théorème du point fixe.



# Question 4.a. :
    
def Relax(eps, w, x0, A, b):
    D = np.diag(np.diag(A))
    E = -np.tril(A, -1)  # tril permet d'extraire la partie triangulaire inférieure de A.
    F = -np.triu(A, 1) # triu permet d'extraire la partie triangulaire supérieure de A.
    M = (1/w) * D - E
    N = ((1-w)/w) * D + F
    MInv = alg.inv(M)
    xnm1 = x0
    xn = np.dot(np.dot(MInv, N), xnm1) + np.dot(MInv, b)
    n = 1
    s = norm_infiny(xn-xnm1) / norm_infiny(xn)
    while (s > eps):
        xnm1 = xn
        xn = np.dot(np.dot(MInv, N), xnm1) + np.dot(MInv, b)
        n = n + 1
        s = norm_infiny(xn-xnm1) / norm_infiny(xn)
    return n, xn


# w = 1.9
# # n, xn = Relax(10**(-5), w, x0, A, b)
# n, xn = Relax(10**(-12), w, x0, A, b)
# print('Relax n=', n)



# Question 4.b. :

# On fixe :

n = 50

# ###### On fait varier w entre 1.5 et 1.9 :

ww = np.linspace(1.5, 1.9, 100)    
nn = len(ww)


# def Relax2(n, w, x0, A, b):
#     D = np.diag(np.diag(A))
#     E = -np.tril(A, -1)  # tril permet d'extraire la partie triangulaire inférieure de A.
#     F = -np.triu(A, 1) # triu permet d'extraire la partie triangulaire supérieure de A.
#     M = (1/w) * D - E
#     N = ((1-w)/w) * D + F
#     MInv = alg.inv(M)
#     xn = x0
#     for i in range(n):
#         xn = np.dot(np.dot(MInv, N), xn) + np.dot(MInv, b)
#     return xn

# err = np.zeros(nn);
# xe = np.ones(t)

# for i in range(nn):
#   w = ww[i]
#   xn = Relax2(n, w, x0, A, b)
#   err[i] = norm_infiny(xn-xe)
  
  
# plt.title("Exercice 2, question 4.b.")
# plt.plot(ww, err, color='b', marker='o')
# plt.grid()
# plt.show()



# En zoomant on observe l'existence d'un w optimal.


##################################################################
#############      Exercice 3.
##################################################################

import numpy as np

# Fonction pour résoudre le système et calculer les erreurs et le conditionnement

def solve_system(epsilon):
    # Définition de la matrice A et des vecteurs b et b perturbé
    A = np.array([[1, np.sqrt(1 + epsilon**2)],
                  [1, 1]])
    
    b = np.array([2, 2])
    
    b_perturbed = np.array([2 + epsilon, 2])
    
    # Résolution des systèmes linéaires
    x = np.linalg.solve(A, b)
    x_perturbed = np.linalg.solve(A, b_perturbed)
    
    # Calcul des erreurs relatives
    relative_error_b = np.linalg.norm(b_perturbed - b, np.inf) / np.linalg.norm(b, np.inf)
    relative_error_x = np.linalg.norm(x_perturbed - x, np.inf) / np.linalg.norm(x, np.inf)
    
    # Calcul du nombre de conditionnement avec np.linalg.cond()
    cond_A = np.linalg.cond(A, np.inf)
    
    return x, x_perturbed, relative_error_b, relative_error_x, cond_A

# Exemple d'appel de la fonction
epsilon = 0.01
x,x_perturbed, rel_err_b, rel_err_x, cond_A = solve_system(epsilon)

# Affichage des résultats
print('.'*40)
print(f"Solution originale x : {x}")
print(f"Solution avec perturbation x' : {x_perturbed}")
print(f"Erreur relative dans le second membre : {rel_err_b}")
print(f"Erreur relative dans la solution : {rel_err_x}")
print(f"Nombre de conditionnement de la matrice A : {cond_A}")

# !!!!!!!!!!!!!!
print(f"Nombre de conditionnement teoretique : {8/epsilon**2}")



##################################################### END



