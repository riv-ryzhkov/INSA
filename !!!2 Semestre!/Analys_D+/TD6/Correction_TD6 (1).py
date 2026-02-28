#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Created on Wed Apr  6 13:07:24 2022

@author: Mathieu
"""

import numpy as np
import numpy.linalg as alg
import matplotlib.pyplot as plt

#########################################################
###########          Exercice 1               ###########
#########################################################

# Question 1 :

# M = 8
# absc = np.zeros(M)
# ordo = np.zeros(M)



# for j in range(M):
#     N = 10 * 2**j
#     AN = 2*np.diag(np.ones(N)) - np.diag(np.ones(N-1),1) - np.diag(np.ones(N-1),-1)
#     absc[j] = N
#     ordo[j] = alg.cond(AN,np.inf)

# plt.title("Exercice 1, question 1")
# plt.plot(absc,ordo,color='b',marker='o',label='Conditionnement en fonction de N')
# plt.legend()
# plt.grid()
# plt.show()



# # Question 2 :

# M=8
# absc=np.zeros(M)
# ordo=np.zeros(M)

# for j in range(M):
#     N=10*2**j
#     AN=2*np.diag(np.ones(N))-np.diag(np.ones(N-1),1)-np.diag(np.ones(N-1),-1)
#     absc[j]=N
#     ordo[j]=np.pi**2*alg.cond(AN)/(4*N**2)

# plt.title("Exercice 1, question 2")
# plt.plot(absc,ordo,color='b',marker='o',label='Equivalent de cond(AN)')
# plt.legend()
# plt.grid()
# plt.show()






# #########################################################
# ###########          Exercice 1               ###########
# #########################################################

def norm_infiny(tableau):
    n=len(tableau)
    z=np.abs(tableau[0])
    for i in range(1,n):
        if np.abs(tableau[i])>z:
            z=np.abs(tableau[i])
    return z

# # Question 1.b. :
    
# def jacobi(eps,x0,A,b):
#     D=np.diag(np.diag(A))
#     N=D-A
#     DInv=alg.inv(D)
#     xnm1=x0
#     xn=np.dot(np.dot(DInv,N),xnm1)+np.dot(DInv,b)
#     n=1
#     s=norm_infiny(xn-xnm1)/norm_infiny(xn)
#     while (s>eps):
#         xnm1=xn
#         xn=np.dot(np.dot(DInv,N),xnm1)+np.dot(DInv,b)
#         n=n+1
#         s=norm_infiny(xn-xnm1)/norm_infiny(xn)
#     return n, xn


A=2*np.diag(np.ones(20))-np.diag(np.ones(19),1)-np.diag(np.ones(19),-1)
b=np.zeros(20)
b[0]=1
b[19]=1
x0=np.zeros(20)
# n,xn=jacobi(10**(-12),x0,A,b)


# # Question 2. :
    
# def GaussSeidel(eps,x0,A,b):
#     D=np.diag(np.diag(A))
#     E=-np.tril(A,-1)  # tril permet d'extraire la partie triangulaire inférieure de A.
#     F=-np.triu(A,1) # triu permet d'extraire la partie triangulaire supérieure de A.
#     M=D-E
#     MInv=alg.inv(M)
#     xnm1=x0
#     xn=np.dot(np.dot(MInv,F),xnm1)+np.dot(MInv,b)
#     n=1
#     s=norm_infiny(xn-xnm1)/norm_infiny(xn)
#     while (s>eps):
#         xnm1=xn
#         xn=np.dot(np.dot(MInv,F),xnm1)+np.dot(MInv,b)
#         n=n+1
#         s=norm_infiny(xn-xnm1)/norm_infiny(xn)
#     return n,xn

# n,xn = GaussSeidel(10**(-12),x0,A,b)



# # Question 3. :


def jacobi2(n,x0,A,b):
    D=np.diag(np.diag(A))
    N=D-A
    DInv=alg.inv(D)
    xn=x0
    for i in range(n):
        xn=np.dot(np.dot(DInv,N),xn)+np.dot(DInv,b)
    return xn



def GaussSeidel2(n,x0,A,b):
    D=np.diag(np.diag(A))
    E=-np.tril(A,-1)  # tril permet d'extraire la partie triangulaire inférieure de A.
    F=-np.triu(A,1) # triu permet d'extraire la partie triangulaire supérieure de A.
    M=D-E
    MInv=alg.inv(M)
    xn=x0
    for i in range(n):
        xn=np.dot(np.dot(MInv,F),xn)+np.dot(MInv,b)
    return xn


# xn=GaussSeidel2(10,x0,A,b)
# print(xn)



xe=np.ones(20)
M=50
errjac=np.zeros(M)
errGS=np.zeros(M)

for i in range(M):
    xn=jacobi2(i+1,x0,A,b)
    errjac[i]=norm_infiny(xn-xe)
    xn=GaussSeidel2(i+1,x0,A,b)
    errGS[i]=norm_infiny(xn-xe)
    
absc=np.arange(1,M+1,1)
    
plt.title("Exercice 2, question 3 (err)")
plt.plot(absc,errjac,color='b',marker='o',label='Erreur Jacobi')
plt.plot(absc,errGS,color='r',marker='o',label='Erreur GS')
plt.legend()
plt.grid()
plt.show()


plt.title("Exercice 2, question 3 (log)")
plt.plot(absc,np.log(errjac),color='b',marker='o',label='Log erreur Jacobi')
plt.plot(absc,np.log(errGS),color='r',marker='o',label='Log erreur GS')
plt.legend()
plt.grid()
plt.show()

# # La convergence des 2 méthodes est géométrique. Ce n'est pas étonnant
# # puisque la construction des deux algorithmes est basée sur le 
# # théorème du point fixe.



# # Question 4.a. :
    
# def Relax(eps,w,x0,A,b):
#     D=np.diag(np.diag(A))
#     E=-np.tril(A,-1)  # tril permet d'extraire la partie triangulaire inférieure de A.
#     F=-np.triu(A,1) # triu permet d'extraire la partie triangulaire supérieure de A.
#     M=(1/w)*D-E
#     N=((1-w)/w)*D+F
#     MInv=alg.inv(M)
#     xnm1=x0
#     xn=np.dot(np.dot(MInv,N),xnm1)+np.dot(MInv,b)
#     n=1
#     s=norm_infiny(xn-xnm1)/norm_infiny(xn)
#     while (s>eps):
#         xnm1=xn
#         xn=np.dot(np.dot(MInv,N),xnm1)+np.dot(MInv,b)
#         n=n+1
#         s=norm_infiny(xn-xnm1)/norm_infiny(xn)
#     return n, xn


# w=1.5;
# n,xn = Relax(10**(-5),w,x0,A,b)


# # Question 4.b. :

# # On fixe :

# n=50

# # On fait varier w entre 1.5 et 1.9 :

# ww=np.linspace(1.5,1.9,100)    
# nn=len(ww)


# def Relax2(n,w,x0,A,b):
#     D=np.diag(np.diag(A))
#     E=-np.tril(A,-1)  # tril permet d'extraire la partie triangulaire inférieure de A.
#     F=-np.triu(A,1) # triu permet d'extraire la partie triangulaire supérieure de A.
#     M=(1/w)*D-E
#     N=((1-w)/w)*D+F
#     MInv=alg.inv(M)
#     xn=x0
#     for i in range(n):
#         xn=np.dot(np.dot(MInv,N),xn)+np.dot(MInv,b)
#     return xn

# err=np.zeros(nn);

# for i in range(nn):
#   w=ww[i]
#   xn=Relax2(n,w,x0,A,b)
#   err[i]=norm_infiny(xn-xe)
  
  
# plt.title("Exercice 2, question 4.b.")
# plt.plot(ww,err,color='b',marker='o')
# plt.grid()
# plt.show()



# En zoomant on observe l'existence d'un w optimal.

