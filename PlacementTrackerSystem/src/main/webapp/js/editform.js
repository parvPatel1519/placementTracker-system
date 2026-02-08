function validateEditProfile() {

    const name = document.getElementById("name").value.trim();
    const branch = document.getElementById("branch").value.trim();
    const semester = document.getElementById("semester").value.trim();
    const cgpa = document.getElementById("cgpa").value.trim();

    if (name === "" || branch === "" || semester === "" || cgpa === "") {
        alert("All fields are required!");
        return false;
    }

    if (isNaN(semester) || semester <= 0) {
        alert("Semester must be a valid number");
        return false;
    }

    if (isNaN(cgpa) || cgpa < 0 || cgpa > 10) {
        alert("CGPA must be between 0 and 10");
        return false;
    }

    return true;
}
