const express = require('express');

const app= express()// server ka instance create kr rahe hai

app.get("/",(req,res)=>{
    res.send("Hello world")
})

app.get("/about",(req,res)=>{
    res.send("from about")
})

app.listen(3000); //server ko start karne ke liye 


