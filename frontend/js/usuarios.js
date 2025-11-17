async function inicializarUsuarios() {
    verificarLogin();
    if (!isAdmin()) {
        alert("Acesso negado! Somente ADMIN pode acessar esta página.");
        window.location.href = "dashboard.html";
    }

    carregarGrupos();
    carregarUsuarios();
}

async function carregarGrupos() {
    const res = await fetch("http://localhost:8080/grupos");
    const grupos = await res.json();

    const select = document.getElementById("novoGrupo");
    select.innerHTML = "";

    grupos.forEach(g => {
        select.innerHTML += `<option value="${g.id}">${g.nome}</option>`;
    });
}

async function carregarUsuarios() {
    const res = await fetch("http://localhost:8080/usuarios");
    const dados = await res.json();

    const tabela = document.getElementById("tabelaUsuarios");
    tabela.innerHTML = "";

    dados.forEach(u => {
        tabela.innerHTML += `
            <tr>
                <td>${u.id}</td>
                <td>${u.username}</td>
                <td>${u.grupo.nome}</td>
                <td>
                    <button class="btn btn-danger btn-sm" onclick="deletarUsuario('${u.id}')">Excluir</button>
                </td>
            </tr>
        `;
    });
}

async function criarUsuario() {
    const username = document.getElementById("novoUser").value;
    const senha = document.getElementById("novaSenha").value;
    const grupoId = document.getElementById("novoGrupo").value;

    if (!username || !senha) {
        alert("Preencha os dados!");
        return;
    }

    await fetch("http://localhost:8080/usuarios", {
        method: "POST",
        headers: {"Content-Type": "application/x-www-form-urlencoded"},
        body: `username=${username}&senha=${senha}&grupoId=${grupoId}`
    });

    carregarUsuarios();
}

async function deletarUsuario(id) {
    if (!confirm("Deseja excluir?")) return;

    await fetch(`http://localhost:8080/usuarios/${id}`, {method: "DELETE"});
    carregarUsuarios();
}
