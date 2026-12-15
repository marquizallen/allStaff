const clockInBtn = document.getElementById('clockInButton');
const toggleButtons = document.querySelector('toggleButtons');
const buttonsDiv = document.getElementById('buttonsDiv');
const clockOutBtn = document.getElementById('clockOutButton');

clockInBtn.addEventListener("click", (e)=>{
    const punchInDiv = document.getElementById('punchInDiv');
    punchInDiv.classList.toggle("active", true);
    buttonsDiv.classList.toggle("hidden", true);

});


clockOutBtn.addEventListener("click", (e)=>{
    const punchOutDiv = document.getElementById('punchOutDiv');
    punchOutDiv.classList.toggle("active", true);
    buttonsDiv.classList.toggle("hidden",true);

});

const cancelPunch = document.querySelectorAll('.cancelPunch');
cancelPunch.forEach(cancel=>{
    cancel.addEventListener("click",()=>{
        punchInDiv.classList.toggle("active", false);
        punchOutDiv.classList.toggle("active", false);
        buttonsDiv.classList.toggle("hidden", false);
    });

});


