document.getElementById("btnConverter").addEventListener("click", async function () {

    const input = document.getElementById("fileInput");
    const file = input.files[0];
    const msg = document.getElementById("msg");

    if (!file) {
        msg.innerText = "Selecione um arquivo!";
        return;
    }

    const formData = new FormData();
    formData.append("arquivo", file);

    try {
        msg.innerText = "Convertendo... ⏳";

        const response = await fetch("http://localhost:8081/upload", {
            method: "POST",
            body: formData
        });

        if (!response.ok) {
            msg.innerText = "Erro ao converter ❌";
            return;
        }

        const blob = await response.blob();

        const link = document.createElement("a");
        link.href = window.URL.createObjectURL(blob);
        link.download = "resultado.txt";
        link.click();

        msg.innerText = "Download pronto ✅";

    } catch (error) {
        console.error(error);
        msg.innerText = "Erro na requisição ❌";
    }
});