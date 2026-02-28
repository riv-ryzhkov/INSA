# -*- coding: utf-8 -*-
"""
Created on Sat Feb 15 17:42:03 2025

@author: Igor Ryzhkov (INSA)

"""

####################### print #################

# print('Hello, world!')

# print(1234)

# print('hello!', 345)

# print(2+2)

# a = 12345
# print(a)

############################### GRAPH
# from math import *
# from matplotlib.pyplot import *
# from numpy import *


# x=linspace(-3,4,100)
# y=x**2
# z=linspace(2, 2, 100)
# plot(x,y)
# plot(x,z)


# xx=linspace(0, 4, 100)
# yy=(xx<2)*2+(xx>=2)*4+(xx>=3)*(-1)
# plot(xx,yy)

############## int/float/str/bool #############################


# a = 7               # int
# b = 3.14159         # float
# c = '12345'         # str
# d = True            # bool
# print(a, type(a))
# print(b, type(b))
# print(c, type(c))
# print(d, type(d))


#########################  str (cordes) ####################

# c1 = "I'm a student"
# print(c1, type(c1))

# c2 = "Prenom"
# print(c2, type(c2))

# c3 = ''' Bonjour!
# Bonjour!
# Bonjour!
# Bonjour!
# Bonjour!
# Bonjour
# Bonjour
# Bonjour
# Bonjour
# '''
# print(c3, type(c3))

# c4 = """ Je m'appelle Igor !
# Quel est ton nom, mon ami ?
# """
# print(c4, type(c4))

######################  int  float  #######################


# a = 33
# b = 567.12

# print(a + b, a, 3*a, 'Hello!')
# print(a + b, a, 3*a, 'Hello!', sep='->')


# print(a + b, a, 3*a, 'Hello!', sep=' ', end='\n') # par defaut
# print(a + b, a, 3*a, 'Hello!', sep='**', end='====') 

################################################################

# a = 'Hello'
# b = 'world'
# c = '!'

# print(a, b, sep='>>>>>', end='******')
# print(c)

#########################  input  #######################################

# a = input()    # Hello   34   3.14159   True

# print(a)
# print(type(a))


###############################################

# a = input()
# b = input()
# print(a + b)  # enchaînement   concatenation


####################### convertation #################
# a = int(input())
# b = int(input())

# print(a + b)

# a = float(input())
# b = float(input())
# print(a, type(a))
# print(b, type(b))

# print(a + b, type(a+b))

# !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
# a = bool(input())
# b = bool(input())
# print(a, b)

# print(a + b)


# print((22>3)*7)

##########################################

# d = int(input('Entrez un numéro d = '))
# print(d, type(d))
# d1 = int(input('Entrez un numéro d1 = '))
# print(d1, type(d1))

# print(d, '+', d1, '=', d+d1)


# print('La somme du nombre ' + str(d) + ' et ' + str(d1) + ' est égal à ' + str(d+d1))
# print('La somme du nombre', d, 'et', d1, 'est égal à', d+d1)

# print(2+3)
# print('2' + '3')
# print(int('2') + 3)

#####################################################################

# name = input("Entrez votre nom : ")
# print('Ravi de vous rencontrer,', name, '!')
# print('Ravi de vous rencontrer, ' + name + ' !')


##################### int/float +-/**//% ###################################

# a = 9
# b = 2.546
# c = a * b     #  + - * / ** // %
# print(a, type(a))
# print(b, type(b))
# print(c, type(c))
# print()
# print(32 / 3)
# print(32 // 3)
# print(32 % 3)

# a = 4**(1/2)
# print(a, type(a))



# print(int(-3.9999999999999))

# tet = '11111jhk1111jh11111'
# print(tet.strip('1'))

##############################################################
# print('=' + '=' + '=')

# t = 'Hello'
# print('<>' * 40)
# print(t * 5)
# print('*' * 40)

################################################################

# !!!!!!!!!!!!!!!!! Print

# a = 5
# b = 12.
# c = 'Hello'
# t = 'world'

# print(a, type(a))
# print(b, type(b))
# print(c, type(c))
# print(t, type(t))
# print('=' * 40)

# print(a, b, c, t)

# #########
# print(a, b, c, t, end='\n'+'*'*40+'\n')
# print(a, b, c, t, sep=' -> ', end='\n'+'*'*40+'\n')
# print(a*100, b, c, t, sep='\t', end='\n'+'*'*40+'\n')
# print(a*100, b, c, t, sep='\t')
# print(a*1, b, c, t, sep='\t')
# print(a*10, b, c, t, sep='\t')
# print(a, b, c, t, sep='\n', end='\n'+'*'*40+'\n')

# print(a+b)
# print(c+t)

# format  ####################################
#  pg 1 !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

# a = 57
# b = 3.1415934345355
# v = 'Vasya'
# c = 'Alex'
# t = 'See you next'


# print('Hello, {}! And {}! {} time.)'.format(v, c, b, t))

# print('Hello, {0}, {3}! And {0}'.format(v, c, a, b, t))


# print('{:10}+{:26}={:26}'.format(a, b, a+b))
# print('{:5} * {:9} = {:5}'.format(a, a*a, a*a*a))
# print('{:10.2f}'.format(b*10))
# print('{:10.2f}'.format(b*10000))
# print('{:10.2f}'.format(b*100))
# print('{:10.2f}'.format(b*1000))
# print('{:10.2f}'.format(b*10))
# print('{:10.2f}'.format(b*10000))
# print('{:20.3e}'.format(b*1000))
# print(b*1000)
# print('{:15.4e}'.format(0.0000034))

###########################  r  #####################

# print('C:\test\name.txt') # barre réversible
# print(r'C:\test\name.txt')

#########################  f  #################
# t = 'Hello'
# name = input('name = ')
# print(f'{t}, {name}! {name} is my friend!') # les accolades


#########################################
# name = 'Vasya'
# b = input(f'Would You be so kind \nto input b for {name} :')
# print('b =', b, type(b))

###############################################


# !!!!!!!!!!!!!!!!!!!!!!!! others

# a = 2 + 3 + (1 + 5666666 + 777777777777 + 668979) + 8908 + 87987
# print(a)


# Question! Quel sera le type de données ?

# c = 16**(1/2)
# print(c, type(c))


# print(abs(-4.78))
# print(min(3, 5, 7.099879, -7))
# print(max(3, 5, 7, -7))
# print(sum([3, 5, 7, -7]))

# pg 2!!!!!!!!!!!!!!!!!!!!!!!!!!


# a = 8.5
# # d = int(input('d='))
# # print('round =', round(a+d))
# print('round =', round(a))
# print('int =', int(a))


# a = min(3, 5, 7.099879, -7)
# a = max(3, 5, 7.099879, -7)
# a = abs(-4.782342)
# a = abs(-4)
# a = round(-4.78435)
# a = round(-4.78234, 2)
# print(a, type(a))


# -----------------------------


#################### str !!!!!   ###########################

# a = 'What's your name?'
# a = "What's your name?"
#
# print(a)

##################################################


# text = '''
# Before we can fix any bugs or add any features,
# we need to get the source code onto your computer.
# These instructions are for Ubuntu Linux,
# which is the easiest environment to configure
# for OpenShot development. If you are using another OS,
# I suggest running a virtual machine with
# Ubuntu LTS before continuing any further.
# '''
#
# print(text)


######################################################

# text = 'How are you!'
# print(text[-12])
# print(text[0])
# print(text[4:7])
# print(text[4:])
# print(text[:7])
# print(text[:])
# print(text[::2])
# print(text[::-1])
# print(text[-1:-10:-3])

############################################
# print('Hello, ' + 'world!')
# print('Hello' + 'Hello' + 'Hello')
# print('Hello' * 3)
# print('=' * 80)

##########################
# text = 'How are you!'
# # text[0] = 'W'

# text1 = text
# print('text :', text, id(text))
# print('text1 :', text1, id(text1))
# text = 'W' + text[1:]
# print('text :', text, id(text))
# print('text1 :', text1, id(text1))

###################################

# text = 'How are you!'
# print(len(text))
# for i in range(len(text)):
#     print(i, text[i], sep='->', end='    ')
# print()
# print()
# for key, vol in enumerate(text):
#     print(key, vol,  sep='->', end='    ')


############################################


# a = 'C:\temp\new.txt'
# print(a)

# print('hjg\t\t567')
# print('h\t\t457')
# print('hjt\t\t547')
# print('hj\t\t45')



# print(r'C:\temp\new.txt')

##############################################

# a = 'How Are You!'
# a = 'insa-strasbourg.fr'


# print(a.startswith('How A'))
# print(a.endswith('.fr') or a.endswith('.com'))
# print(a)

######################################

# a = 'How are You!'

# b = a.split('o')
# print(a, type(a))
# print(b, type(b))

# a = 'O'.join(b)
# print(a, type(a))

##########################################
# a = '------Hello!-----'
# print(a.strip('-'))
# print(a.rstrip('-'))
# print(a.lstrip('-'))

# a = 'Hello!                     '.strip()
# print(a, len(a))

# a = 'Hello'.strip()
# b = 'Hello '.strip()
# print(a, b, a == b)

# print('=========================')
# b = a.lstrip('-')
# print(a)
# print(b)

############################################
# a = 'How are You!'

# n = 80
# print('=' * n)
# print(a.center(n))
# print(a.center(n, '-'))
# print((a*2).center(n, '.'))
# print((a*5).center(n, '$'))
# print('=' * n)

####################################################



# a = 'How are Yooooooooooooou!'
# print(a, id(a))
# b = a.replace('o', 'O', 5)

# print(a, id(a))
# print(b, id(b))
# ................................

# a = 'How are You!'
# print(a, id(a))

# a.replace('H', 'W')

# print(a, id(a))

#######################################

# a = 'How are You!'
# print(a.find('o0'))
# print(a.rfind('o0'))

# print(a.index('o'))
# print(a.rindex('o'))


#################################



########################################

# a = 'how Are you!'
# print('a=', a, id(a))
# a = a.upper()
# b = a.lower()
# c = a.title()
# d = a.capitalize()
# e = a.swapcase()
# print('a=', a, id(a))
# print('b=', b, id(b))
# print('c=', c, id(c))
# print('d=', d, id(d))
# print('e=', e, id(e))


###############################################

# a = '1234aQ567333'

# print(a, 'a.isalpha() ', a.isalpha())
# print(a, 'a.isdigit()', a.isdigit())
# print(a, 'a.isalnum()', a.isalnum())
# print(a, 'a.islower()', a.islower())
# print(a, 'a.isupper()', a.isupper())
# print(a, 'a.istitle()', a.istitle())
# print(a, 'a.isspace()', a.isspace())
# print(a, 'a.isprintable()', a.isprintable())


# print('a.count("3")', a.count("3"))


##################################### END #############################








