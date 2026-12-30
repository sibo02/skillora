document.querySelector("nav").innerHTML = `
<a class="logo" href="index.html">\u2726 Skillora</a>
<div class="links"><a href="index.html">Home</a><a href="jobs.html">Jobs</a><a href="clients.html">Hire talent</a><a href="about.html">How it works</a></div>
<div class="actions"><button type="button" class="theme" aria-label="Change theme"></button><a href="login.html">Log in</a><a class="button" href="register.html">Register</a></div>`;

const toggle = document.querySelector(".theme");
function setTheme(mode) {
  document.body.classList.toggle("light", mode === "light");
  toggle.textContent = mode === "light" ? "\u{1F319}" : "\u2600\uFE0F";
  localStorage.setItem("theme", mode);
}
toggle.onclick = () => setTheme(document.body.classList.contains("light") ? "dark" : "light");
setTheme(localStorage.getItem("theme") === "light" ? "light" : "dark");

document.querySelectorAll(".card, .work").forEach(card => {
  card.onmousemove = e => {
    const box = card.getBoundingClientRect();
    card.style.setProperty("--x", e.clientX - box.left + "px");
    card.style.setProperty("--y", e.clientY - box.top + "px");
  };
});

// pre-select the role when the link is register.html?role=client
const role = new URLSearchParams(location.search).get("role");
const choice = document.querySelector(`input[value="${role}"]`);
if (choice) choice.checked = true;

// show only the chosen category, e.g. jobs.html?cat=Design
const cat = new URLSearchParams(location.search).get("cat");
if (cat) {
  document.querySelectorAll(".work").forEach(job => {
    job.hidden = job.querySelector("small").textContent !== cat;
  });
  document.querySelector("h1").textContent = cat + " jobs";
}
if (location.pathname.endsWith("jobs.html")) {
  fetch("jobs").then(res => res.ok ? res.text() : "").then(html => {
    const grid = document.querySelector(".grid");
    grid.insertAdjacentHTML("afterbegin", html);
    if (cat) grid.querySelectorAll(".work").forEach(job => {
      job.hidden = job.querySelector("small").textContent !== cat;
    });
  });
}
fetch("me").then(res => res.ok ? res.text() : "").then(name => {
  if (!name) return;
  const actions = document.querySelector(".actions");
  actions.querySelectorAll("a").forEach(link => link.remove());

  const hello = document.createElement("span");
  hello.textContent = "Hi, " + name;
  const logout = document.createElement("a");
  logout.href = "logout";
  logout.textContent = "Log out";
  actions.append(hello, logout);
});