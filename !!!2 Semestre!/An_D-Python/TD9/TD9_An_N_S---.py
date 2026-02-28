# -*- coding: utf-8 -*-
"""
Created on Thu Jan  2 22:17:09 2025

@author: 1
"""

def tri_selection(liste):
    # On parcourt la liste
    for i in range(len(liste)):
        # On suppose que le premier élément non trié est le plus petit
        min_index = i
        
        # On cherche le plus petit élément dans la portion non triée de la liste
        for j in range(i + 1, len(liste)):
            if liste[j] < liste[min_index]:
                min_index = j
        
        # Si le plus petit élément n'est pas déjà à la bonne position, on l'échange
        if min_index != i:
            liste[i], liste[min_index] = liste[min_index], liste[i]


# Exemple d'utilisation
liste = [64, 25, 12, 22, 11]
tri_selection(liste)

print(liste)  # Affiche la liste triée : [11, 12, 22, 25, 64]




