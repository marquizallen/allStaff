const department = document.getElementById('department');
const deptOption = document.querySelectorAll('.deptOption');
const position = document.getElementById('position');
const positionOpts = document.querySelectorAll('.positionOptions');

const submit = document.getElementById('submit');
const hourlyInput = document.getElementById('hourlyRateInput');

hourlyInput.addEventListener('input', function () {
    const value = hourlyInput.value.trim();
	
    const isValid = value !== '' && !isNaN(value) && isFinite(value);

    if (isValid) {
        submit.classList.add('activate');
    } else {
        submit.classList.remove('activate');
    }
});

department.addEventListener("change", () => {
    const selectedOption = department.options[department.selectedIndex];

	// First, reset all options
	positionOpts.forEach(option => {
	    option.disabled = false;
	});

	// Then apply restrictions
	if (selectedOption.textContent === "Management") {
	    positionOpts.forEach(option => {
	        if (
	            option.value === "COORD" ||
	            option.value === "ASSOC" ||
	            option.value === "LEAD"
	        ) {
	            option.disabled = true;
	        }
	    });

	} else if (
		selectedOption.textContent === "Custodian") {
	    positionOpts.forEach(option => {
	        if (
	            option.value === "ASM" ||
	            option.value === "COORD"
	        ) {
	            option.disabled = true;
	        }
	    });
	}
	
	else if (
		selectedOption.textContent === "Front End" ||
		selectedOption.textContent === "Electronics" ||
		selectedOption.textContent === "Hardware" ||
		selectedOption.textContent === "Appliances" ||
		selectedOption.textContent === "Stock Room") {
		
			positionOpts.forEach(option =>{
			if(option.value === "ASM" ||
				option.value === "LEAD"
			) {
				option.disabled = true;
			}
		});
	}
	
});