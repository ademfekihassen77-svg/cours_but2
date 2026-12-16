window.onload = init;

const chaineJSON = '[{"nom": "Class40", "logo": "Class40.jpg" },' +
    '{"nom": "IMOCA", "logo": "Imoca.jpg" },' +
    '{"nom": "Ocean Fifty", "logo": "OceanFifty.jpg" },' +
    '{"nom": "Ultim", "logo": "Ultim.jpg" }]';

let classVoilier = JSON.parse(chaineJSON);

function init() {

    for (let i = 0; i < classVoilier.length; i++) {
        afficher(i);
    }

}

function afficher(i) {

    let div = document.getElementById("logos");

    let imglogo = document.createElement("img");

    imglogo.setAttribute("src", "photos/" + classVoilier[i].logo);
    imglogo.setAttribute("alt", classVoilier[i].nom);
    imglogo.setAttribute("height", 250);
    imglogo.setAttribute("width", 250);

    imglogo.onmouseover = function() {

        let ancienTitre = document.getElementById("titreVoilier");

        if (ancienTitre != null) {
            ancienTitre.remove();
        }

        let titre = document.createElement("h2");
        titre.setAttribute("id", "titreVoilier");
        titre.textContent = classVoilier[i].nom;

        div.appendChild(titre);
    };

    div.appendChild(imglogo);

}