def negative_counter(array):
	negative_count = 0
	index = 0
	for number in array:
		if ( array[index] < 0 ):
			negative_count += 1
		index +=1
	return negative_count;



array = [2,3,-4,0,-2,9,5,-6,-4,5,-4,-7]
result = negative_counter(array)
print("The number of negative numbers are " , result)









