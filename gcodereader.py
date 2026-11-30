from enum import Enum
import numpy as np
import math
import io
import re
class position:
    # Initiate position Variables
    x = 0
    y = 0
    z = 0
    c = 0
    b = 0
    isAbsolute = True
    xMatch = re.compile(r"x", re.IGNORECASE)
    yMatch = re.compile(r"y", re.IGNORECASE)
    zMatch = re.compile(r"z", re.IGNORECASE)
    cMatch = re.compile(r"c", re.IGNORECASE)
    bMatch = re.compile(r"b", re.IGNORECASE)

    def __init__(type):
        pass
    def reset():
        this.x = 0
        this.y = 0
        this.z = 0
        this.c = 0
        this.b = 0
        isAbsolute = True
    def move(value : float , axis : str):
        axis = axis.toLowerCase()
        match axis:
            case "x":   
                this.x = value if isAbsolute else x + value
            case "y":   
                this.y = value if isAbsolute else y + value
            case "z":   
                this.z = value if isAbsolute else z + value
            case "b":   
                this.b = value if isAbsolute else b + value
            case "c":   
                this.x = value if isAbsolute else x + value