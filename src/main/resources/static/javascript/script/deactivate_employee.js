const checkboxes = document.querySelectorAll('.checkbox');
const button = document.getElementById('submitButton');

function checkAll() {
    const allChecked = [...checkboxes].every(cb => cb.checked);
	button.classList.toggle('restricted', !allChecked);

   
}

checkboxes.forEach(cb => {
    cb.addEventListener('change', checkAll);
});

checkAll();
