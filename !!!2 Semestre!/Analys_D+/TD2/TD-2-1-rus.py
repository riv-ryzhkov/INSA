# -*- coding: utf-8 -*-
"""
Created on Sun Feb  1 15:45:36 2026

@author: 1
"""

import numpy as np
import matplotlib.pyplot as plt

# 1. Определение функции сжатия из упражнения 
def phi(x):
    return 20 / (x**2 + 2*x + 10)

# 2. Параметры метода неподвижной точки
x_0 = 1.0  # Начальное приближение 
iterations = 10  # Количество шагов для визуализации
alpha = 1.368808107  # Известное приближение Леонардо Пизанского 

# Подготовка данных для графика
x_vals = np.linspace(0, 2.5, 400)
y_phi = phi(x_vals)

plt.figure(figsize=(10, 8))
plt.plot(x_vals, y_phi, 'b', label=r'$\Phi_0(x) = \frac{20}{x^2 + 2x + 10}$', linewidth=2)
plt.plot(x_vals, x_vals, 'g--', label='$y = x$', linewidth=1.5)

# 3. Визуализация итерационного процесса (диаграмма "паутина")
x_n = x_0
for i in range(iterations):
    y_n = phi(x_n)
    
    # Вертикальная линия до кривой phi(x)
    plt.plot([x_n, x_n], [x_n, y_n], 'r', linewidth=1)
    # Горизонтальная линия до прямой y=x
    plt.plot([x_n, y_n], [y_n, y_n], 'r', linewidth=1)
    
    # Вывод координат в консоль для проверки [cite: 13]
    print(f"Итерация {i+1}: x = {y_n:.10f}")
    
    x_n = y_n

# Оформление графика
plt.scatter([alpha], [alpha], color='black', zorder=5, label=f'Корень α ≈ {alpha:.4f}')
plt.annotate(f'  α ({alpha:.4f})', (alpha, alpha), fontsize=12, fontweight='bold')
plt.title('Метод неподвижной точки: итерационный процесс', fontsize=14)
plt.xlabel('$x$')
plt.ylabel('$y$')
plt.legend(loc='upper right')
plt.grid(True, linestyle=':', alpha=0.6)
plt.xlim(0.5, 2.0)
plt.ylim(0.5, 2.0)

plt.show()