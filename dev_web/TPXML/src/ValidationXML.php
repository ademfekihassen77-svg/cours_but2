<?php
$dom = new DOMDocument();
$dom->load("Voiliers.xml");
if($dom -> validate()){
    echo "ce document XML est valide !";
}


?>