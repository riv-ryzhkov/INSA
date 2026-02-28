# -*- coding: utf-8 -*-
"""
Created on Sat Feb 15 18:46:59 2025

@author: Igor Ryzhkov (INSA)
"""

##########################################################

# variable = '123'
# print(variable)
# print('type   : ', type(variable))
# print('id     : ', id(variable))
# print('len    : ', len(variable))
# print('int    : ', int(variable))
# print('float  : ', float(variable))
# print('bool   : ', bool(variable))
# print('list   : ', list(variable))
# print('sum    : ', sum([1, 2, 3, 4, 5]))
# print('='*80)
# # ................................

# .....................................

#############################################################
######## Utilisation des fonctions du module externe #############

# import math
# from math import sin, cos
# from math import *
# from math import sin as my_sinus
# from numpy import sin as sinus


# # print(*dir(math), sep='\n')
# print(my_sinus(3))
# print(sinus(3))

# result = math.sin(2.4)
# result = math.cos(3.14)

# result = cos(3.14)
# result = sin(3.14)

# result = sinh(3.14)

# result = my_sinus(3.14)
# #
# print(result)




#########################################################################
####### Fonctions créées par l'utilisateur (Avec un retour)##################

# def say_hello():   
#     # a = 1 + 2  
#     # return a                    # Procédure
#     print('Hello! and Bye!')
    # print('Hello! and Bye!')
    # print('Hello! and Bye!')
    # return 'Hello, world!'             # Fonction
# 



# # say_hello()
# result = say_hello()
# print(result)

# !!!!!!!!!!!!!!!!!!!!!!!!!!
# print('h = ', say_hello())


###########################################

# def get_name():                           # Fonction
#     name = input('What is your name : ')
#     return name


# def say_hello(name):       # Procédure avec un argument
#     print(f'Hello, {name}!')



# # my_name = get_name()
# # print('my_name =', my_name)

# # say_hello(my_name)

# # # ????????????????????????????????
# a = say_hello('Mike')
# # #

# print(a)


##########################################

# def my_sum(my_list):        # Fonction avec un argument
#     summa = 0
#     for element in my_list:
#         summa += element
#     return summa


# new_list = [1, 2, 3, 4, 5]
# print('Result   : ', my_sum(new_list))
# print('Result   : ', sum(new_list))



# !!!!!!!!!!!!!!!!!!! Зверніть увагу !!!!!!!!!!!!!!!!!!!!
# !!! ДОТРИМУЙТЕСЬ ВИМОГ РЕР-8 ПРИ РОБОТІ З ФУНКЦІЯМИ !!!


# def sum_(a, b):
#     return a + b


# a, b = 2, 3
# print('Result a + b =', sum_(a, b))

# my_list = [1, 2, 3, 4, 5]
# print('Result sum()  = ', sum(my_list))



###################################################################
######## Arguments de fonction (positionnel, clé, par défaut) ####

# def my_func(name, surname, age='age', city='city'):
# # def my_func(name, surname, age, city):
#     print('User       :')
#     print("Prenom     :", name)
#     print("Nom        :", surname)
#     print("age        :", age)
#     print("Ville      :", city)
#     return [name, surname, age, city]



# # personal_date = my_func('Max', 'Smith', 'Paris', '25')
# # personal_date = my_func('Max', '25', 'Smith')
# # 
# personal_date = my_func(city='Paris', name='Max', surname='Smith', age='25')
# # personal_date = my_func(city='Paris', age=25, name='Max', surname='Smith')

# print('\n', personal_date)

#####################################################################


####################  *args  #######################


# def my_sum(*args):
#     result = 0
#     print(type(args), args)
#     for i in args:
#         result += i
#     return result



# print('my_sum = ', my_sum(5, 6, 7, 5, 7, 8, 9.56, 9))


####################  *kwargs  #######################

# def my_function(*args, **kwargs):

#     print(type(args), args)
#     print(type(kwargs), kwargs)

#     summa = 0
#     for i in args:
#         summa += i

#     result = {'summa': summa}

#     for key, val in kwargs.items():
#         result[key] = summa * val

#     return result


# print('my_function = ', my_function(5, 6, 4, 6, 7, 9, duble=2, triple=3, quatro=4))

##################################################################


###################################################################
############## global ############################################


# def foo():
#    global i
#    for i in range(5):
#         i += 1
#         print('i =', i)


# i = 100
# print('i before -> ', i)
# foo()
# print('i after ->', i)

#######  mieux!!!  ####################

# def foo(i):
#     for i in range(5):
#         i += 1
#         print('i =', i)
#     return i


# i = 100
# print('i before -> ', i)
# i = foo(i)
# print('i after ->', i)



#########################################
############## LAMBDA ###################


# def sum_two(a, b):
#     return a + b


# print(sum_two(4, 5))


# my_func = lambda a, b: a + b
# print(my_func(4, 5))


#################################

#########################################

# say_hi = lambda name: f'Hi, {name}!'
# print(say_hi('Alex'))


#########################################################

# 5! = 1 * 2 * 3 * 4 * 5

# def factorial(n):
#     res = 1
#     for i in range(1, n + 1):
#         res *= i
#     # print(n, '! = ', res)
#     return res


# print(factorial(3))
# print(factorial(5))
# print(factorial(7))
# print(factorial(10))
# print(factorial(20))




# !!!!!!!!!!!!!!! RECURTION !!!!!!!!!!!!!!!!!!!!!

# def short_story(i=0):

#     print("un homme a raconté une histoire à propos de ce qu'")
#     i += 1
#     if i < 5:
#         short_story(i)


# short_story()

###########################################

# def factorial(n: int): # 1 * 2 * 3 * 4 * 5 = res
#     res = 1
#     for i in range(1, n + 1):
#         print(i-1, '! =', res)
#         res *= i
#     return res




# def factorial(n: int):                  # 5 * (4 * (3 * (2 * (1)))) = res
#     print('n = ', n)
#     if n == 1:
#         return 1
#     else:
#         return n * factorial(n - 1)     #(  5 * 4! # (4 * 3! # (3 * 2! #(2 * 1! #
#     #                                     120     24      6        2        1


# n = int(input('n = '))
# print('factorial', n, '! =', factorial(n))

#############################################

# map-zip-filter-sort-sorted ####################




# def my_func(x):
#     return int(x)


# print(my_func(-465.9008))



# l1 = [2, -3.123, -45.23435, '67', '-99']

# l2 = []
# for i in l1:
#     l2.append(my_func(i))

# print(l1, id(l1))
# print(l2, id(l2))


################################ map

# l1 = [2, -3.123, -45.23435, '67', '-99']
# print(l1, id(l1))


# l2 = list(map(str, l1))
# print(l2, id(l2))

###########

# l1 = [-2.34, 4, 0, 3, -4.23, 6.71]
# l2 = list(map(lambda x: abs(int(x)), l1))
# print(l2, id(l2))


###############

# def pwd(num):
#     return num ** 2


# l = list(range(-5, 5))
# print(l)

# l2 = list(map(pwd, l))
# print(l2)



# pwd = lambda x: x ** 2
# l2 = list(map(pwd, range(-5, 5)))
# print(l2, id(l2))




############################################## filter

# l1 = [2, '-3', -45, '67', '-99', 1, 0, True]

# print(list(filter(lambda x: int(x) < 0, l1)))

# l2 = list(filter(lambda x: int(x) < 0, l1))

# l3 = list(filter(lambda x: type(x) == str, l1))

# l4 = list(filter(lambda x: type(x) == int, l1))

# l5 = list(filter(lambda x: type(x) == str and int(x) < 0, l1))

# l6 = list(filter(lambda x: x, l1))

# l6a = list(filter(lambda x: x == True, l1))

# l7 = tuple(filter(lambda x: x % 2, range(10)))

# print('l1=', l1, id(l1))
# print('l2=', l2, id(l2))
# print('l3=', l3, id(l3))
# print('l4=', l4, id(l4))
# print('l5=', l5, id(l5))
# print('l6=', l6, id(l6))
# print('l6a=', l6a, id(l6a))
# print('l7=', l7, id(l7))


####################################### ZIP


# text = 'Hello'

# l1 = list(text)
# l2 = list(range(10))


# # l1 = ['name', 'surname', 'age', 'city']
# # l2 = ['Maxim', 'Smith', 25, 'Paris']

# l3 = list(zip(l2, l1))

# print('l1=', l1)
# print('l2=', l2)
# print('l3=', l3)

# ................................................ sort


# l3 = [422, 37.378, -145, 0, 867, 188.99]
# print('l3 ->', l3, id(l3))
# l3.sort()
# print('l3 ->', l3, id(l3))




# l3 = list("Hello, world!")
# print('original ->', l3)

# l3.sort(reverse=True)
# print('sort     ->', l3, id(l3))


# for i in range(255):
#     print(i, '->', chr(i))



############################ sorted()


# l1 = sorted(range(9), reverse=True)
# print(l1, type(l1))




# ................... END ......................





