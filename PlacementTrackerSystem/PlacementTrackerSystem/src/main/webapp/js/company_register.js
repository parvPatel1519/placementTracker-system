function validateForm() {

    let phone = document.getElementById("phone").value;
    let password = document.getElementById("password").value;

    if (phone.length < 10) {
        alert("Phone number must be at least 10 digits");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters");
        return false;
    }

    return true;
}
