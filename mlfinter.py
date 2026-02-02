import numpy as np 
#2 - Matrix Multiplication using Python 
A= np.array([[5, 10, 19], [8, 11, 26], [7, 21, 43]]) 
print("Matrix A (3 by 3):\n", A)
B= np.array([[2,2], [5, 7], [4, 4]]) 
print("Matrix B (3 by 2):\n", B)
#Multiplication of two matrix using dot Product 
mul=np.dot (A, B)
print("A . B:\n",mul)