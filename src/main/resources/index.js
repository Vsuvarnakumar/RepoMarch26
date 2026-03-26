
// Signup elements
let s_Username = document.getElementById("S_username");
let s_Email = document.getElementById("S_email");
let s_Password = document.getElementById("S_password");
let s_ConfirmPassword = document.getElementById("S_confirmPassword");
let signupForm = document.getElementById("signupForm");
let created = document.querySelector(".created");
let navbar=document.querySelector(".Navbar");
// Login elements
let l_Email = document.getElementById("L_email");
let l_Password = document.getElementById("L_password");
let loginForm = document.getElementById("loginForm");
let loginMessage = document.createElement("p");
loginForm.appendChild(loginMessage);

// Form containers
let signupDiv = document.querySelector(".signup");
let loginDiv = document.querySelector(".login");

// Navbar buttons
let signupButton = document.querySelector(".signup-button");
let loginButton = document.querySelector(".login-button");
navbar.classList.remove("hidden");
// Toggle forms on navbar click
signupButton.addEventListener("click", () => {
    signupDiv.classList.remove("hidden"); // show signup
    loginDiv.classList.add("hidden");     // hide login
});

loginButton.addEventListener("click", () => {
    loginDiv.classList.remove("hidden");  // show login
    signupDiv.classList.add("hidden");    // hide signup
});

// Signup form submission
signupForm.addEventListener("submit", function(event) {
    event.preventDefault();

    if (!s_Username.value || !s_Email.value || !s_Password.value || !s_ConfirmPassword.value) {
        alert("Please fill all the fields!");
        return;
    }

    if (s_Password.value.length < 8) {
        alert("Password is too weak!");
        return;
    }

    if (s_Password.value !== s_ConfirmPassword.value) {
        alert("Passwords do not match!");
        return;
    }

    let userData = {
        name: s_Username.value,
        email: s_Email.value,
        password: s_Password.value
    };

    fetch("http://localhost:8080/profile", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(userData)
    })
    .then(res => res.text())
    .then(msg => {
        created.textContent = msg;
        if (msg === "Account Created Successfully") {
            signupDiv.classList.add("hidden");    // hide signup
            loginDiv.classList.remove("hidden");  // show login
        }
    })
    .catch(err => alert("Signup failed: " + err.message));
});

// Login form submission
loginForm.addEventListener("submit", function(event) {
    event.preventDefault();

    if (!l_Email.value || !l_Password.value) {
        alert("Please enter both email and password!");
        return;
    }

    let loginData = {
        email: l_Email.value,
        password: l_Password.value
    };

    fetch("http://localhost:8080/profile/login", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(loginData)
    })
    .then(res => res.text())
    .then(msg => {
        loginMessage.textContent = msg;
        if (msg === "Login Successful" || msg === "Login successful") {
            localStorage.setItem("userEmail", l_Email.value);
            loginDiv.classList.add("hidden");
            navbar.classList.add("hidden"); 
            alert("Login Successful!");
            window.location.href ="static/dashboard.html";
        }
    })
    .catch(err => alert("Login failed: " + err.message));
});

