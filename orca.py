# /// script
# requires-python = ">=3.12"
# dependencies = []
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
        angle_i = 50
        angle_j = 50
        X = [[1, 0, 0],[0, math.cos(math.radians(angle_i)), -math.sin(math.radians(angle_i))],[0, math.sin(math.radians(angle_i)), math.cos(math.radians(angle_i))]]
        Y = [[math.cos(math.radians(angle_j)), 0,  math.sin(math.radians(angle_i))], [0, 1, 0], [-math.sin(math.radians(angle_i)), 0, math.cos(math.radians(angle_j))]]
        Z = [[math.cos(math.radians(angle_j)), -math.sin(math.radians(angle_i)), 0],[math.sin(math.radians(angle_i)), math.cos(math.radians(angle_j)), 0],[0, 0, 1]]
        @staticmethod
        def rotation(axis : str):
            offset = np.array([[0],[0],[5]])
            return(np.dot(matrix[axis].value, offset))
        def rotation(axis : list[float]):
                offset = np.array([[0],[0],[5]])
                return(np.dot(matrix[axis].value, offset))
class command:
    def __init__(self, command): 
        self.command = command
    @staticmethod
    def parse(command : str):
        reader = command.split()
        match reader[0]:
            case "G1" | "G2":
                print("hi")
            case _:
                  return "".join(reader)
                        
            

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
    print(read)
    # print(matrix.rotation("X"))
    output.write(command.parse(read))


    
