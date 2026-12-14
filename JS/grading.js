// Given a grade letter `"A"`, `"B"`, `"C"`, `"D"`, `"F"`:

// - Use `switch` on the grade.
// - Print a message:
//     - `"A"` → `"Excellent"`
//     - `"B"` → `"Good"`
//     - `"C"` → `"Average"`
//     - `"D"` → `"Below Average"`
//     - `"F"` → `"Fail"`
// - Use `default` to handle unknown grades. 



function grade(char){
    switch(char){
        case "A":
            console.log("Excellent");
            break;
        case "B":
            console.log("Good");
            break;
        case "C":
            console.log("Average");
            break;
        case "D":
            console.log("Below Average");
            break;
        case "F":
            console.log("Fail");
            break;
        default:
            console.log("Invalid");

    }
}
grade("werf")