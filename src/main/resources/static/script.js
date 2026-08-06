const apiUrl = "/students";

// Load students when page opens
window.onload = function () {
    getStudents();
};

// Get all students
function getStudents() {

    fetch(apiUrl)
        .then(response => response.json())
        .then(data => {

            let rows = "";

            data.forEach(student => {

                rows += `
                <tr>
                    <td>${student.id}</td>
                    <td>${student.name}</td>
                    <td>${student.email}</td>
                    <td>${student.course}</td>
                    <td>
                        <button class="edit-btn" onclick="editStudent(${student.id})">Edit</button>
                        <button class="delete-btn" onclick="deleteStudent(${student.id})">Delete</button>
                    </td>
                </tr>
                `;

            });

            document.getElementById("studentTable").innerHTML = rows;

        });
}

// Save or Update Student
function saveStudent() {

    const id = document.getElementById("studentId").value;

    const student = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        course: document.getElementById("course").value
    };

    if (id === "") {

        fetch(apiUrl, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(student)
        })
            .then(() => {
                clearForm();
                getStudents();
            });

    } else {

        fetch(apiUrl + "/" + id, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(student)
        })
            .then(() => {
                clearForm();
                getStudents();
            });

    }
}

// Edit Student
function editStudent(id) {

    fetch(apiUrl + "/" + id)
        .then(response => response.json())
        .then(student => {

            document.getElementById("studentId").value = student.id;
            document.getElementById("name").value = student.name;
            document.getElementById("email").value = student.email;
            document.getElementById("course").value = student.course;

        });

}

// Delete Student
function deleteStudent(id) {

    if (confirm("Are you sure you want to delete this student?")) {

        fetch(apiUrl + "/" + id, {
            method: "DELETE"
        })
            .then(() => {
                getStudents();
            });

    }

}

// Clear Form
function clearForm() {

    document.getElementById("studentId").value = "";
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("course").value = "";

}