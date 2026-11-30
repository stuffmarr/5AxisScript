# /// script
# requires-python = ">=3.12"
# dependencies = [numpy]
#
# [tool.orcaslicer.plugin]
# name = "Plugin for 5-Axis Slicing"
# description = "Post - Processes G-Code for use on 5-axis printers in the 3-axis + AB Configuration"
# author = "Jared Cho"
# version = "1.0.0"
# ///
from enum import Enum
import numpy as np
import math
import io
class matrix(Enum):
        offset = [[0], [0], [5]]
        angle_i = 50
        angle_j = 50
        X = [[1, 0, 0],[0, math.cos(math.radians(angle_i)), -math.sin(math.radians(angle_i))],[0, math.sin(math.radians(angle_i)), math.cos(math.radians(angle_i))]]
        Y = [[math.cos(math.radians(angle_j)), 0,  math.sin(math.radians(angle_i))], [0, 1, 0], [-math.sin(math.radians(angle_i)), 0, math.cos(math.radians(angle_j))]]
        Z = [[math.cos(math.radians(angle_j)), -math.sin(math.radians(angle_i)), 0],[math.sin(math.radians(angle_i)), math.cos(math.radians(angle_j)), 0],[0, 0, 1]]
        @staticmethod
        def rotation(axis : str , angle1 : float, angle2: float):
            angle_i = angle1
            angle_j = angle2
            return(np.dot(matrix[axis].value, offset))
class command:
    def __init__(self, command): 
        pass
    @staticmethod
    # Go through Command String and find if the command is a G1/G2 Command - if true go to adjust
    def parse(com : str):
        reader = com.split(" ")
        match reader[0]:
            case "G1" | "G2":
                return command.adjust(reader)
            case _:
                  return ("".join(reader)) + "\n"
    @staticmethod
    def adjust(reader : list[str]):
        out = reader[0]
        for i in range(0 , len(reader)):
            match reader[i]:
                case "X" | "Y" |"Z":
                    out = out + (matrix.rotation(reader[i])[0 , 1] * int(reader[i+1]))
                    print(matrix.rotation(reader[i])[0 , 1])
                case _:
                    out = out + str(i)
            return out
            

angle_i = 50
angle_j = 50
new = True
old = False

input = open("input.gcode", "r")
output = open("output.gcode", "w")
hasNext = True
while(True):
    read = input.readline()
    if read == "":
            print("done parsing")
            break;
    # print(matrix.rotation("X"))
    output.write(command.parse(read))



