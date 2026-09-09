import numpy as np
import math as math
angle_i = 50
angle_j = 50
rotation_x = np.array([[1, 0, 0],
                    [0, math.cos(math.radians(angle_i)), -math.sin(math.radians(angle_i))],
                    [0, math.sin(math.radians(angle_i)), math.cos(math.radians(angle_i))]])
rotation_y = np.array([[math.cos(math.radians(angle_j)), 0,  math.sin(math.radians(angle_i))],
                    [0, 1, 0],
                    [-math.sin(math.radians(angle_i)), 0, math.cos(math.radians(angle_j))]])
rotation_z = np.array([[math.cos(math.radians(angle_j)), -math.sin(math.radians(angle_i)), 0],
                    [math.sin(math.radians(angle_i)), math.cos(math.radians(angle_j)), 0],
                    [0, 0, 1]])
offset = np.array([[0],[0],[2]])
print(np.dot(rotation_x, offset))