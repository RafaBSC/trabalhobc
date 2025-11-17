async function login() {
    const username = document.getElementById("username").value;
    const senha = document.getElementById("senha").value;

    try {
        const resp = await fetch("http://localhost:8080/api/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, senha })
        });

        const data = await resp.json();

        const msg = document.getElementById("msg");
        msg.textContent = data.mensagem;

        if (data.sucesso) {
            msg.classList.remove("text-danger");
            msg.classList.add("text-success");

            // 🔥 SALVANDO DA MANEIRA CORRETA !!!
            localStorage.setItem("usuario", data.usuario);
            localStorage.setItem("grupo", data.grupo);   // <-- FALTAVA ISSO!!!
            localStorage.setItem("logado", "true");

            setTimeout(() => {
                window.location.href = "dashboard.html";
            }, 500);

        } else {
            msg.classList.remove("text-success");
            msg.classList.add("text-danger");
        }

    } catch (e) {
        alert("Erro ao fazer login!");
        console.error(e);
    }
}
