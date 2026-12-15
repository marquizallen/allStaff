const departmentBtn = document.getElementById('departmentBtn');
const employeesBtn = document.getElementById('employeesBtn');
const leaveMgmtBtn = document.getElementById('leaveMgmtBtn');
const attendanceBtn = document.getElementById('attendanceBtn');
const schedulesBtn = document.getElementById('schedulesBtn');
const logoutBtn = document.getElementById('logoutButton');
const logoutSubmit = document.getElementById('logOutSubmit');
const dashboardBtn = document.getElementById('dashboardBtn');

document.addEventListener("DOMContentLoaded", ()=>{
    loadPage("/dashboardItems");
});

departmentBtn.addEventListener("click", (e)=>{
    loadPage('/departments');
});

employeesBtn.addEventListener("click",(e)=>{
    loadPage('/employees');
});


attendanceBtn.addEventListener("click", (e)=>{
    loadPage("/attendance");
});
schedulesBtn.addEventListener("click",(e)=>{
    loadPage("/schedManager");

});
dashboardBtn.addEventListener("click", (e)=>{
	loadPage("/dashboardItems");
});

logoutBtn.addEventListener("click", (e)=>{
	logoutSubmit.click();
});







async function loadPage(url) {
    const response = await fetch(url);

    if(!response.ok) {
        throw new Error("Failed to load page");
    }

    const html = await response.text();
    document.getElementById("contentContainer").innerHTML = html;
    
}

async function loadEmployees(event, form) {	
    event.preventDefault();
    const response = await fetch(
        form.action + '?' + new URLSearchParams(new FormData(form))
    );

    const html = await response.text();

    document.querySelector('#contentContainer').innerHTML = html;
    document.querySelectorAll(".deptButtons").forEach(button => button.classList.remove("selected"));
	form.querySelector(".deptButtons").classList.add("selected");
}

async function loadEmployeesByStatus(event, form) {
	event.preventDefault();
	
	const response = await fetch(
		form.action + '?' + new URLSearchParams(new FormData(form)));
		const html = await response.text();
		
		document.querySelector('#contentContainer').innerHTML = html;
		
	
}






/*
THIS WILL BE FOR THE DASHBOARD ITEMS:
*
 */

