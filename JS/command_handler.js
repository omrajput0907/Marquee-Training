// ## Practice Question 3 – Simple command handler

// This one is closer to real-world JS (e.g., CLI commands, API actions).

// **Task:**

// Write a function `handleCommand(command)` that:

// - For `"start"` → logs `"Starting..."`.
// - For `"stop"` → logs `"Stopping..."`.
// - For `"pause"` → logs `"Pausing..."`.
// - For `"resume"` → logs `"Resuming..."`.
// - For anything else → logs `"Unknown command"`.

// Use a `switch` on `command`.


function handleCommand(command) {
    switch (command) {
        case "start":
            console.log("Starting...");
        case "stop":
            console.log("Stoppoing...");
        case "pause":
            console.log("Pausing...");
        case "resume":
            console.log("Resuming...");

    }
}