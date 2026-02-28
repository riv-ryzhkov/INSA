

import numpy as np
import matplotlib.pyplot as plt
import math


#################################################
##############    Exercice 1    #################
#################################################



#### Méthode des points milieux ####

def pt_mil(a,b,N,f):
    dx=(b-a)/N
    I=0
    for i in range(N):
        I=I+f(a+0.5*dx+i*dx)
    I=I*dx
    return I
    



#### Méthode des trapèzes ####

def trapz(a,b,N,f):
    dx=(b-a)/N
    I=0.5*(f(a)+f(b))
    for i in range(1,N):
        I=I+f(a+i*dx)
    I=dx*I
    return I



#### Méthode de Simpson ####


def Simps(a,b,N,f):
    dx=(b-a)/N
    I=f(a)+f(b)+4*f(a+dx/2)
    for i in range(1,N):
        I=I+2*f(a+i*dx)+4*f(a+dx/2+i*dx)
    I=I+f(a)+f(b)+4*f(a+dx/2)
    I=(dx/6)*I
    return I


def f(x):
    y=np.exp(x)
    return y



#### Vitesse de convergence :

a=0
b=1

N=500
I=np.exp(1)-1

err_PtMil=np.zeros(N)
err_Trapz=np.zeros(N)
err_Simps=np.zeros(N)

for i in range(N):
    err_PtMil[i]=np.abs(pt_mil(a,b,i+1,f)-I)
    err_Trapz[i]=np.abs(trapz(a,b,i+1,f)-I)
    err_Simps[i]=np.abs(Simps(a,b,i+1,f)-I)
 

x=[k+1 for k in range(N)]
# plt.plot(np.log(x),np.log(err_PtMil),color='r')
# plt.plot(np.log(x),-2*np.log(x),color='b')
# plt.plot(np.log(x),np.log(err_Trapz),color='g')
# plt.plot(np.log(x),np.log(err_Simps),color='black')
# plt.plot(np.log(x),-4*np.log(x))
# plt.title("Vitesse de convergence")
# plt.show()




#################################################
##############    Exercice 2    #################
#################################################


#### Question 3 :



def rectg(a,b,N,f):
    dx=(b-a)/N
    I=0
    for i in range(N):
        I=I+f(a+i*dx);
    I=dx*I
    return I


#### Vitesse de convergence :


err_rectg=np.zeros(N)

for i in range(N):
    err_rectg[i]=abs(rectg(a,b,i+1,f)-I)

x=[k+1 for k in range(1,N+1)]
# plt.plot(np.log(x),np.log(err_rectg),"m")
# plt.plot(np.log(x),-np.log(x),"b")
# plt.show()




#################################################
##############    Exercice 3    #################
#################################################

def somme(L):
    n=len(L)
    s=0
    for i in range(n):
        s=s+L[i]
    return s

# On sait que l’accélération γ est la dérivée de la vitesse V, donc,
# V(t)=V(0)+int(γ(s),s=0..t) Donc V(80)=0+int(γ(s),s=0..80)

# Calculons I par la méthode des trapèzes. Ici, d’après le tableau 
# des valeurs, h=10. On en déduit que 

dx=10
gam=[30, 31.63, 33.44, 35.47, 37.75, 40.33, 43.29, 46.70, 50.67]
n=len(gam)
Itrap=(dx/2)*(gam[0]+gam[n-1]+2*somme(gam[1:n-2]))


####  Calculons I par la méthode de Simpson :
 

dx=20
IS=(dx/6)*(gam[0]+gam[n-1]+4*somme(gam[1:n-2:2])+2*somme(gam[2:n-2:2]))




#################################################
##############    Exercice 4    #################
#################################################



epsi=10**(-9)
N=math.floor(((2*np.pi)**5/(2880*epsi))**(1/4))+1

def f(x):
    y=np.cos(x)
    return y

Simps(-np.pi,np.pi,N,f)
