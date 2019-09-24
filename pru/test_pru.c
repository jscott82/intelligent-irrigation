#include <stdio.h>
#include <unistd.h>

// Driver header file
#include <prussdrv.h>
#include <pruss_intc_mapping.h>

static void *pruDataMem_0;
static unsigned int *pruDataMem_int_0;

int main (void)
{
    unsigned int ret,pulse_len;

    /* Initialize the PRU */
    prussdrv_init ();

    /* Open PRU Interrupt */
    ret = prussdrv_open(PRU_EVTOUT_0);
    if (ret)
    {
        printf("prussdrv_open open failed\n");
        return (ret);
    }

    /* Initialize pointer to PRU data memory */
    prussdrv_map_prumem (PRUSS0_PRU0_DATARAM, &pruDataMem_0);
    pruDataMem_int_0 = (unsigned int*) pruDataMem_0;
    pruDataMem_int_0[0] = 0x00;

    /* Wait for the prussdrv.. not sure why I have to do this */
    usleep(10000);
    /* Retrieve the pulse width (in micro sec) from shared mem */
    pulse_len = pruDataMem_int_0[0];
    printf("count:%d \n",pulse_len);
    return(pulse_len);
}
