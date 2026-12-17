; Test 5-Axis B-C G-Code File
; Includes G0/G1 moves, modal states, B/C tilts, and pass-through commands

G21 ; Set units to millimeters
G90 ; Absolute positioning
M104 S200 ; Set extruder temperature (should pass through unchanged)
G28 ; Home all axes (should pass through unchanged)

; Move to starting position with vertical nozzle
G0 X0.0 Y0.0 Z10.0 F3000

; Linear move with no tilt (offset should only shift Z by -pivotToNozzleLength)
G1 X50.0 Y0.0 Z5.0 E1.25000 F1500

; Should shift X negatively and Z negatively
G1 X50.0 Y50.0 Z5.0 E2.50000

; Modal move: X, Y, Z, and B are omitted and should retain their previous values
G1 C90.0 E3.75000 F1200

;  (tilting along -X) with new Z height
G01 X25.0 Y50.0 Z8.0 

G1 X0.0 Y0.0 Z10.0 B45.0 C45.0 E5.00000 F1800

; Return nozzle to vertical and finish
G0 Z25.0
M104 S0 ; Turn off extruder
M84 ; Disable motors