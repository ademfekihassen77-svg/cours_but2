
/*
window.onload = init ;
function init (){
    let request = new XMLHttpRequest();
    request.open("GET","JSON/Route_du-cafe.json");
    request.send();
    request.onreadystatechange = function (){
        traitement (request);
    }


}
function traitement (request){
    console.log(request.readyState + " " + request.status);

    if (request.readyState == 4 && request.status == 200 ){
        let JsonToJS = JSON.parse(request.responseText)
        let classVoilier = JsonToJS.classes ;

        for (let i = 0; i < classVoilier.length; i++) {
            let div = document.getElementById("logos");

            let imglogo = document.createElement("img");

            imglogo.setAttribute("src", "photos/" + classVoilier[i].logo);
            imglogo.setAttribute("alt", classVoilier[i].nom);
            imglogo.setAttribute("height", 250);
            imglogo.setAttribute("width", 250);

            imglogo.onmouseover = function(){
                afficheInfos(classVoilier[i])
            }
            div.appendChild(imglogo);
        }

    }

}

function afficheInfos(objetClasqe){


    let div = document.getElementById("infos");


    div.innerHTML = ""

    let titre = document.createElement("h2");
    titre.textContent = objetClasqe.nom;

    div.appendChild(titre);
    for (let i = 0; i < objetClasqe.voiliers.length; i++) {


        let voiliersNom = document.createElement("h3");
        voiliersNom.setAttribute("id", "nom");
        voiliersNom.textContent = "nom : "+objetClasqe.voiliers[i].nom;

        let voiliersSkipper = document.createElement("h3");
        voiliersSkipper.setAttribute("id", "skipper");
        voiliersSkipper.textContent = "skipper : "+ objetClasqe.voiliers[i].skippers;

        div.appendChild(voiliersNom);
        div.appendChild(voiliersSkipper);

    }



}*/
window.onload = init;

function init (){
    let request = new XMLHttpRequest();
    request.open("GET","JSON/Route_du-cafe.json");
    request.send();
    request.onreadystatechange = function (){
        traitement (request);
    }
}

function traitement (request){
    console.log(request.readyState + " " + request.status);

    if (request.readyState == 4 && request.status == 200 ){
        let JsonToJS = JSON.parse(request.responseText);
        let classVoilier = JsonToJS.classes;

        for (let i = 0; i < classVoilier.length; i++) {
            let div = document.getElementById("logos");

            let imglogo = document.createElement("img");

            imglogo.setAttribute("src", "photos/" + classVoilier[i].logo);
            imglogo.setAttribute("alt", classVoilier[i].nom);
            imglogo.setAttribute("height", 250);
            imglogo.setAttribute("width", 250);

            imglogo.onmouseover = function(){
                afficheInfos(classVoilier[i]);
            }
            div.appendChild(imglogo);
        }
    }
}

function afficheInfos(objetClasqe){
    let div = document.getElementById("infos");
    div.innerHTML = "";

    let titre = document.createElement("h2");
    titre.textContent = objetClasqe.nom;
    div.appendChild(titre);

    // Création du tableau
    let table = document.createElement("table");
    table.border = "1"; // Optionnel : pour ajouter une bordure visible

    // Création de l'en-tête du tableau
    let thead = document.createElement("thead");
    thead.innerHTML = "<tr><th>Numéro</th><th>Voilier</th><th>Skippers</th></tr>";
    table.appendChild(thead);

    // Création du corps du tableau
    let tbody = document.createElement("tbody");

    for (let i = 0; i < objetClasqe.voiliers.length; i++) {
        let tr = document.createElement("tr");

        // 1ère colonne : Numéro (adaptez selon le nom de la propriété dans votre JSON, par ex. .numero ou .id)
        let tdNumero = document.createElement("td");
        tdNumero.textContent = objetClasqe.voiliers[i].numero || (i + 1); // Utilise un numéro par défaut si inexistant

        // 2ème colonne : Nom du voilier
        let tdNom = document.createElement("td");
        tdNom.textContent = objetClasqe.voiliers[i].nom;

        // 3ème colonne : Skippers
        let tdSkipper = document.createElement("td");
        tdSkipper.textContent = objetClasqe.voiliers[i].skippers;

        // Ajout des cellules dans la ligne
        tr.appendChild(tdNumero);
        tr.appendChild(tdNom);
        tr.appendChild(tdSkipper);

        // Ajout de la ligne dans le corps du tableau
        tbody.appendChild(tr);
    }

    table.appendChild(tbody);
    div.appendChild(table);
}

