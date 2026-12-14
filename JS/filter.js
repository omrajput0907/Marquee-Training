(function (){
    console.log("Hello");
})()

const arr=[20,123,1323,432,23,23,56,54,51,23]

let res= arr.filter(function(num){
    if(num > 50){
        return num
    }
})

let res2=arr.filter((num)=>{
    if(num >100){
        return num
    }
})
console.log(res);
console.log(res2);

const basket=["mango","cherry","plum","orange","kiwi"]

let res3=basket.filter((num)=>{
    return num.length<5
})

console.log(res3);


