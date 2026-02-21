function validateLogin() {

    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;

    if (email.trim() === "" || password.trim() === "") {
        alert("All fields are required!");
        return false;
    }

    return true;
}
