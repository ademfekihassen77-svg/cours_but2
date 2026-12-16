<?php

// En fin d'url, indiquer le nom du fichier csv :

// http://localhost/.../../creationXML.php?csv=Voiliers.csv

echo "Création du fichier Voiliers.xml <br/>";

// Création du document XML

$dom = new DOMDocument();
$dom -> version = "1.0";

$dom -> encoding = "UTF-8";

$dom -> formatOutput = true;

// Création et ajout de la racine <voiliers>

$racine = $dom -> createElement ("voiliers");

$racine -> setAttribute ("transat", "Route du Rhum 2026");

$dom->appendChild($racine);

// Ouverture en mode lecture du ficher CSV

$fichier_csv = fopen("Voiliers.csv", "r");

// Lecture de l'en-tete du ficher CSV

$delimiteur = ",";

fgetcsv($fichier_csv, 1500, $delimiteur);

// Lecture ligne par ligne des données du fichier CSV

$i = 1;

while ($champs = fgetcsv($fichier_csv, 1500, $delimiteur)) {



    // 1. Création du nœud <voilier> avec ses attributs techniques
    $voilier = $dom->createElement("voilier");
    $voilier->setAttribute("numero", trim($champs[0]));
    $voilier->setAttribute("class", trim($champs[2]));
    $voilier->setAttribute("longueur", trim($champs[5]));
    $voilier->setAttribute("annee", trim($champs[3]));

    // 2. Informations générales du bateau
    $nom = $dom->createElement("nom");
    $nom->appendChild($dom->createTextNode(trim($champs[1])));
    $voilier->appendChild($nom);

    $arch = $dom->createElement("architecte");
    $arch->appendChild($dom->createTextNode(trim($champs[6])));
    $voilier->appendChild($arch);

    $photo = $dom->createElement("photos");
    $photo->appendChild($dom->createTextNode(trim($champs[4])));
    $voilier->appendChild($photo);



    // 3. Regroupement des informations du skipper dans <skipeur>
    $skipeur = $dom->createElement("skipeur");
    $skipeur->setAttribute("age", trim($champs[10]));
    $skipeur->setAttribute("sex", trim($champs[11]));
    $skipeur->setAttribute("participation", trim($champs[12]));

    $nomSkipeur = $dom->createElement("nom");
    $nomSkipeur->appendChild($dom->createTextNode(trim($champs[7])));
    $skipeur->appendChild($nomSkipeur);

    $port = $dom->createElement("port_attache");
    $port->appendChild($dom->createTextNode(trim($champs[8])));
    $skipeur->appendChild($port);

    $nat = $dom->createElement("nationalite");
    $nat->appendChild($dom->createTextNode(trim($champs[9])));
    $skipeur->appendChild($nat);



    $voilier->appendChild($skipeur);

    // 4. Informations annexes (Prénom N.)
    $auteur = $dom->createElement("auteur_saisie");
    $auteur->appendChild($dom->createTextNode(trim($champs[13])));
    $voilier->appendChild($auteur);

    // 5. Ajout final du voilier à la racine
    $racine->appendChild($voilier);
}

fclose($fichier_csv);

$dom -> save("Voiliers.xml") or die ("Erreur dans la création du fichier XML");



?>