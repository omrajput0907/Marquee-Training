const { log } = require("console");

const fs = require("fs");
console.log("start \n");
fs.readFile("data.txt", "utf-8", (err, data) => {
    if (err) {
        console.log(err);
        return;
    }

    console.log(data +"\n");
});
console.log("End\n");

//---------------------------------

// console.log("start \n");

// try{
//     const data=fs.readFileSync("data.txt","utf-8");
//     console.log(data);
// }catch(e){
//     console.log("ERROR:",e.message);
    
// }
// console.log("End");

