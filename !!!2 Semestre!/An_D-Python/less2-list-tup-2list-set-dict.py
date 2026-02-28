# Séquence ordonnée variable d'objets
print()
print()

l1 = [23, 'sdf', True, [1, 2, [3, 4, 6]], 3.14159]

########################################3


# print('l1=', l1)
# print('len(l1)=', len(l1))

# print('id(l1)=', id(l1))
# print('type(l1)=', type(l1))



# print(l1)
# print(*l1)
# print(*l1, sep='\n')

# print(dir(l1))
# print(*dir(l1), sep='\n')
# 
################################

# text = 'Hello'
# print(text, type(text))

# my_list = list(text)
# print(my_list)





######################################

# text = list('Hello')
# print(text, id(text))
# text[0] = 'W'
# print(text, id(text))

###################################

# l1 = [23, 678, 789.0]

# print(max(l1))
# print(min(l1))
# print(sum(l1))

###################################################

# l = ['a', 'b', 'c', 'd']

# l3 = l4 = l1 = l
# print('l =', l, id(l))
# print('l1=', l1, id(l1))
# print('l3=', l3, id(l3))
# print('l4=', l4, id(l4))

# #.....................

# l3[2] = 'ffff'

# print('l =', l, id(l))
# print('l1=', l1, id(l1))
# print('l3=', l3, id(l3))
# print('l4=', l4, id(l4))



###################################


# l1 = [1, 2, 3]

# print(l1, id(l1))
# l1 += l1
# # l1 = l1 + l1
# # l1 *= 4
# # l1 = l1 * 5
# # l1 += 222
# # l1 += '222'
# # l1 = l1 + [222, 333]
# # l1 += [222, 333]
# # l1 += [222]
# print(l1, id(l1))


##################################
########### append ##################

# l1 = [1, 2, 3]
# l2 = [11, 21, 31]

# l1.append(666)
# # l1.append([444, 666])
# # l1.append([444, 666]+[99999])
# # l1.append(l2)

# # l1 += l2
# print('l1=', l1, id(l1))
# print('len(l1)=', len(l1))

#####################################
####### extend #####################

# l1 = [1, 2, 3]

# # l1.extend([444, 666])
# # l1 += [444, 666]
# l2 = [11, 21, 31]
# l1.extend(l2)

# l1 += l2
# print('l1=', l1, id(l1))




######################################################
########### split/join #############################3
#
# text1 = 'Hello wolrd!'
# print(text1, type(text1), id(text1))
#
# l1 = text1.split()
# print(l1, type(l1))
#
# text2 = ' '.join(l1)
# print(text1, type(text1), id(text1))
# print(text2, type(text2), id(text2))


#################################################
######## insert #################################

# l1 = [1, 2, 3, 444, 5, 1, 444, 3, 1, 444, 444]

# print(l1, id(l1))

# # l1.insert(5, 'XXX')

# print(l1.insert(5, 'XXX'))
# print(l1, id(l1))


###########################################
########### remove/pop #######################

# l1 = [1, 2, 3, 444, 5, 1, 444, 3, 1, 444, 555]
#
# print('l1 :', l1, id(l1))

# l1.remove(444)
# # print(l1.remove(444))
#
# print('remove :', l1, id(l1))

# # ..................................
#
# l1.pop(3)
# l2 = l1.pop(3)
# # print(l1.pop(3))
# print('pop :', l1, id(l1))
# print('l2=', l2)

# # .....................................
########################################
# index /  #########################

# res = l1.pop(3)
# l1.pop()

# index_pop = l1.index(444)
# print(index_pop)
# l1[index_pop] = 77777
# res = l1.pop(index_pop)
# print('index_pop :',index_pop, l1, id(l1))
# # print(res)
# l1.insert(index_pop, res)
# print('l1 :', l1, id(l1))
#
# #....................
#
# l1.insert(index_pop, res)
# print('insert :', l1, id(l1))


####################################################
############ count #########################
#
# l1 = [1, 2, 444, 444, 3, 444, 5, 1, 444, 'Hello', 3, 1, 444, 555]
#
# print('l1 :', l1, id(l1))
#
# s = 444
# print(l1.count(s))
#
# # for i in l1:
# #     print(i)
#
#
# # if l1.count(s):
# c = 0
# while l1.count(s):
#     l1.remove(s)
#     c += 1
#     print(c, ':', l1)
# # else:
# #     print('No number!')
# print(l1, id(l1))


################################################
# !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
# insert / index / pop / max
# !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!


# a = [1, 7, 3, 9, 1, 9, 0, 6, 4, 2, 8, 3]
# print(a, id(a))
# # a.insert(2, 7777777)
# # print(a, id(a))
# for i in range(len(a)):
#     # a.insert(i, a.pop(a.index(max(a[i:]), i)))
#     a.insert(i, a.pop(a.index(min(a[i:]), i)))
#     print(a)
# print(a, id(a))


####################################
###### reverse #####################

# l1 = [1, 2, 3, 4, 5]
# print(l1, id(l1))
# l1.reverse()
# print(l1, id(l1))

# l1 = l1[::-1]
# print(l1, id(l1))

############################################
########## sort ########################


# l = [-2, 1.23, 1, 1.99, 0, -5, 8]
# print(l)
# l.sort()
# print('sort :', l, id(l))

# l.sort(reverse=True)
# print('sort/reverse :', l, id(l))

# l.sort(key=int)
# print('sort/int :', l, id(l))

# l.sort(key=abs)
# print('sort/abs :', l, id(l))

# l.sort(key=abs, reverse=True)
# print('sort/abs/reverse :', l, id(l))


# lll = l.sort(reverse=True)
# print('res =', lll)


#########################################


#########################################
# !!!!!!!!! Генератори Списків !!!!!!!!!!!


# l1 = list(range(5, 20))
# l1 = [i for i in range(5, 20) if i % 3 == 0]
# print(l1)




####################################
######### FULL #####################

# l1 = [str(i)*(k) for i in range(1, 10) if i % 2 == 0 for k in range(1, 6) if k % 2]
# print(l1, id(l1))

####################################################



#....................................

# l1 = [1, 2, 3, 4, 5]
# l2 = l1
# # l2 = l1.copy()
# # l2 = l1[:]
# # l2 = list(l1)
# print('L1 =>', l1, id(l1))
# print('L2 =>', l2, id(l2))

# l1[0] = 7777777

# print('L1 =>', l1, id(l1))
# print('L2 =>', l2, id(l2))

##################################################
######### del / clear ##########################

# l = [i for i in 'Hello, world!']
# l1 = l
# print(l, id(l))
# # del l[2:8]
# # del l
# # del l[:]
# # l.clear()
# # l = []
# # l = list()
# print('l =', l, id(l))
# print('l1=', l1, id(l1))


################## END LIST


###################################### 2 list

# a = [[1, 2, 3, 4, 5], [6, 7, 8, 9, 0], [9, 0, 1, 2, 8], [3, 4, 8, 9, 0]]

###########################################
# print('len =', len(a))
# print('a =', a)
# print()


# print(*a, sep='\n')
# print()


# print('a[0] =', a[0], type(a[0]))
# print('a[2][1:3] =', a[2][1:3])
# print('a[0][1] =', a[0][1])
# print('a[1][1:3] =', a[1][1:3])





#######################################

# n, m = 4, 5

# a = [[0] * m] * n
# # a = [[0] * m for i in range(n)]
# print(*a, sep='\n')
# a[0][0] = 9
# a[2][1] = 8
# print()
# print(*a, sep='\n')
# print()
# a[3][1] = 5
# a[2][2] = 98
# a[1][1] = 555
# print(*a, sep='\n')


###################################### END 2 list ###############


####################### TUPLE 


# l1 = (33, 555)
# # l1 = ()
# # l1 = tuple()
# # l1 = tuple(range(5))
# print(l1, type(l1), id(l1))


# t = (1, 2, 3, 4.23, 99, 'Hello!', [2, 3, 4], (5, 6, 4), True)
# print(t, type(t), id(t))
# print(t[2:7])
# print(len(t))

# print(*dir(t), sep='\n')




#############################################

# text = 'Hello, world!'
# t = tuple(text)
# print(text, type(text), id(text))
# print(t, type(t), id(t))

###################################


###################################################
########  +   *   ################################

# t1 = (1, 2, 3, 4)
# print('t1 =', t1, type(t1), id(t1))

# t1 += (99, 88, 77)
# print('t1 =', t1, type(t1), id(t1))

# t1 *= 3
# print('t1 =', t1, type(t1), id(t1))

# t2 = t1[:3] + ('world',)
# print('t2 =', t2, type(t2), id(t2))

#################################################
######## !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

# t1 = (3)
# t2 = (3,)
# print(t1, type(t1), id(t1))
# print(t2, type(t2), id(t2))

################################## 


###################################################
######## generator tuple ##########################


# t = tuple(i for i in range(5))
# print(t, type(t))



#####################################

# t0 = (2, 9, -34, 67)
# print(t0)
# print('max =', max(t0))
# print('min =', min(t0))
# print('sum', sum(t0))
# print('len =', len(t0))
# print('.' * 80)



#####################################################
############ join ###################################


# t1 = ('Hello,', 'world!')
# text1 = ' '.join(t1)
# print(text1, type(text1))

#################################################
######### count / index #########################


# t2 = (15, 0, 0, 0, 'abc', 44, 56, 77, 0, 0, 0, 44, 8, 44, 0, 34)
# print(t2, id(t2))
# symbol = 44

# print('count :', t2.count(symbol))
# print('index :', t2.index(symbol))


#########################################


# a, b = (777, 888)
# print(a, b)


# a, b = range(3, 5)
# print(a, b)



#############################  END TUPLE ######################

############################## SET


# a = (8, 11, 3, 3, 5, 'abc', True, False, 'ABC', 4, 2, 11, 11, 11, 11, 3)
# b = [8, 11, 3, 3, 5, 'abc', True, False, 'ABC', 4, 2, 11, 11, 11, 11, 3]
# c = {8, 11, 3, 3, 5, 'abc', True, False, 'ABC', 4, 2, 11, 11, 11, 11, 3}
# print("len(a) =", len(a))
# print("len(b) =", len(b))
# print("len(c) =", len(c))
# print('a =', a)
# print('b =', b)
# print('c =', c)

##################################
# !!!!!!!!!!!!!!!!!!!!!!!


# a = set()
# print(a, type(a))
# a = {}
# print(a, type(a))


##############################################

# text = input('text: ')
# print(len(text), text)
# print(len(set(text)), set(text))
# print('répétitions: ', len(text) - len(set(text)))


##############################################


# a = set(range(5))
# print('a=', a, id(a))
# b = a
# a.add(3333)
# # b = a + b
# print('a=', a, id(a))
# print('b=', b, id(b))

##########################################




# s1 = {1, 2, 3, 4, 5, 6}
# s2 = {4, 5, 6, 7, 8, 9}
# s3 = set()
# print('s1 =', s1, type(s1), id(s1))
# print('s2 =', s2, type(s2), id(s2))

# .................................
# s3 = s1.union(s2)
# s3 = s1 | s2


# .................................
# s1.update(s2)
# s1 |= s2
# s1 = s1.union(s2)


# .................................
# s3 = s1.intersection(s2)
# s3 = s1 & s2


# .................................
# s1.intersection_update(s2)
# s1 &= s2


# .................................
# s3 = s1.difference(s2)
# s3 = s1 - s2


# .................................
# s1.difference_update(s2)
# s1 -= s2


# .................................
# s3 = s1.symmetric_difference(s2)
# s3 = s1 ^ s2
# s3 = (s1 | s2) - (s1 & s2)


# .................................
# s1.symmetric_difference_update(s2)
# s1 ^= s2


# .................................
# print('.' * 80)
# print('s1=', s1, id(s1))
# print('s2=', s2, id(s2))
# print('s3=', s3, id(s3))

##############################################

# s1 = set(range(5))
# print('s1=', s1, id(s1))

# s1.add(888)
# # s2 = s1.add(888)
# print('s1=', s1, id(s1))
# # print('s2=', s2, id(s2), type(s2))

############################################

# s1 = set(range(5))
# s1.add(999)
# s2 = set(range(5))
# print('s1 =', s1)
# print('s2 =', s2)
# print('.' * 80)


# print(s2.issubset(s1))
# print(s2 <= s1)
# #................................
#
# print(s1.issuperset(s2))
# print(s1 >= s2)
#
#.................................


# print(s1 < s2)
# print(s1 > s2)
# print(len(s1))
#.................................

# print(1 in s2)
# print(44 in s1)
# print(55 in range(22, 56))
#.................................


################## frozenset () #########################

# s1 = set(range(5))
# s1 = frozenset(s1)
# print(s1)

# s1.add(5555)
# print(s1)


# s1 = frozenset(range(5))
# s2 = s1 | set(range(10, 15))
# print(s2)


################ END SET ###############

################ DICT



# l = ['b', 'd', 'b1', 'c']
# d = {True: 'a', 'key2': ['b', 1, 2], 3.14: 'c', (1, 2): {'d': 34}}

# print(l[2])
# print(d['key2'])
# print(d[(1, 2)])




d1 = {
      'name': 'Ivan', 
      33: 3244, 
      'surname': 'Pupkin', 
      5: {1: 'jhlkkk'}}


d2 = dict([('a', 'A'), ['UK', 'London'], [1, 'C'], 'UA'])

# print(d1)
# print(d2)


# t = list(enumerate('Hello'))
# print('t=', t)

# d2 = dict(t)
# print(d2)

d3 = dict(name='Ivan', surname='Petrov', nation='Ukrainian', age=18)

# print('d1=', d1, id(d1))
# print('d2=', d2, id(d2))
# print('d3=', d3, id(d3))

############################

d4 = {
    'key1': 23452,
    'key2': 456.7668,
    'key21': 456.7668,
    'key22': 456.7668,
    'key23': 456.7668,
    'key24': 456.7668,
    'key3': 456.7668
}

# print(d4)
# print(d1)

# print(d1['name1'])
# print(d1.get('name1', 'Oooops!'))
#


# d2['foo'] = 'Function'
# print('d2=', d2, id(d2))

# d2['foo'] = [1, 2, 3]
# print('d2=', d2, id(d2))

# d2['foo'] = dict(enumerate('Hello'))
# print('d2=', d2, id(d2))



#############################################

d1 = {'name': 'Ivan', 33: 3244, 'surname': 'Pupkin', 5: {1: 'jhlkkk'}}
# ..........................................

#................................
# print(d1.keys())
# l = list(d1.keys())
# print(l, type(l))
# #
# # # #................................
# print(d1.values())
# print(list(d1.values()))
# print(d1)
# # # #................................
# print(d1.items())


########################################


# lst = ['a', 'b', 'c', 'd']
# d3 = dict.fromkeys(lst, 'NoValue!')

# d3 = dict.fromkeys(range(1, 6), input(' value : '))

# d3[3] = '50x50'
# print('d3', d3, id(d3))

###########################





#######################################

# dd = {x: chr(x) for x in range(97, 115)}

# dd = {x: chr(x) for x in range(97, 115) if x % 2 == 0}

# dd1 = {x: chr(x) for x in range(97, 115) if x % 2}
# dd.update(dd1)

# print(dd)
# print(dd1)



# for k, v in dd.items():
#     print(k, v, sep=' -> ')


# !!!!!!!!!!!!!!!!!!!!!!!!! END






















# import random


# n = 20
# a = [random.randint(1, 10) for i in range(n)]
# print(a)

# #......................................

# l = [1, 2, 'XXX', 4, True, 6]

# for i in range(10):
#     # print(random.choice(l), end='   ')
#     print(l[random.randint(0, len(l)-1)], end='   ')

# print(random.choices(l, k=10))
# print(*random.choices(l, k=10))

########################################################













