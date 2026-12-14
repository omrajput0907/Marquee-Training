// server ko create karna is the work of this file


const express = require("express");

const app=express();

app.use(express.json());

const notes=[];

/*title, description
 POST / notes

*/



app.post('/notes',(req,res)=>{
    notes.push(req.body)
    console.log(req.body);
    
    res.status(201).json({
        message:"Note created successfully."
    })
})

app.get('/notes',(req,res)=>{
    res.status(200).json({
        message:"notes fetched successfully",
        notes:notes
    })
})


app.delete('/notes/:index',(req,res)=>{

    const index=req.params.index - 1;

    delete notes[index]

    res.status(200).json({
        message:"note deleted successfully"
    })
})


app.patch("/notes/:index",(req,res)=>{
    const index=req.params.index
    const description=req.body.description

    notes[index].description=description

    res.status(200).json({
        message:"Note updated successfully"
    })
})

module.exports=app




