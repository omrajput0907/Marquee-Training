function jsonData() {
    return new Promise((resolve, reject) => {
        fetch("https://jsonplaceholder.typicode.com/todos/1")
            .then(response => response.json())
            .then(data => resolve(data))
            .catch(error => reject(error));
    });
}
async function getData(){
    let data=await jsonData();
    console.log(data);
}
// async function getData() {
//     const response = await fetch("https://jsonplaceholder.typicode.com/todos/1");
//     const data = await response.json();
//     console.log(data);
// }

getData();

