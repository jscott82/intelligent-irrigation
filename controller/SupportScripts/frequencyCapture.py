import Adafruit_BBIO.GPIO as GPIO
from collections import deque
import numpy
import time

GPIO.setup("P8_15", GPIO.IN)

#Shorter queue makes it more responsive but more susceptible to noise.
queue = deque([0,0,0])

while True:
        # Find 2 rising edges
        GPIO.wait_for_edge("P8_15", GPIO.RISING)
        t = time.time()
        GPIO.wait_for_edge("P8_15", GPIO.RISING)
        et = time.time() - t

        # move the results into an array so we can filter the outliers
        queue.appendleft(et)
        queue.pop()

        # Cleanup
        medianET = numpy.median(queue)
        if medianET > 0:
                frequency = (int)(1/medianET)
        else:
                frequency = 0

        #Output the results
        #print (frequency)

        fo = open("/apps/ii/flowRate.txt", "w")
        fo.write(str(frequency))
        fo.close()

        time.sleep(1)
