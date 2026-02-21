function validateForm() {

    let name = document.getElementById("name").value.trim();
    let email = document.getElementById("email").value.trim();
    let password = document.getElementById("password").value.trim();
    let branch = document.getElementById("branch").value.trim();
    let phone = document.getElementById("phone").value.trim();
    let cgpa = document.getElementById("cgpa").value.trim();
    let skills = document.getElementById("skills").value.trim();

    // Name
    if (name === "") {
        alert("Name is required");
        return false;
    }

    // Email
    if (email === "") {
        alert("Email is required");
        return false;
    }

    let emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email)) {
        alert("Enter a valid email address");
        return false;
    }

    // Password
    if (password === "") {
        alert("Password is required");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters");
        return false;
    }

    // Branch
    if (branch === "") {
        alert("Branch is required");
        return false;
    }

    // Phone (optional but if entered must be valid)
    if (phone !== "") {
        let phonePattern = /^[0-9]{10}$/;
        if (!phonePattern.test(phone)) {
            alert("Enter valid 10-digit phone number");
            return false;
        }
    }

    // CGPA (optional but if entered must be valid)
    if (cgpa !== "") {
        let cgpaValue = parseFloat(cgpa);
        if (isNaN(cgpaValue) || cgpaValue < 0 || cgpaValue > 10) {
            alert("Enter valid CGPA (0 to 10)");
            return false;
        }
    }

    // Skills (optional length check)
    if (skills.length > 300) {
        alert("Skills description is too long (max 300 characters)");
        return false;
    }

    return true; // submit form
}
