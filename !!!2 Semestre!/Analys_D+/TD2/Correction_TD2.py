#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Created on Mon Feb 21 11:40:34 2022

@author: Mathieu
"""

import numpy as np
import math
import scipy.optimize as resol
import matplotlib.pyplot as plt

############################################
##########     Exercice 1 :    #############
############################################


def Phi0(x):
    y = 20 / (x**2 + 2*x + 10)
    return y

######## question 2 : ##########
    
def PtFixe(eps):
    n = math.floor(-np.log(eps)/np.log(2)) + 1
    print('n1 =', n)
    x = 1
    for i in range(n):
        x = Phi0(x)
    return x

eps = 10**(-16)
alpha1 = PtFixe(eps)
        
print('alpha1 =', alpha1)

######## question 3 : ##########
    
    
def dicho(a, b, eps, f):
    c = 0.5 * (a + b)
    n = math.floor(np.log((b - a)/eps) / np.log(2)) + 1
    print('n2 =', n)
    for i in range(n):
        if (f(a) * f(c) <= 0):
            b = c
        else:
            a = c
        c = 0.5 * (a + b)
    return c


def f(x):
    y = x**3 + 2 * x**2 + 10 * x - 20
    return y

eps = 10**(-16)
alpha2 = dicho(1, 2, eps, f)

print('alpha2 =', alpha2)

# Voir le document Centrale Supelec : Analyse Numérique pour fsolve

resol.fsolve(f, 1.)
alpha3 = resol.fsolve(f, 1.)[0]

print('alpha3 =', alpha3)

# On obtient une approximation à la précision machine de alpha.
# Attention la précision de fsolve dépend du choix de x0.

######## question 4 : ##########


N = 50
err = np.zeros(N + 1)
x0 = 1
x = x0
err[0] = abs(x - alpha2);

for i in range(N):
  x = Phi0(x)
  err[i + 1] = abs(x - alpha2)

absc = [k for k in range(N + 1)]
plt.plot(absc, np.log(err))

# On obtient bien une droite. Déterminons son coefficient directeur.

ordo = np.zeros(N + 1)

for i in range(N + 1):
    ordo[i] = -0.82 * absc[i]

plt.plot(absc, ordo)
plt.title('Exercice 1, question 4') 
plt.show()

# Le coefficient directeur est environ -0.82

# On en déduit que la convergence est géométrique avec k=0.44








############################################
##########     Exercice 2 :    #############
############################################



######## question 3 : ##########


def Lag(f, a, b, n):
    s = a
    for i in range(n):
        s = (s * f(b) - b * f(s)) / (f(b) - f(s));
    return s


def f(x):
    y = x**2 - 2
    return y


def df(x):
    y = 2 * x
    return y


def Newt2(f, a, b, n):
    xn = b
    for i in range(n):
        xn = xn - f(xn) / df(xn);



######## question 4 : ##########


# Cas test 1 : f(x)=x^2-2 et alpha=sqrt(2)

n = 50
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
absc = [k for k in range(n+1)]
plt.plot(absc, np.log(errL))

ordo = np.zeros(n+1)

for i in range(n+1):
    ordo[i] = -1.8 * absc[i]

plt.title('Exercice 2, question 4, cas test 1') 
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




