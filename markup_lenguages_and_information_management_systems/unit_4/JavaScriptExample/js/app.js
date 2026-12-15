let name = "Darius";
let age = 22;

if (age >= 18) {
    console.log("You are an adult.");
} else {
    console.log("Enjoy while you can, kiddo.");
}

// alert ("Hello, " + name + ", despite being " + age + " years old, how is your day going so far?"); This line will display an alert message to the user with their name and age, asking how their day is going.
console.log("Hello, " + name + ", despite being " + age + " years old, how is your day going so far?"); // This line will log the same message to the console for debugging purposes.
    
const PI = 3.14159; // This constant represents the mathematical constant Pi.

// PI = 3.14;  This line will throw an error because PI is a constant and cannot be reassigned.

console.log(typeof PI); // This line will log the type of the constant PI, which is "number".

for (let i = 0; i < 10 ; i++) {
    let Number = "Number" + (i+1); // This variable is declared inside the loop and will be re-declared in each iteration, also, this variable is scoped to the block of the loop, meaning it cannot be accessed outside of the loop.
    console.log(Number);
    console.log(i);
}

let fruits = ["Apple", "Banana", "Cherry", "Date", "Elderberry"]; 
console.log(fruits[0]); // "Apple".
console.log(fruits[1]); // "Banana".
console.log(fruits[2]); // "Cherry".
console.log(fruits[3]); // "Date".
console.log(fruits[4]); // "Elderberry".

let planets = [];
planets [0] = "Mercury";
planets [1] = "Venus";
planets [2] = "Earth";

console.log (planets[0]);
console.log (planets[1]);
console.log (planets[2]);
