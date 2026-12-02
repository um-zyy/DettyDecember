const prompt = require("prompt-sync")();

let currentBalance = 1000;

while (true) {
let userChoice = Number(prompt(`********** Welcome to First Bank Of Nigeria **********
                  The following are the list of functions available for you to perform
                  1. Check Balance.
                  2. Withdraw Balance.
                  3. Deposit
                  4. Exit.
              Enter the corresponding number option to access it:  `));
            
switch (userChoice ) {

              case 1 :
   console.log(`
                  ********** Welcome to Check Balance **********
                  Your avaliable balance is:  ` + currentBalance );
                  break;
                  
                  
              case 2  :
let userWithdrawal = Number(prompt(`
                  ********** Welcome to Withdraw Balance **********
                  How much do you wish to withdraw:   `));
                  currentBalance -= userWithdrawal;
                  if (currentBalance >= 0) {
                      console.log(`Congratulations on a successful withdrawal`);
                      break;
                  }
                  else {
                     console.log(`Unable to complete withdrawal action(Insufficient balance)`);
                     currentBalance += userWithdrawal;
                     }     
                  break;
                  
              case 3 :
let userDeposit = Number(prompt(`
                  ********** Welcome to Deposit **********
                  How much do you wish to Deposit:   `));
                  currentBalance += userDeposit;
console.log(`Congratulations on a successful withdrawal`);
                      break;
                      
       case 4:
        break;
        
        
    default:
        console.log("Invalid input");
        continue;
               } 
if (userChoice == 4) {
    break;
}
}
console.log("Thank you for using us"); 

