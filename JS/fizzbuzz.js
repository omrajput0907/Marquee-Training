// Write a program that prints numbers from 1 to 30. 
// For multiples of 3, print "Fizz" instead of the number.
// For multiples of 5, print "Buzz". 
// For multiples of both, print "FizzBuzz". 
// However, skip number 13 entirely using continue, 
// and stop the loop completely if you reach 25 using break.


function FizzBuzz(){
    for(let i=1;i<30;i++){
        if(i%3==0 && i%5==0){
            console.log("FizzBuzz");
        }    
        if(i%3==0){
            console.log("Fizz");            
        }else if(i%5==0){
            console.log("Buzz");
        }else if(i==13){
            continue;
        }else if(i==25){
            break;
        }
    }
}
FizzBuzz();