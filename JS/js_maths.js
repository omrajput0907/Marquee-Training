let num=Math.floor(Math.random()*100);
let user_num= prompt("enter your number");

while(user_num != num){
    if(user_num>num){
        console.log("think less");
    }else{
        console.log("think greater");
    }
    user_num=prompt("Enter again");
}
console.log("correct");
