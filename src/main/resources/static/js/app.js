const API_BASE_URL = "/api";

// LOAD SKILLS
async function loadSkills() {
    const res = await fetch(`${API_BASE_URL}/skills`);
    const skills = await res.json();

    const grid = document.getElementById("skills-grid");
    grid.innerHTML = "";

    skills.forEach(skill => {
        grid.innerHTML += `
            <div class="card">
                <h3>${skill.name}</h3>
                <p>${skill.category}</p>
                <p>${skill.proficiency}%</p>
            </div>
        `;
    });
}

// LOAD PROJECTS
async function loadProjects() {
    const res = await fetch(`${API_BASE_URL}/projects`);
    const projects = await res.json();

    const grid = document.getElementById("projects-grid");
    grid.innerHTML = "";

    projects.forEach(project => {
        grid.innerHTML += `
            <div class="card">
                <h3>${project.title}</h3>
                <p>${project.description}</p>
                <a href="${project.projectUrl}" target="_blank">View</a>
            </div>
        `;
    });
}

document.addEventListener("DOMContentLoaded", () => {
    loadSkills();
    loadProjects();
});
