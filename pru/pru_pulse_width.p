// Origin 0 defines the start of the program in the
// PRU's instruction RAM, entrypoint is for debugging
.origin 0
.entrypoint START

#define CONST_PRUCFG         C4
// Clear syscfg[standby_init] to enable ocp master port
LBCO r0, CONST_PRUCFG, 4, 4
CLR r0, r0, 4
SBCO r0, CONST_PRUCFG, 4, 4

// Macro for sleeping
// Because one instruction in the PRU takes 5ns
.macro DELAY_MICROSEC
.mparam wait_number
    MOV r10, ((wait_number * 100)-1)
    DELAY:
        SUB r10, r10, 1
        QBNE DELAY, r10, 0
.endm

START:
    LBCO r0, C4, 4, 4
    CLR r0, r0, 4
    SBCO r0, C4, 4, 4
    mov r0, 0

WAIT_FOR_LOW:
    ADD r0, r0, 1              // Increment Counter
    QBEQ TIMEOUT, r0.b1, 255   // Break after 65,280 microsec or 1/2 period of 7.7hz
    DELAY_MICROSEC 1
    QBBS WAIT_FOR_LOW, r31.t14 // P8-16 First lets wait for a low (just in case we land in the middle)
    mov r0, 0                  // Reset R1 in preperation for the next op

WAIT_FOR_LEADING_EDGE:
    ADD r0, r0, 1
    QBEQ TIMEOUT, r0.b1, 255
    DELAY_MICROSEC 1
    QBBC WAIT_FOR_LEADING_EDGE, r31.t14
    mov r0, 0

WAIT_FOR_TRAILING_EDGE:
    ADD r0, r0, 1
    QBEQ TIMEOUT, r0.b1, 255
    DELAY_MICROSEC 1
    QBBS WAIT_FOR_TRAILING_EDGE, r31.t14
    QBA END

TIMEOUT:
    mov r0, 4294967295

END:

SBCO r0, C24, 0 , 8 // This should store our counter in shared memory
mov r0, 0

QBA WAIT_FOR_LOW

HALT
