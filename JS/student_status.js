const students = [
{ name: 'John James', status: true},
{ name: 'Micheal Obi', status: false },
{ name: 'Bola Ade', status: true },
{name: 'Emmanuel', status: false },
{ name: 'Faithfulness Alamu', status: true }
];

let res=students.filter((status_)=>{
    return status_.status == true;
})
p
console.log(res);


