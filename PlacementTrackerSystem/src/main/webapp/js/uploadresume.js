function validateResume() {
    var fileInput = document.getElementById("resumeFile");
    var filePath = fileInput.value;

    if (filePath === "") {
        alert("Please select a resume file.");
        return false;
    }

    var allowedExtensions = /(\.pdf|\.doc|\.docx)$/i;

    if (!allowedExtensions.exec(filePath)) {
        alert("Invalid file type. Please upload PDF, DOC, or DOCX only.");
        fileInput.value = "";
        return false;
    }

    return true;
}
