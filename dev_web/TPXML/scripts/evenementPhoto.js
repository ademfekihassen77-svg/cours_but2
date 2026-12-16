window.onload=init;
function init(){

    let tableau=document.getElementsByTagName("img")

    for (let i = 0 ; i<tableau.length ; i++){
        tableau[i].onmouseover=afficherInfos;
        tableau[i].onmouseout=efface;
    }

}
let voilier = ["    A","    B","    C","    D"]
let image = ["photos/ALLAGRANDE MAPEI-Imoca.jpg.webp","photos/INITIATIVES COEUR-IMOCA.jpg.webp","photos/SOLIDAIRES EN PELOTON - Ocean Fifty.jpg.webp","photos/TEAMWORKTEAM SNEF.jpg.webp"]


function afficherInfos(){
console.log('4')
    let h4 =  document.createElement("h4");
    let h5 =  document.createElement("h5");

    let imgvoil = document.createElement("img");


    console.log(this.getAttribute("alt"));


    let div = document.getElementById("result");

    h4.appendChild(document.createTextNode(this.getAttribute("alt")));
    h5.appendChild(document.createTextNode(voilier[this.getAttribute("id")-1]));



    imgvoil.setAttribute("src",image[this.getAttribute("id")-1]);
    imgvoil.setAttribute("alt",image[this.getAttribute("id")-1]);
    imgvoil.setAttribute("height", 150);
    imgvoil.setAttribute("width", 250);



    div.appendChild(h4);
    div.appendChild(h5);
    div.appendChild(imgvoil);
}

function efface(){
    let divResult = document.getElementById("result")
    divResult.innerHTML="";
}