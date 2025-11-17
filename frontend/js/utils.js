function verificarLogin() {
    const usuario = localStorage.getItem("usuario");
    const grupo = localStorage.getItem("grupo");

    if (!usuario || !grupo) {
        window.location.href = "index.html";
    }
}

function logout() {
    localStorage.clear();
    window.location.href = "index.html";
}

function isAdmin() {
    return localStorage.getItem("grupo") === "ADMIN";
}
