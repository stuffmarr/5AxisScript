; Test 5-Axis B-C G-Code File
; Includes G0/G1 moves, modal states, B/C tilts, and pass-through commands

G21 ; Set units to millimeters
G90 ; Absolute positioning
M104 S200 ; Set extruder temperature (should pass through unchanged)
G28 ; Home all axes (should pass through unchanged)

; Move to starting position with vertical nozzle
G0 X10.000000 Y10.000000 Z24.142136 B45.000000 C45.000000 F3000.000000 

; Linear move with no tilt (offset should only shift Z by -pivotToNozzleLength)
G1 X60.000000 Y10.000000 Z19.142136 B45.000000 C45.000000 E1.250000 F1500.000000 

; Should shift X negatively and Z negatively
G1 X60.000000 Y60.000000 Z19.142136 B45.000000 C45.000000 E2.500000 

; Modal move: X, Y, Z, and B are omitted and should retain their previous values
G1 B45.000000 C45.000000 E3.750000 F1200.000000 

;  (tilting along -X) with new Z height
G01 X35.000000 Y60.000000 Z22.142136 B45.000000 C45.000000 

G1 X10.000000 Y10.000000 Z24.142136 B45.000000 C45.000000 E5.000000 F1800.000000 

; Return nozzle to vertical and finish
G0 Z39.142136 B45.000000 C45.000000 
M104 S0 ; Turn off extruder
M84 ; Disable motors
