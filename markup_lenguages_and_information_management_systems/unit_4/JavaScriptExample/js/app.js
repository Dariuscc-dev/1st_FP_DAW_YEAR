let name = "Darius";
let age = 22;

if (age >= 18) {
    console.log("You are an adult.");
}
else {
    console.log("Enjoy while you can, kiddo.");
}

console.log("-------------------------------------------------------------------------------");

// alert ("Hello, " + name + ", despite being " + age + " years old, how is your day going so far?"); This line will display an alert message to the user with their name and age, asking how their day is going.
console.log("Hello, " + name + ", despite being " + age + " years old, how is your day going so far?"); // This line will log the same message to the console for debugging purposes.

const PI = 3.14159; // This constant represents the mathematical constant Pi.

// PI = 3.14;  This line will throw an error because PI is a constant and cannot be reassigned.

console.log("-------------------------------------------------------------------------------");

console.log(typeof PI); // This line will log the type of the constant PI, which is "number".

console.log("-------------------------------------------------------------------------------");

for (let i = 0; i < 10; i++) {
    let Number = "Number" + (i + 1); // This variable is declared inside the loop and will be re-declared in each iteration, also, this variable is scoped to the block of the loop, meaning it cannot be accessed outside of the loop.
    console.log(Number);
    console.log(i);
}

console.log("-------------------------------------------------------------------------------");

let fruits = ["Apple", "Banana", "Cherry", "Date", "Elderberry"];
console.log(fruits[0]); // "Apple".
console.log(fruits[1]); // "Banana".
console.log(fruits[2]); // "Cherry".
console.log(fruits[3]); // "Date".
console.log(fruits[4]); // "Elderberry".

console.log("-------------------------------------------------------------------------------");

let planets = [];
planets[0] = "Mercury";
planets[1] = "Venus";
planets[2] = "Earth";

console.log(planets[0]);
console.log(planets[1]);
console.log(planets[2]);

console.log("-------------------------------------------------------------------------------");

let day = 3;

switch (day) {
    case 1:
        console.log("Monday");
        break;

    case 2:
        console.log("Tuesday");
        break;

    case 3:
        console.log("Wednesday");
        break;

    case 4:
        console.log("Thursday");
        break;

    case 5:
        console.log("Friday");
        break;

    case 6:
        console.log("Saturday");
        break;

    case 7:
        console.log("Sunday");
        break;

    default:
        console.log("Enter a valid date");
}

console.log("-------------------------------------------------------------------------------");

let n = 0;

while (n < 9) {
    console.log("Life is beautiful");
    n++;
}

console.log("-------------------------------------------------------------------------------");

let m = 0;

do {
    console.log("Life is still beautiful");
    m++;
} while (m < 10);

console.log("-------------------------------------------------------------------------------");

for (let i = 0; i < 8; i++) {
    if (i == 3) continue;
    if (i == 7) break;
    console.log (i);
}