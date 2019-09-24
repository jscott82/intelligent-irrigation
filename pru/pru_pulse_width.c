#include <jni.h>
#include "com_intelligentControlSystems_pruMemoryJNI.h"
#include <stdio.h>
#include <unistd.h>

// Driver header file
#include <prussdrv.h>
#include <pruss_intc_mapping.h>

static void *pruDataMem_0;
static unsigned int *pruDataMem_int_0;

JNIEXPORT jint JNICALL Java_com_intelligentControlSystems_pruMemoryJNI_read(JNIEnv * env, jobject obj)
{
   unsigned int ret,pulse_len,loop_count;

   /* Initialize the PRU */
   prussdrv_init();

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

   /* Retrieve the pulse width (in micro sec) from shared mem */
   pulse_len = pruDataMem_int_0[0];

   /* If we already know the PRU timed out, just exit */
   if ( pulse_len == -1 )
   {
        prussdrv_exit();
        return (-1);
   }

   /* If we get an erroneous error, try again
      Valid values are from 7.65 hz (65,280 micro sec)
      to 1000hz (1000 micro sec)
   */
   loop_count = 0;
   while ( pulse_len > 65280 || pulse_len < 1000 )
   {
        loop_count = loop_count + 1;
        pulse_len = pruDataMem_int_0[0];
        if ( loop_count > 66 )
        {
                pulse_len = -1;
                break;
        }
        usleep(1000);
   }
   /* printf("count:%d \n",pulse_len); */
   prussdrv_exit();
   return (jint)(pulse_len);
}
