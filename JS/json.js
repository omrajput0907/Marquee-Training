const obj={
    name:"OM",
    subject:"MERN",
    age:undefined
}

const obj_json=JSON.stringify(obj)

console.log(obj_json);

const json_obj=JSON.parse(obj_json);

console.log(json_obj);

