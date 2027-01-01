// Cada seção tem a própria lista e as próprias setas
document.querySelectorAll(".secao-conteudos").forEach((secao) => {
    const lista = secao.querySelector(".lista-conteudos");
    const voltar = secao.querySelector(".seta-voltar");
    const avancar = secao.querySelector(".seta-avancar");

    // Rola 75% da largura visível da lista
    voltar.addEventListener("click", () => {
        lista.scrollBy({ left: -lista.clientWidth * 0.75 });
    });

    avancar.addEventListener("click", () => {
        lista.scrollBy({ left: lista.clientWidth * 0.75 });
    });

    // Esconde a seta quando não há mais nada para aquele lado
    function atualizarSetas() {
        const fim = lista.scrollWidth - lista.clientWidth;
        voltar.hidden = lista.scrollLeft <= 1;
        avancar.hidden = lista.scrollLeft >= fim - 1;
    }

    lista.addEventListener("scroll", atualizarSetas);
    window.addEventListener("resize", atualizarSetas);
    atualizarSetas();
});
