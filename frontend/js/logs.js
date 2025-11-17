async function inicializarLogs() {
    verificarLogin();

    carregarMySQL();
    carregarMongo();
}

async function carregarMySQL() {
    const res = await fetch("http://localhost:8080/logs/mysql");
    const dados = await res.json();

    const tabela = document.getElementById("logsMysql");
    tabela.innerHTML = "";

    dados.forEach(l => {
        tabela.innerHTML += `
            <tr>
                <td>${l.id}</td>
                <td>${l.usuario}</td>
                <td>${l.status}</td>
                <td>${l.dataHora.replace("T", " ")}</td>
            </tr>
        `;
    });
}

async function carregarMongo() {
    const res = await fetch("http://localhost:8080/logs/mongo");
    const dados = await res.json();

    const tabela = document.getElementById("logsMongo");
    tabela.innerHTML = "";

    dados.forEach(l => {
        tabela.innerHTML += `
            <tr>
                <td>${l.id}</td>
                <td>${l.usuario}</td>
                <td>${l.acao}</td>
                <td>${l.dataHora.replace("T", " ")}</td>
            </tr>
        `;
    });
}
