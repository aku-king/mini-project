// This function runs when the HTML document has fully loaded
document.addEventListener('DOMContentLoaded', function() {

    // 1. Find the button and the message paragraph in the HTML
    const myButton = document.getElementById('colorButton');
    const myMessage = document.getElementById('message');

    // 2. Add an "event listener" to the button.
    // This waits for a user to 'click' the button.
    myButton.addEventListener('click', function() {
        
        // 3. When clicked, run this code:
        
        // Change the text of the message paragraph
        myMessage.textContent = "You clicked the button! JavaScript is working!";

        // Change the button's text
        myButton.textContent = "Clicked!";

        // Change the button's background color
        myButton.style.backgroundColor = '#dc3545'; // Red color
    });

});