# -*- coding: utf-8 -*-
"""
Created on Thu Jan  2 19:53:05 2025

@author: 1
"""

########################################################
# Exercice 1    Calcul d'intégrale avec la méthode des rectangles

import math



def f(x):
    # Exemple : résoudre f(x) = x^2
    return x**2


def rectangle_gauche(a, b, n):
    dx = (b - a) / n
    result = 0
    for i in range(n):
        x = a + i * dx
        result += f(x) * dx
    return result


# Paramètres
a, b = 0, 1
n = 10

# Calcul
gauche = rectangle_gauche(a, b, n)
exacte = 1 / 3

# Résultats
print(f"Méthode des rectangles à gauche : {gauche}")
print(f"Valeur exacte                   : {exacte}")


# ..................................................

import math



def f(x):
    # Exemple : résoudre f(x) = x^2
    return x**2


def rectangle_droite(a, b, n):
    dx = (b - a) / n
    result = 0
    for i in range(1, n + 1):
        x = a + i * dx
        result += f(x) * dx
    return result


# Paramètres
a, b = 0, 1
n = 10

# Calcul
droite = rectangle_droite(a, b, n)
exacte = 1 / 3

# Résultats
print(f"Méthode des rectangles à droite : {droite}")
print(f"Valeur exacte                   : {exacte}")

# ..................................................

import math



def f(x):
    # Exemple : résoudre f(x) = x^2
    return x**2


def rectangle_centre(a, b, n):
    dx = (b - a) / n
    result = 0
    for i in range(n):
        x = a + i * dx + dx / 2
        result += f(x) * dx
    return result


# Exemple d'utilisation


# Paramètres
a, b = 0, 1
n = 10

# Calcul
centre = rectangle_centre(a, b, n)
exacte = 1 / 3

# Résultats
print(f"Méthode des rectangles centrés  : {centre}")
print(f"Valeur exacte                   : {exacte}")


########################################################

# Exercice 2    Calcul d'intégrale avec la méthode des trapèzes

def f(x):
    # Exemple : résoudre f(x) = x^2
    return x**2


def trapezoidal_method(a, b, n):
    """
    Méthode des trapèzes pour calculer une intégrale définie.

    Paramètres :
    - f : fonction à intégrer,
    - a : borne inférieure,
    - b : borne supérieure,
    - n : nombre de sous-intervalles.

    Retourne :
    - La valeur approximative de l'intégrale.
    """
    
    h = (b - a) / n  # Largeur des sous-intervalles
    result = (f(a) + f(b))/2  # Termes aux bornes

    for i in range(1, n):
        x_i = a + i * h
        result += f(x_i)

    return result * h

# Exemple d'utilisation


# Bornes et nombre de sous-intervalles
a, b = 0, 1
n = 10

# Calcul de l'intégrale
approx = trapezoidal_method(a, b, n)
exacte = 1 / 3       # Valeur exacte pour f(x) = x^2 sur [0, 1]
error = abs(approx - exacte)

print(f"Valeur approximative de l'intégrale   : {approx}")
print(f"Valeur exacte                         : {exacte}")
print(f"Erreur par rapport à la valeur exacte : {error}")
