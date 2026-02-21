function searchTable() {
	let input = document.getElementById("searchInput").value.toLowerCase();
	let rows = document.querySelectorAll("table tr");

	rows.forEach((row, index) => {
		if (index === 0) return;

		let text = row.innerText.toLowerCase();
		row.style.display = text.includes(input) ? "" : "none";
	});
}


function confirmLogout() {
	return confirm("Are you sure you want to logout?");
}
