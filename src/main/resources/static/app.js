const API_URL = "http://localhost:8080/api";

// Cek status login saat web dibuka
document.addEventListener("DOMContentLoaded", () => {
    const token = localStorage.getItem("token");
    if (token) {
        switchView('dashboard');
    } else {
        switchView('login');
    }
});

// --- FUNGSI PINDAH HALAMAN (Navigasi) ---
function switchView(viewName) {
    // 1. Sembunyikan semua section
    document.getElementById("login-section").classList.add("d-none");
    document.getElementById("register-section").classList.add("d-none");
    document.getElementById("dashboard-section").classList.add("d-none");
    document.getElementById("navbar").classList.add("d-none");

    // 2. Tampilkan section yang dipilih
    if (viewName === 'login') {
        document.getElementById("login-section").classList.remove("d-none");
    } else if (viewName === 'register') {
        document.getElementById("register-section").classList.remove("d-none");
    } else if (viewName === 'dashboard') {
        document.getElementById("dashboard-section").classList.remove("d-none");
        document.getElementById("navbar").classList.remove("d-none");
        loadPets(); // Panggil data jika masuk dashboard
    }
}

// --- LOGIKA REGISTER ---
async function handleRegister(event) {
    event.preventDefault();
    
    const username = document.getElementById("reg-username").value;
    const email = document.getElementById("reg-email").value;
    const password = document.getElementById("reg-password").value;
    const errorBox = document.getElementById("reg-error");
    const successBox = document.getElementById("reg-success");

    errorBox.classList.add("d-none");
    successBox.classList.add("d-none");

    try {
        const response = await fetch(`${API_URL}/auth/register`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, email, password })
        });

        if (response.ok) {
            successBox.textContent = "Registrasi berhasil! Mengalihkan...";
            successBox.classList.remove("d-none");
            setTimeout(() => switchView('login'), 1500);
        } else {
            const errorText = await response.text();
            errorBox.textContent = "Gagal: " + errorText;
            errorBox.classList.remove("d-none");
        }
    } catch (error) {
        console.error(error);
        errorBox.textContent = "Gagal terhubung ke server.";
        errorBox.classList.remove("d-none");
    }
}

// --- LOGIKA LOGIN ---
async function handleLogin(event) {
    event.preventDefault();
    
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const errorBox = document.getElementById("login-error");

    errorBox.classList.add("d-none");

    try {
        const response = await fetch(`${API_URL}/auth/login`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        });

        if (response.ok) {
            const data = await response.json();
            localStorage.setItem("token", data.token);
            localStorage.setItem("userId", data.userId);
            switchView('dashboard');
        } else {
            errorBox.textContent = "Username atau Password salah!";
            errorBox.classList.remove("d-none");
        }
    } catch (error) {
        console.error(error);
        errorBox.textContent = "Gagal terhubung ke server.";
        errorBox.classList.remove("d-none");
    }
}

// --- LOGIKA LOAD DATA ---
async function loadPets() {
    const petList = document.getElementById("pet-list");
    const loader = document.getElementById("loader");
    const token = localStorage.getItem("token");

    loader.classList.remove("d-none");
    petList.innerHTML = "";

    try {
        const response = await fetch(`${API_URL}/pets`, {
            method: "GET",
            headers: { "Authorization": "Bearer " + token }
        });

        if (response.ok) {
            const pets = await response.json();
            renderPetCards(pets);
        } else {
            // Jika token expired (401/403), logout
            if(response.status === 401 || response.status === 403) logout();
        }
    } catch (error) {
        console.error(error);
    } finally {
        loader.classList.add("d-none");
    }
}

function renderPetCards(pets) {
    const petList = document.getElementById("pet-list");
    if (pets.length === 0) {
        petList.innerHTML = `<div class="col-12 text-center text-muted">Belum ada hewan peliharaan.</div>`;
        return;
    }
    pets.forEach(pet => {
        petList.insertAdjacentHTML("beforeend", `
            <div class="col-md-4">
                <div class="card pet-card border-0 shadow-sm h-100">
                    <div class="card-body text-center">
                        <div class="bg-primary text-white rounded-circle d-inline-flex align-items-center justify-content-center mb-3" style="width: 60px; height: 60px;">
                            <i class="fas fa-dog fa-2x"></i>
                        </div>
                        <h5 class="card-title fw-bold">${pet.name}</h5>
                        <p class="card-text text-muted">${pet.species}</p>
                    </div>
                </div>
            </div>
        `);
    });
}

function logout() {
    localStorage.removeItem("token");
    localStorage.removeItem("userId");
    switchView('login');
}