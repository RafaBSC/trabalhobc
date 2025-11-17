async function inicializarGrupos() {
    verificarLogin();

    if (!isAdmin()) {
        alert("Apenas ADMIN pode acessar esta página.");
        window.location.href = "dashboard.html";
    }

    carregarGrupos();
}

async function carregarGrupos() {
    const res = await fetch("http://localhost:8080/grupos");
    const grupos = await res.json();

    const tabela = document.getElementById("tabelaGrupos");
    tabela.innerHTML = "";

    grupos.forEach(g => {
        tabela.innerHTML += `
            <tr>
                <td>${g.id}</td>
                <td>${g.nome}</td>
            </tr>
        `;
    });
}

async function criarGrupo() {
    const nome = document.getElementById("novoGrupo").value;
    if (!nome) {
        alert("Digite um nome!");
        return;
    }

    await fetch("http://localhost:8080/grupos?nome=" + nome, {
        method: "POST"
    });

    carregarGrupos();
}
