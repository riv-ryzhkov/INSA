#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Created on Mon Feb 21 11:40:34 2022

@author: Mathieu + Igor Ryzhkov
"""

import numpy as np
import math
import scipy.optimize as resol
import matplotlib.pyplot as plt

############################################
##########     Exercice 1 :    #############
############################################


# def Phi0(x):
#     y = 20 / (x**2 + 2*x + 10)
#     return y

# ######## question 2 : ##########
    
# def PtFixe(eps):
#     n = math.floor(-np.log(eps)/np.log(2)) + 1
#     print('n1 =', n, '# point fixe (teorique)')
#     x = 1
#     for i in range(n):
#         x = Phi0(x)
#     return x

# eps = 10**(-10)
# alpha1 = PtFixe(eps)
        
# print('alpha1 =', alpha1, '# point fixe (teorique)\n')


# ############### riv ############################

# alpha_exct = 1.3688081078213725

# res = []
# count = 0
# x = 1
# while (abs(x - alpha_exct) >= eps):
#     count += 1
#     res.append(x)
#     x = Phi0(x)
#     print(f'x{count} =', x)

# print('count =', count, '# point fixe (pratique)')
# print('alpha_ =', x, '# point fixe (pratique)\n')



# plt.plot(res)
# plt.show()
# ######## question 3 : ##########
    
    
# def dicho(a, b, eps, f):
#     c = 0.5 * (a + b)
#     n = math.floor(np.log((b - a)/eps) / np.log(2)) + 1
#     print('n2 =', n, '# teorique')
#     for i in range(n):
#         if (f(a) * f(c) <= 0):
#             b = c
#         else:
#             a = c
#         c = 0.5 * (a + b)
#     return c


# def f(x):
#     y = x**3 + 2 * x**2 + 10 * x - 20
#     return y

# eps = 10**(-16)
# alpha2 = dicho(1, 2, eps, f)

# print('alpha2 =', alpha2, '# dichotomique\n')

# # Voir le document Centrale Supelec : Analyse Numérique pour fsolve
# # resol.fsolve(f, 1.)

# alpha3 = resol.fsolve(f, 1.)[0]

# print('alpha3 =', alpha3, '# resol.fsolve(f, 1.)')

# # On obtient une approximation à la précision machine de alpha.
# # Attention la précision de fsolve dépend du choix de x0.

# ######## question 4 : ##########


# N = 40
# err = np.zeros(N + 1)
# x0 = 1
# x = x0
# err[0] = abs(x - alpha2);

# for i in range(N):    # point fixe
#   x = Phi0(x)
#   err[i + 1] = abs(x - alpha2)


# plt.plot(np.log(err))

# # On obtient bien une droite. Déterminons son coefficient directeur.

# ordo = np.zeros(N + 1)

# for i in range(N + 1):
#     ordo[i] = -0.82 * i    # 0.82
    

# plt.plot(ordo)
# plt.title('Exercice 1, question 4') 
# plt.show()

# # # Le coefficient directeur est environ -0.82

# # # On en déduit que la convergence est géométrique avec k=0.44








# ############################################
# ##########     Exercice 2 :    #############
# ############################################



# # ######## question 3 : ##########


# # --- 1. Définition des fonctions ---

# def f(x):
#     """Fonction test : x^2 - 2"""
#     return x**2 - 2

# def df(x):
#     """Dérivée de f(x) = x^2 - 2"""
#     return 2 * x

# def g(x):
#     """Cas test iii : f(x) = |x|^(1/2)"""
#     return np.sqrt(np.abs(x))

# # --- 2. Méthodes demandées ---

# def Lag(f, a, b, n):
#     """Méthode de Lagrange (Sécante avec un point fixe b)"""
#     s = a
#     history = []
#     for i in range(n):
#         # Formule de l'exercice 2.1 
#         s = (s * f(b) - b * f(s)) / (f(b) - f(s))
#         history.append(s)
#     return history

# def Newt2(f, df, a, b, n):
#     """Méthode de Newton (Initialisée en b)"""
#     xn = b
#     history = []
#     for i in range(n):
#         # x_{n+1} = x_n - f(x_n)/f'(x_n)
#         xn = xn - f(xn) / df(xn)
#         history.append(xn)
#     return history

# # --- 3. Paramètres et Calculs ---

# alpha = np.sqrt(2)  # Valeur exacte de la racine
# n_it = 15           # Nombre d'itérations
# a, b = 0, 2         # Intervalle [a, b] 

# # Calcul des suites 
# sol_lag = Lag(f, a, b, n_it)
# sol_newt = Newt2(f, df, a, b, n_it)

# # Calcul des erreurs e_n = |x_n - alpha| 
# err_lag = [abs(x - alpha) for x in sol_lag]
# err_newt = [abs(x - alpha) for x in sol_newt]

# # --- 4. Graphique de convergence ---

# plt.figure(figsize=(10, 6))

# #  x^2 - 2


# # plt.plot(range(1, n_it + 1), err_lag, 'b-o', label=r'Lagrange: $f(x) = x^2 - 2$')
# # plt.plot(range(1, n_it + 1), err_newt, 'r-s', label=r'Newton: $f(x) = x^2 - 2$')


# plt.semilogy(range(1, n_it + 1), err_lag, 'b-o', label=r'Lagrange: $f(x) = x^2 - 2$')
# plt.semilogy(range(1, n_it + 1), err_newt, 'r-s', label=r'Newton: $f(x) = x^2 - 2$')




# plt.title("Comparaison de la convergence (Échelle logarithmique)")
# plt.xlabel("Nombre d'itérations (n)")
# plt.ylabel(r"Erreur $e_n = |x_n - \alpha|$")
# plt.grid(True, which="both", linestyle="--", alpha=0.7)
# plt.legend()
# plt.show()


# # --- 5. Résultats numériques ---

# print('Le resultat exacte =', np.sqrt(2), )
# print(f"{'n':<4} | {'Lagrange (x_n)':<20} | {'Newton (x_n)':<20}")
# print("-" * 50)
# for i in range(15):  # Affichage des 10 premières itérations
#     print(f"{i+1:<4} | {sol_lag[i]:<20.15f} | {sol_newt[i]:<20.15f}")

# plt.show()














####### question 4 : ##########


# Cas test 1 : f(x)=x^2-2 et alpha=sqrt(2)

n = 20
a = 0
b = 2

errL = np.zeros(n + 1)
alpha = np.sqrt(2)
s = a
errL[0] = np.abs(s - alpha)

for i in range(n):
    s = (s * f(b) - b * f(s)) / (f(b) - f(s))
    errL[i+1] = np.abs(s - alpha)


# Montrons que la convergence est géométrique.

x_arg = np.linspace(a, b, n)
plt.title('Exercice 2, question 4, cas test 1') 
plt.plot(x_arg, f(x_arg), 'b', label=r'$f(x) = x^2 -2$', linewidth=2)
plt.legend(loc='upper left')
plt.show()


absc = [k for k in range(n+1)]
plt.title('Exercice 2, question 4, cas test 1 (La convergence)')
plt.plot(absc, np.log(errL))

ordo = np.zeros(n+1)

for i in range(n+1):
    ordo[i] = -1.8 * absc[i]



plt.plot(absc,ordo)
plt.show()



# Cas test 2 : f(x)=arctan(x) et alpha=0

def f(x):
    y = np.arctan(x)
    return y


n = 1000
a = -5
b = 2

errL = np.zeros(n+1)
alpha = 0
s = a
errL[0] = np.abs(s - alpha)

for i in range(n):
    s = (s * f(b) - b * f(s)) / (f(b) - f(s))
    errL[i+1] = abs(s - alpha)


# Montrons que la convergence est géométrique.
plt.title('Exercice 2, question 4, cas test 2')

x_arg = np.linspace(a, b, n)

plt.plot(x_arg, f(x_arg), 'b', label=r'$f(x) = arctan(x)$', linewidth=2)
plt.legend(loc='upper left')
plt.show()


plt.title('Exercice 2, question 4, cas test 2 (La convergence)')
absc = [k for k in range(n+1)]
plt.plot(absc, np.log(errL))

ordo = np.zeros(n+1)
for i in range(n+1):
    ordo[i] = -0.215 * absc[i]


plt.plot(absc, ordo)
plt.show()


# Cas test 3 : f(x)=sqrt(abs(x)) et alpha=0

def f(x):
    y = np.sqrt(np.abs(x))
    return y


n = 100
a = -1
b = 2

errL = np.zeros(n+1)
alpha = 0
s = a

for i in range(n):
    s = (s * f(b) - b * f(s)) / (f(b) - f(s))
    errL[i+1] = abs(s - alpha)


# La méthode diverge. 

plt.title('Exercice 2, question 4, cas test 3') 

x_arg = np.linspace(a, b, n)
plt.plot(x_arg, f(x_arg), 'b', label=r'$f(x) = |x|^{1/2}$', linewidth=2)
plt.legend(loc='upper left')
plt.show()


absc = [k for k in range(n+1)]
plt.title('Exercice 2, question 4, cas test 3 (Error)') 
plt.plot(absc, errL, color='green')
plt.show()

plt.title('Exercice 2, question 4, cas test 3 (La convergence)') 
plt.semilogy(absc, errL, color='red')
plt.show()


