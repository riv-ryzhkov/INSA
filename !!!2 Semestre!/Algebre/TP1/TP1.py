#!/usr/bin/env python3
# -*- coding: utf-8 -*-
# """
# Created on Thu Mar 25 14:51:36 2021

# @author: jrh & riv


# """
# print('Hello, world!')




# a = 5
# b = 'Hello'
# print(a, b)





################# Mutables et Immuables

################# Immuables (int,float,bool,tuple,frozenset)

# a = 3
# print('a =', a, id(a), type(a))
# b = a
# print('b =', b, id(b), type(b))
# print()

# b = 7
# print('a =', a, id(a), type(a))
# print('b =', b, id(b), type(b))
# print()

# b = 3.14159
# print('a =', a, id(a), type(a))
# print('b =', b, id(b), type(b))
# print()

# b = 'Hello'
# print('a =', a, id(a), type(a))
# print('b =', b, id(b), type(b))


################# Mutables (list,set,dict)

# l1 = [1, 2, 3]
# l2 = l1

# print('l1=', l1, id(l1))
# print('l2=', l2, id(l2))

# l1.append(44444)
# print('l1=', l1, id(l1))
# print('l2=', l2, id(l2))

###########################################


# a = 1.123456789012345678454576

# print(a)

# a = 1+1e-16
# print(a)
# print(a-1)

# b = 1+1e-16
# print(b)
# print(b-1)

# print(.1)

# print(.2)

# print(.1 + .2)

###################################
# print(pi)

# from math import *
# import math


# print(*dir(math), sep='\n')

# print(math.pi)
# print(pi)

# print(sin(1))
# print(cos(pi))
# print(exp(3))
# print(e)
# print(e**3)
# print(exp(3))
# print(exp(3)-e**3)


##################################
################################### riv

# print(e**3)
# print(exp(3))



# print(exp(3)-e**3)

# tolerance = 1e-14

# if abs(exp(3) - e**3) <= tolerance:
#     print("Pratiquement égaux")
# else:
#     print("Différents")



# print(isclose(exp(3), e**3))                #  1е-9
# print(isclose(exp(3), e**3, rel_tol=1e-16))


# a = 5
# b = 7
# print(a + b)


######################### LIST

# L = [7, 'hello', 2.23424, True]

# print('L=', L)
# print('L[0] =', L[0])
# print('L[3] =', L[3])
# print('L[-1] =', L[-1])
# print('L[-3] =', L[-3])

# print('len =', len(L))
# L.append(4)
# print('L=', L)
# print('len =', len(L))
# print('L[1:4] =', L[1:4])
# print('L[:4] =', L[:4])
# print('L[2:] =', L[2:])
# print('L+L =', L+L)
# print('L*3 =', L*3)
# print('='*40)
# print('*'*40)

#################################

# l = [i**2 for i in range(35, 20, -2)]

# print(l)

# a = 5
# b = 'Hello'
# print(a, b)

# a, b = b, a
# print(a, b)



##########

# L = [-1, 4, 15, -8, 10]
# L2 = [0, 3, 5, -18, 20]

# print(L)
# print(L2)
# print([L[i]+L2[i] for i in range(len(L))])



# ###################### GRAPH
# from matplotlib.pyplot import *
# from numpy import *



# a = [2,4,6,2]
# b = [2,6,2,2]
# plot(a,b)
# fill(a,b, color="red")


# a = [2,2,4,4,6,4,4,2]
# b = [4,6,6,7,5,3,4,4]
# plot(a,b)
# fill(a,b, color="C4")



# x = linspace(0, 2*pi, 100)
# print(len(x))

# y = cos(2*x)-sin(x/2)
# print(len(y))


# plot(x,y)
# print(x)

###################################

# Exercice 1

# M = [[1,2,3,4],[5,6,7,8]]
# N = [[9,1,8,2],[7,3,6,4]]


# print(M)
# # print("len(M)=", len(M))
# # print("len(M[0])=", len(M[0]))
# print()
# print(*M, sep='\n')
# print()
# print(*N, sep='\n')
# print()

# l = [1, 2, 3, 4]
# print(l)
# print(*l, sep='    ')

# print('Hello', 1, 45.67567, sep='==>')


# # Somme de deux matrices
###################### riv
# S = []
# for i in range(len(M)):
#     S.append([])
#     for j in range(len(M[0])):
#         S[i].append(M[i][j]+N[i][j])
    



# S = [[M[i][j]+N[i][j] for j in range(len(M[0]))] for i in range(len(M))]

# print(*S, sep='\n')


####################################################################

# Exercice 2

# On trace le graphe de la fonction et on ajoute l'axe des abscisses.
# On localise ainsi la racine recerchée et on modifie ensutie les 
# bornes de x pour améliorer la précision. 

# x = linspace(-5, 5, 100)
# y = x**2 - 2
# # # y = 1/pi * sin(pi*x)
# y = 3*x**2 - 12*x +3

# # print(type(x), x)
# # print(type(y), y)

# plot(x,y)

# # z = 1/x

# z = 0*x
# plot(x,z)



# show()





# ##################### riv
# print(2>3)
# print(2<3)
# y = 2 < 3
# print(y)
# print(y + 1)
# print(y - 4)
# print(y * 5)

# ################## riv 

# x = linspace(0, 4, 100)
# y = (x<2)*2 + (x>=2)*4 + (x>=3)*(-1)
# plot(x,y)
############################################


# x = linspace(0.000001,3,100)

# # y = (x>1)*(1/x)
# y = (x<1)*(1+sin(pi*x)/pi) + (x>=1)*(1/x)


# plot(x,y)

# On constate que la fonction est au moins de classe C1, 
# le recollement en 1 est continu et semble dérivable.




###################################

# Exercice 3

# x = linspace(-pi, pi, 100)
# y = cos(x)
# y = exp(x)
# y = 3 * sin(2-x) + cos(2*x)

# On calcule les taux d'accroissement du vecteur Y.
# Ce vecteur est de taille 100 mais nous ne pourrons calculer que 99 
# taux d'accroissements. C'est pourquoi on extrait de Y les 99 premiers
# éléments et les 99 derniers.

########## riv

# d = []
# for i in range(99):
#     d.append((y[i+1]-y[i])/(x[i+1]-x[i]))

# plot(d)

#####################

# derivee = (y[1:100]-y[0:99])/(x[1:100]-x[0:99])



# plot(x[0:99], derivee)
# plot(x[0:99], y[0:99])

# z = -sin(x)
# plot(x[0:99], z[0:99])


# On reconnaît le graphe de -sin entre -2 et 2









