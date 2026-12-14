function checkAge(age){
    return new Promise((resolve,reject)=>{
        if(age>=18){
            resolve("Access granted");            
        }else{
            reject("Access denied: must be 18+");
        }
    });
}
checkAge(12)
.then(result => console.log(result))
.catch(result =>console.log(result))