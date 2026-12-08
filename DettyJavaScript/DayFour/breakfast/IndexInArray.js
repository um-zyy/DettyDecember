let friends = ["Emeka","Victor","Daniel","Chisom","Favour","Atuns"];
console.log("Available names:", friends);

let searchName = prompt("Type one of the names above: ");
let position;
for(position = 0; position < friends.length; position++){
    if(friends[position] === searchName){
        console.log("Found it at position " + position);
        break;
    }
}
if(position === friends.length){
    console.log("Name not in the list, result: -1");
}
