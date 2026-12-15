const addEmployee = document.getElementById('addEmployee');

addEmployee.addEventListener("click", ()=>{
	console.log("Woow");
	
	
});


async function loadPage(url) {
    const response = await fetch(url);

    if(!response.ok) {
        throw new Error("Failed to load page");
    }

    const html = await response.text();
    document.getElementById("contentContainer").innerHTML = html;
    
}