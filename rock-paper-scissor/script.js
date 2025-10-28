var spells = ["rock", "paper", "scissor"];
var botImg = document.getElementById("botPick");
var resultPlace = document.getElementById("result");
var allImg = document.getElementsByTagName("img");
var result = "";
function game(selected) {
    var botPick = spells[Math.round(Math.floor(Math.random() * 3))]; //bot valasztasa
    if (selected == botPick) { //dontetlen
        result = "Draw";
    }
    else if (selected == "rock" && botPick == "scissor" || selected == "scissor" && botPick == "paper" || selected == "paper" && botPick == "rock") { //user gyoztes esetek
        result = "You are the winner!!!!";
    }
    else { //user vesztes eset
        result = "You lost :(";
    }
    // Beallitjuk, hogy ne lehessen a tobbi kepet megnyomni
    for (var i = 0; i < allImg.length; i++) {
        if (allImg[i].alt != spells[spells.indexOf(selected)] && allImg[i].alt != "") {
            allImg[i].classList.add("unselected");
        }
    }
    // lathatova tesszuk a vs feliratot es az ujraindito gombot:
    document.getElementById("vsText").style.display = "";
    document.getElementById("reloadButton").style.display = "";
    // a bot kepenek adatai:
    botImg.src = "img/".concat(botPick, ".png");
    botImg.alt = botPick;
    botImg.title = botPick;
    resultPlace.innerHTML = result;
}
// ujraindito fuggveny
function reload() {
    window.location.reload();
}
document.addEventListener("DOMContentLoaded", function () {
    localStorage.setItem("User win", "0");
    localStorage.setItem("Computer win", "0");
    localStorage.setItem("Tie", "0");
});
