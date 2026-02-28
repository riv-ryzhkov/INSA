# -*- coding: utf-8 -*-
"""
Created on Sat Feb 15 17:42:03 2025

@author: Igor Ryzhkov (INSA)

"""


############# print('1 or 1 and 0 = ', 1 or 1 and 0)

#  >    <     ==    <=    >=   !=  ')

# print(2 < 0)
# print(2 > 4)
# print(2 == 4)
# print(2 != 4)
# print(2 <= 4)
# print(2 >= 4)

# print('A' == 'a')
# print('Hello' == 'hello')

# print(bool(''))

########################################################


# if 2 * 2 == 4:
#     print('True')
#     print('True')
#     print('True')
#     print('True')
#     print('True')
#     print('True')
# else:
#     print('False')
#     print('False')
#     print('False')
#     print('False')
#     print('False')


########################################

# x = int(input('2 * 2 = '))

# if 2 * 2 == x:
#     print('2 * 2 =', x, True)
# else:
#     print('2 * 2 !=', x, False)


#####################################################


# Déterminer si x est dans l'intervalle [0;4]
#  ---------------0-----------4---------->

# x = int(input('x = '))

# if x > 4:
#     print(x, '->   x > 4')
# else:
#     if x == 4:
#         print(x, '->   x = 4')
#     else:
#         if x > 0:
#             print(x, '->   0 < x < 4')
#         else:
#             if x == 0:
#                 print(x, '->   x = 0')
#             else:
#                 print(x, '->   x < 0')



#  ---------------0-----------4---------->

# x = int(input('x = '))

# if x > 4:
#     print(x, '->   x > 4')
# elif x == 4:
#     print(x, '->   x = 4')
# elif x == 0:
#     print(x, '->   x = 0')
# elif x > 0:
#     print(x, '->   0 < x < 4')
# else:
#     print(x, '->   x < 0')




###############################
# text = 'w'
# i = 10
# f = 0.01
# b = True
# l = [1, 2]
# t = (4, 7)
# d = {3, 7}
# print(text, 'text ->', bool(text))
# print(f, 'f ->', bool(f))
# print(b, 'b ->', bool(b))
# print(l, 'l ->', bool(l))
# print(t, 't ->', bool(t))
# print(d, 'd ->', bool(d))

#########################################

# a = 123
# b = 55
# print(a, b)
# a, b = b, a
# print(a, b)

################################################



# print('=' * 5, '  AND (et) ', '=' * 5)
# print('0 and 0 and 0 = ', 0 and 0 and 0)
# print('1 and 0 and 0 = ', 1 and 0 and 0)
# print('1 and 1 and 0 = ', 1 and 1 and 0)
# print('1 and 1 and 1 = ', 1 and 1 and 1)

# print('=' * 5, '  OR (ou) ', '=' * 5)
# print('0 or 0 or 0 = ', 0 or 0 or 0)
# print('1 or 0 or 0 = ', 1 or 0 or 0)
# print('1 or 1 or 0 = ', 1 or 1 or 0)
# print('1 or 1 or 1 = ', 1 or 1 or 1)
# print('=' * 20)


# print(True)
# print(not True)


# print(1 and 1 and not 0 and not 0 and 1)
# print(not 0 or not 0 or 0 or 0 or not 0)


# 1 * 1 * 1 = 1
# 1 * 1 * 0 = 0



# print('1 and 1 or 0 --->', bool(1 and 1 or 0))
# print('0 and 1 or 0 --->', bool(0 and 1 or 0))
# print('0 and 0 or 1 --->', bool(0 and 0 or 1))
# print('1 and 0 or 1 --->', bool(1 and 0 or 1))
# print('1 and 0 or 0 --->', bool(1 and 0 or 0))
# print('1 and 1 or 1 --->', bool(1 and 1 or 1))





################### !!!!?????????????????????
# print(True or True and False)



# if True or True and False:
#     print(True)
# else:
#     print(False)

##########################################



##########################################

# --------- sensors ------------
# a = 1
# b = 1
# c = 1
# d = 1
# e = 1

# # print(a and b and c and d and e)
# print(not(not a or not b or not c or not d or not e))



# if a and b and c and d and e:
#     print('Works')
# elif a and not b and d and e:
#     print('Alarm!')
# else:
#     print('STOP!!!!!!!')

####################################################
# ????????????????????????????
# a = 1
# b = True


# print(a)
# print(bool(a))
# print(a == b)


# x = 1

# print((x>2)*5+(x<=2)*10)



# a = 1
# b = 1.0

# print(id(a))
# print(id(b))
# print(a == b)
# print(id(a) == id(b))
# print(a is b)

###########################


########## match case

# a = input('Entrez la valeur :')

# match int(a):
#     case 1:
#         print('111111111111')
#     case 2:
#         print('222222222222')
#     case 3:
#         print('333333333333')
#     case _:
#         print('????????????')


########################## END IF ############

########################### FOR


# for i in range(5):  # 0, 1, 2, 3, 4   [0;5)
#     print(i)
#     print(i)
#     print(i)
#     print('*'*10)
# print('END of cycle')



#.................................

# for i in 'Hello', 1.567, 2**2, True, 8/2*4+16:
#     print(i*2, type(i))
#     print('*************')
# print('================')


# ..................................

# for i in range(33, 15, -2):  # [33; 15)
#     print(i)


# ..................................


# i = 100
# for i in range(3):
#     for j in range(7):
#         print(i+1, j+1, sep='', end='\t')
#     print()
# print(i)

# ..................................
# !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

# i = 1000
# for i in range(5):
#     print('!!!!!')
# print(i)



# ..................................


# a, b, c, d = 2, 7.68, 'Hello', 4

# print(a, b, c, d)



# ..................................


# a, b, c, d = range(4)   # [0;4)

# # a, b, c, d = range(-4, -8, -1)
# print(a, b, c, d)

# ..................................


# 5! = 1 * 2 * 3 * 4 * 5
# a = int(input('a = '))

# result = 1
# for i in range(1, a+1):
#     # result = result * i
#     result *= i
# print(a, '! =', result)


# ..................................




# for i in range(10):
#     if i % 2 == 0:
#         print(i, 'Super!')
#         continue
#     elif i % 15 == 0:
#         print(i, 'Stop!')
#         break
#     print(i)
# else:
#     print('No 15 )))))))))')

# print('END')


# ================ ELSE in for !!!! ===============

# a = 'How are you!'
# for i in a:
#     # print(i)
#     if i == 'o':
#         print(i * 3, end='')
#         continue
#     elif i == 'y':
#         print(i * 5)
#         break
#     print(i, end='')
# else:
#     print('\nNo symbol y!!!')


#################################


# a = [i for i in range(20) if i % 2 != 0]
# a = [i for i in 'Hello']
# a = [i for i in 'Hello' if i != 'l']
# print(a)

######################## END FOR ##############

################# WHILE



# n = int(input('Input number of steps in cycle : '))
# sum_ = 0

# for i in range(n):
#     num = int(input('input number : '))
#     if num == 0:
#         break
#     sum_ += num
#     print('step No.', i, sum_)
# else:
#     print('number of the cycle over')

# print('===== Sum =', sum_, 'Finish!!!!')




#################################################
##### Une séquence infinie #################

# sum_ = 0
# step = 0
# num = ' '
# # while True:                          # 0  0.0    False  ''  []  ()
# while num:                          # 0  0.0    False  ''  []  ()
#     num = int(input('input number : '))
#     # if not num:
#     #     print('Finish!!!!!!!!!!!!!!!')
#     #     break
#     sum_ += num
#     step += 1
#     print('step =', step, 'number =', num, 'summa =', sum_)

# print('sum =', sum_)


# i = 1
# while i <= 5: # Tant que i est inférieur ou égal à 5
#     print(i)
#     i += 1 # Incrémentation de i
# print('end')


#################################################
########### while as for ########################

# n = int(input('Input number of steps in cycle : '))
# a = n

# while a > 0:
#     print('step No.', n - a + 1)
#     a -= 1

# print('Finish!!!!')

#################################################


# sum_ = 0
# n = int(input('Input number of steps in cycle : '))
# step = 0
# while n:  # 0  0.0    False  ''  []  ()
#     num = int(input('input number : '))
#     if not num:
#         print('FINISH====================')
#         break
#     sum_ += num
#     n -= 1
#     step += 1
#     print('step =', step, 'number =', num, 'summa =', sum_)
#
# print('sum =', sum_, 'steps =', step, '===FINISH====')



##########################################################
# text = 'Hello, world!'
# # for i in range(len(text)):
# #     print(i, '->', text[i])


# step = 0
# while step < len(text):
#     print(step, '->', text[step])
#     step += 1

# print('\nFINISH!!!!!!!!!!!!!!')




##########################################################
############ password ####################################

# import time


# password = "123"
# user_input = ""
# n = 3
# attempts = n
# while user_input != password:
#     user_input = input("Entrez le mot de passe : ")
#     attempts -= 1
#     if attempts <= 0:
#         attempts = n
#         print('Attendez...')
#         time.sleep(7)


# print("L'accès est ouvert.")




#######################################################
########### Conversion en code binaire ##############

# n = int(input("Entrez n'importe quel entier :"))
# binary = ''

# while n > 0:
#     binary = str(n % 2) + binary
#     n //= 2

# print(binary)


################### END ###############################

# a = 576576768897095

# n = int(input('n = '))

# print(a // 10**(n-1) % 10)


# print(576576768897095 // 10**(int(input('n = '))-1) % 10)
##########################

# a = 0

# # if bool(a) == False:
# if not a:
#     print('Hello')
    










