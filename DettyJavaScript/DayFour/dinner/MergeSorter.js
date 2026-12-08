function arrangeArray(values){
    for(let passNumber = 0; passNumber < values.length - 1; passNumber++){
        for(let index = 0; index < values.length - 1 - passNumber; index++){
            if(values[index] > values[index + 1]){

                values[index] = values[index] + values[index + 1];
                values[index + 1] = values[index] - values[index + 1];
                values[index] = values[index] - values[index + 1];

            }
        }
    }
    return values;
}

function joinArrays(listOne, listTwo){
    let joinedList = new Array(listOne.length + listTwo.length); 
    for(let index = 0; index < listOne.length; index++){
        joinedList[index] = listOne[index];
    }

    let listTwoindex = 0;
    for(let joinedindex = listOne.length; joinedindex < joinedList.length; joinedindex++){
        joinedList[joinedindex] = listTwo[listTwoindex];
        listTwoindex++;
    }
    return joinedList;
}

function sortAndMerge(firstArray, secondArray){
    let first = arrangeArray(firstArray);
    let second = arrangeArray(secondArray);

    let bothLists = joinArrays(first, second);
    bothLists = arrangeArray(bothLists);
    return bothLists;
}

let firstArray = [9, 2, 7, 4, 1];
let secondArray = [10, 3, 8, 5, 6];

let finalList = sortAndMerge(firstArray, secondArray);

console.log("Merged and sorted list:", finalList);
