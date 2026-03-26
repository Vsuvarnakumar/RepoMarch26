// ------------------- DOM References -------------------
const postJobBtn = document.getElementById("postJobBtn");
const mainPage = document.getElementById("mainPage");
const jobFormPage = document.getElementById("jobFormPage");
const jobForm = document.getElementById("jobForm");

const companyName = document.getElementById("companyName");
const role = document.getElementById("role");
const description = document.getElementById("description");
const requiredSkills = document.getElementById("requiredSkills");
const address = document.getElementById("address");
const website = document.getElementById("website");

const jobList = document.getElementById("jobList");

const userName = document.getElementById("userName");
const userEmail = document.getElementById("userEmail");
const userPhNo = document.getElementById("userPhNo");
const userCity = document.getElementById("userCity");
const userState = document.getElementById("userState");

const editBtn = document.getElementById("editBtn");
const saveBtn = document.getElementById("saveBtn");
const cancelBtn = document.getElementById("cancelBtn");

const profile_icon = document.getElementsByClassName("Icon2")[0];
const userProfile = document.querySelector(".UserProfile");

const resumeField = document.getElementById("resumeField");
const resumeLink = document.getElementById("resumeLink");
const resumeUpload = document.getElementById("resumeUpload");

const dashSearchInput = document.getElementById("dashSearchInput");
const searchIcon = document.getElementById("searchIcon");

userProfile.style.display = "none";
let isProfileVisible = false;

// ------------------- Function to display resume -------------------
function showResume(user) {
    if (user.resumePath && user.resumePath.length > 0) {
        resumeLink.href = `http://localhost:8080/resumes/${user.resumePath}`;
        resumeLink.textContent = "View Uploaded Resume";
        resumeField.style.display = "block";
    } else {
        resumeField.style.display = "none";
    }
}


// ------------------- Create Job Card Function -------------------
function createJobCardElement(job) {
    const jobCard = document.createElement("div");
    jobCard.classList.add("jobCard");

    jobCard.innerHTML = `
        <div class="jobCardHeader">
            <h3>${job.role} @ ${job.company_name}</h3>
            <p><strong>City:</strong> ${job.city}</p>
        </div>
        <div class="jobDescription">
            <p><strong>Skills:</strong></p>
            <p class="shortSkills">${job.required_skills}</p>
            <p class="fullSkills">${job.required_skills}</p>
            <p><strong>Description:</strong></p>
            <p class="shortDesc">${job.description}</p>
            <p class="fullDesc">${job.description}</p>
        </div>
        <button class="showMoreBtn">Show More</button>
        <a href="${job.company_website}" target="_blank">Visit Website</a>
        <button class="applyBtn">Apply</button>
    `;

    const showMoreBtn = jobCard.querySelector(".showMoreBtn");
    const shortSkills = jobCard.querySelector(".shortSkills");
    const fullSkills = jobCard.querySelector(".fullSkills");
    const shortDesc = jobCard.querySelector(".shortDesc");
    const fullDesc = jobCard.querySelector(".fullDesc");
    const applyBtn = jobCard.querySelector(".applyBtn");

    // Show More / Show Less
    showMoreBtn.addEventListener("click", () => {
        if (!jobCard.classList.contains("expanded")) {
            jobCard.classList.add("expanded");
            shortSkills.style.display = "none";
            fullSkills.style.display = "block";
            shortDesc.style.display = "none";
            fullDesc.style.display = "block";
            showMoreBtn.textContent = "Show Less";
        } else {
            jobCard.classList.remove("expanded");
            shortSkills.style.display = "-webkit-box";
            fullSkills.style.display = "none";
            shortDesc.style.display = "-webkit-box";
            fullDesc.style.display = "none";
            showMoreBtn.textContent = "Show More";
        }
    });

  // ---Apply button----------------
applyBtn.addEventListener("click", () => {
    let email = localStorage.getItem("userEmail"); // check email instead of id
    if (!email) {
        alert("Please login first to apply!");
        return;
    }

    // Prepare user object with email
    const user = {
        email: email
    };

    fetch(`http://localhost:8080/Recruiter/${job.id}/apply`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    })
    .then(res => {
        if (res.ok) {
            alert(`Applied for ${job.role} at ${job.company_name} successfully!`);
        } else {
            alert("Failed to apply. Please try again.");
        }
    })
    .catch(err => alert("Error: " + err.message));
});


    return jobCard;
}

// ------------------- Post Job Button Click -------------------
postJobBtn.addEventListener("click", () => {
    mainPage.style.display = "none";
    userProfile.style.display = "none";
    jobFormPage.style.display = "flex";
});

// ------------------- Load Jobs from Backend -------------------
function loadJobs() {
    fetch("http://localhost:8080/Recruiter")
        .then(res => res.json())
        .then(data => {
            jobList.innerHTML = "";
            data.forEach(job => {
                const card = createJobCardElement(job);
                jobList.appendChild(card);
            });
        })
        .catch(err => console.error(err));
}
loadJobs();

// ------------------- Submit Job Form -------------------
jobForm.addEventListener("submit", (e) => {
    e.preventDefault();

    const jobData = {
       company_name: companyName.value,
    role: role.value,
    description: description.value,
    required_skills: requiredSkills.value,
    city: address.value,
    company_website: website.value
    };

    console.log("company_name:", companyName.value);
console.log("company_website:", website.value);
console.log("required_skills:", requiredSkills.value);

    fetch("http://localhost:8080/Recruiter", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(jobData)
    })
    .then(res => res.json())
    .then(newJob => {
        const newCard = createJobCardElement(newJob); // ensure ID exists
        jobList.appendChild(newCard);
        alert("Job posted successfully!");
        jobForm.reset();
        jobFormPage.style.display = "none";
        mainPage.style.display = "flex";
    })
    .catch(err => alert("Error: " + err.message));
});

// ------------------- Profile Icon Click -------------------
profile_icon.addEventListener("click", () => {
    let email = localStorage.getItem("userEmail");
    if (!email) { alert("No logged-in user!"); return; }

    if (!isProfileVisible) {
        mainPage.style.display = "none";
        jobFormPage.style.display = "none";
        userProfile.style.display = "block";

        fetch(`http://localhost:8080/profile/email/${email}`)
            .then(res => res.json())
            .then(user => {
                userName.textContent = user.name || "";
                userEmail.textContent = user.email || email;
                userPhNo.textContent = user.phone || "";
                userCity.textContent = user.city || "";
                userState.textContent = user.state || "";
                showResume(user);
            })
            .catch(err => console.error(err));

        isProfileVisible = true;
    } else {
        userProfile.style.display = "none";
        mainPage.style.display = "flex";
        isProfileVisible = false;
    }
});

// ------------------- Edit / Save / Cancel Profile -------------------
editBtn.addEventListener("click", () => {
    userName.innerHTML = `<input type="text" value="${userName.textContent}">`;
    userPhNo.innerHTML = `<input type="text" value="${userPhNo.textContent}">`;
    userCity.innerHTML = `<input type="text" value="${userCity.textContent}">`;
    userState.innerHTML = `<input type="text" value="${userState.textContent}">`;
    resumeUpload.style.display = "block";
    editBtn.style.display = "none";
    saveBtn.style.display = "inline-block";
    cancelBtn.style.display = "inline-block";
});

saveBtn.addEventListener("click", () => {
    let email = localStorage.getItem("userEmail");
    let updatedUser = {
        name: userName.querySelector("input").value,
        email: email,
        phone: userPhNo.querySelector("input").value,
        city: userCity.querySelector("input").value,
        state: userState.querySelector("input").value
    };

    fetch(`http://localhost:8080/profile/update/${email}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(updatedUser)
    })
    .then(res => res.json())
    .then(user => {
        userName.textContent = user.name;
        userPhNo.textContent = user.phone;
        userCity.textContent = user.city;
        userState.textContent = user.state;
        alert("Profile updated successfully!");

        editBtn.style.display = "inline-block";
        saveBtn.style.display = "none";
        cancelBtn.style.display = "none";

        if (resumeUpload.files.length > 0) {
            let formData = new FormData();
            formData.append("resume", resumeUpload.files[0]);
            fetch(`http://localhost:8080/profile/uploadResume/${email}`, { method: "POST", body: formData })
                .then(res => res.text())
                .then(msg => {
                    alert(msg);
                    fetch(`http://localhost:8080/profile/email/${email}`)
                        .then(res => res.json())
                        .then(user => showResume(user));
                })
                .catch(err => alert("Error uploading resume: " + err.message));
        }
        resumeUpload.style.display = "none";
    })
    .catch(err => alert("Error: " + err.message));
});

cancelBtn.addEventListener("click", () => {
    fetch(`http://localhost:8080/profile/email/${localStorage.getItem("userEmail")}`)
        .then(res => res.json())
        .then(user => {
            userName.textContent = user.name || "";
            userPhNo.textContent = user.phone || "";
            userCity.textContent = user.city || "";
            userState.textContent = user.state || "";
            showResume(user);

            editBtn.style.display = "inline-block";
            saveBtn.style.display = "none";
            cancelBtn.style.display = "none";
            resumeUpload.style.display = "none";
        });
});

// ------------------- Search Functionality -------------------
searchIcon.addEventListener("click", () => {
    let query = dashSearchInput.value.trim();
    if (!query) { alert("Please enter a role to search!"); return; }

    fetch(`http://localhost:8080/Recruiter/search`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ role: query })
    })
    .then(res => res.json())
    .then(data => {
        jobList.innerHTML = "";
        if (data.length === 0) {
            jobList.innerHTML = `<p style="text-align:center;">No jobs found for "${query}"</p>`;
            return;
        }
        data.forEach(job => {
            const card = createJobCardElement(job);
            jobList.appendChild(card);
        });
    })
    .catch(err => alert("Error fetching search results: " + err.message));
});
