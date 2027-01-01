document.querySelectorAll(".secao-conteudos").forEach((secao) => {
    const lista = secao.querySelector(".lista-conteudos");
    const voltar = secao.querySelector(".seta-voltar");
    const avancar = secao.querySelector(".seta-avancar");

    voltar.addEventListener("click", () => {
        lista.scrollBy({ left: -lista.clientWidth * 0.75 });
    });

    avancar.addEventListener("click", () => {
        lista.scrollBy({ left: lista.clientWidth * 0.75 });
    });
    function atualizarSetas() {
        const fim = lista.scrollWidth - lista.clientWidth;
        voltar.hidden = lista.scrollLeft <= 1;
        avancar.hidden = lista.scrollLeft >= fim - 1;
    }

    lista.addEventListener("scroll", atualizarSetas);
    window.addEventListener("resize", atualizarSetas);
    atualizarSetas();
});