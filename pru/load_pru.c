#include <stdio.h>
#include <unistd.h>

// Driver header file
#include <prussdrv.h>
#include <pruss_intc_mapping.h>

int main (void)
{
    unsigned int ret;

    /* Initialize the PRU */
    prussdrv_init ();

    /* Open PRU Interrupt */
    ret = prussdrv_open(PRU_EVTOUT_0);
    if (ret)
    {
        printf("prussdrv_open open failed\n");
        return (ret);
    }

    /*  Execute example on PRU */
    ret = prussdrv_exec_program (0, "./pru_pulse_width.bin");
    if (ret)
    {
        printf("Failed to load ./pru_pulse_width.bin \n");
        return (ret);
    }
    return(0);
}
