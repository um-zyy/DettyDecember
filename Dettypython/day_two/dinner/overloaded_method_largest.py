def secondLargestCheckers(array):
	largest = 0
	secondLargest =0
	index = 0
	for number in array:
	    if( array[index] > largest):
      		secondLargest = largest
      		largest = array[index]
      	elif (array[index] > secondLargest):
        	secondLargest = array[index]
        index += 1
    return secondLargest




array = [1,2,34,54,6,33,94,20,23,24,18]
result =secondLargestCheckers(array)
print("The secondLargest number is ", result)




