#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Created on Sat Apr 16 10:19:03 2022

@author: jrh
"""

#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Created on Thu Apr 14 10:41:53 2022

@author: jrh
"""




from numpy import *
from numpy.linalg import *
from matplotlib.pyplot import *



# Exercices de calcul matriciel

n=5
A=zeros((n,n))
for i in range(n):
    A[i]=(i+1)*ones((1,n))
#print(A)

d=[-2 for i in range(n)]
up=[1 for i in range(n-1)]
B=diag(d)+diag(up,1)+diag(up,-1)
#print(B)

def Matrice(n):
    C=zeros((n,n))
    for i in range(n):
        C[i][n-1-i]=1
    return C

#Resolution du systeme. Fixer n=5 avant.
v=array([[1],[2],[3],[2],[1]])
B=array(B)
sol=dot(inv(B),v)
#print(sol)






#####################################################
#####################################################




# Problème



# Commandes permettant d'avoir la même échelle en abscisse et en ordonnée
# et de contraindre le cadre de la figue.
axis("equal")
xlim(-6, 6)
ylim(-4, 4)


#Les trois rectangles formés de 4 sommets + le premier qui est répété à la fin. 
D1=[[1.2,3,-1],[-1.2,3,-1],[-1.2,3,1],[1.2,3,1],[1.2,3,-1]]
D2=[[-1.,1.,-1.],[-1,2,-1],[-1,2,1],[-1,1,1],[-1,1,-1]]
D3=[[1,1,-1],[1,2,-1],[1,2,1],[1,1,1],[1,1,-1]]


# Les paramètres de translation et de rotation, à faire varier.
a=0.
b=0.
t=0.


# La matrice de rotation d'angle t
R=array([[cos(t), -sin(t), 0],[sin(t),cos(t),0],[0,0,1]])




# Fonction permettant de projeter un vecteur X sur le plan y=4.
# Ne fonctionne que pour des vecteurs tels que y>0.
def projection(X):
    P=[0,0,0]
    P[0]=X[0]*4./X[1]
    P[1]=4.
    P[2]=X[2]*4./X[1]
    return P



# Fonction permettant de translater le décor. 
# Pour décaler l'observateur de (a,b), on décale le décor de (-a,-b)
def translation(X,a,b):
    T=[0,0,0]
    T[0]=X[0]-a
    T[1]=X[1]-b
    T[2]=X[2]
    return T



# Construction des images du rectangle D1 par les differentes transformations.
# En commentaire : la simple projection, translation+projection, rotation+projection.    
P1=[0,0,0,0,0]
T1=[0,0,0,0,0]
X1=[0,0,0,0,0]
for i in range(5):
#    P1[i]=projection(D1[i])
    T1[i]=translation(D1[i],a,b)
#    P1[i]=projection(translation(D1[i],a,b))
    X1[i]=transpose(array([T1[i]]))
    P1[i]=projection(dot(R,X1[i]))

x1=[P1[i][0] for i in range(5)]
y1=[P1[i][2] for i in range(5)]

#plot(x1,y1)
fill(x1,y1)



P2=[0,0,0,0,0]
T2=[0,0,0,0,0]
X2=[0,0,0,0,0]
for i in range(5):
#    P2[i]=projection(D2[i])
    T2[i]=translation(D2[i],a,b)
#    P2[i]=projection(translation(D2[i],a,b))
    X2[i]=transpose(array([T2[i]]))
    P2[i]=projection(dot(R,X2[i]))

x2=[P2[i][0] for i in range(5)]
y2=[P2[i][2] for i in range(5)]

#plot(x2,y2)
fill(x2,y2)



P3=[0,0,0,0,0]
T3=[0,0,0,0,0]
X3=[0,0,0,0,0]
for i in range(5):
#    P3[i]=projection(D3[i])
    T3[i]=translation(D3[i],a,b)
#    P3[i]=projection(translation(D3[i],a,b))
    X3[i]=transpose(array([T3[i]]))
    P3[i]=projection(dot(R,X3[i]))

x3=[P3[i][0] for i in range(5)]
y3=[P3[i][2] for i in range(5)]

#plot(x3,y3)
fill(x3,y3)






