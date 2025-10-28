"use strict";
const buttons = document.getElementsByClassName("placeButton"); //Az osszes gomb a html-ben
let userSign = ""; //A felhasznalonak a jele
let botSign = ""; //A botnak a jele
const userPlaces = []; //A felhasznalo altal elfoglalt helyek
const botPlaces = []; //A bot altal elfoglalt helyek
const freePlaces = [0, 1, 2, 3, 4, 5, 6, 7, 8]; //Az osszes lepes lehetoseg
const allWinSit = [[0, 1, 2], [3, 4, 5], [6, 7, 8], [0, 3, 6], [1, 4, 7], [2, 5, 8], [0, 4, 8], [2, 4, 6]]; //Az osszes gyoztes helyzet
// Jelvalaszto:
function signSelect(selectedSign) {
    userSign = selectedSign;
    botSign = userSign == "o" ? "x" : "o";
    document.getElementById("signSelectDiv").style.display = "none";
    document.getElementById("starterRow").style.display = "";
}
// Kezdo jatekos valaszto:
function starterSelect(starter) {
    setOrder(starter);
    document.getElementById("starterRow").style.display = "none";
    document.getElementById("buttonContainer").style.display = "";
}
// Helykivalasztas:
function selectPlace(place, sign, moverPlaces) {
    let newImg = document.createElement("img");
    newImg.src = `img/${sign}.png`;
    newImg.alt = "Your Sign";
    newImg.classList.add("img-fluid");
    buttons[place].appendChild(newImg);
    buttons[place].disabled = true;
    buttons[place].classList.add("selectedPlace");
    if (moverPlaces.length == 4) {
        quantityChecker(moverPlaces);
    }
    if (checkWin(moverPlaces)) {
        while (freePlaces.length > 0) {
            freePlaces.pop();
        }
        for (let i = 0; i < buttons.length; i++) {
            buttons[i].classList.add("end");
            buttons[i].disabled = true;
        }
        setTimeout(() => {
            endCredits(sign);
        }, 1500);
    }
}
// Usernek a lepese
function userMovement(place) {
    userPlaces.push(place);
    freePlaces.splice(freePlaces.indexOf(place), 1);
    selectPlace(place, userSign, userPlaces);
}
// Botnak a lepese:
function botMovement() {
    let botSelect = freePlaces[Math.floor(Math.random() * freePlaces.length)];
    botPlaces.push(botSelect);
    freePlaces.splice(freePlaces.indexOf(botSelect), 1);
    selectPlace(botSelect, botSign, botPlaces);
}
// Gyozelem ellenorzo:
function checkWin(movements) {
    for (let i = 0; i < allWinSit.length; i++) {
        const checkerList = [];
        for (let j = 0; j < allWinSit[i].length; j++) {
            checkerList.push(movements.includes(allWinSit[i][j]));
        }
        if (checkerList.length == 3 && !(checkerList.includes(false))) {
            return true;
        }
    }
    return false;
}
// Mennyiseg ellenorzo --> Az eredeti szabalyban ha tobb mint 4 lepes van akkor mindig a legutolso torlodik
function quantityChecker(index) {
    freePlaces.push(index[0]);
    buttons[index[0]].innerHTML = "";
    buttons[index[0]].classList.remove("selectedPlace");
    buttons[index[0]].disabled = false;
    index.splice(0, 1);
}
// End credits kezelo --> Ujra jatszik a user vagy kilep
function endCredits(winSign) {
    document.getElementById("resultDiv").style.display = "";
    document.getElementById("resultImg").src = winSign == userSign ? "img/victory.png" : "img/lose.png";
    document.getElementById("resultImg").alt = winSign == userSign ? "You won" : "You lost";
    document.getElementById("resultText").innerHTML = winSign == userSign ? "Congratulation!! You are the winner!!" : "Unfortunetly, you lost the game!!";
}
// A sorrend tenyleges beallitasa:
function setOrder(starter) {
    if (starter == "bot") {
        botMovement();
    }
    for (let i = 0; i < buttons.length; i++) {
        buttons[i].addEventListener("click", () => {
            userMovement(i);
            botMovement();
        });
    }
}
// Oldal ujraindito function
function pageReaload() {
    location.reload();
}
// Oldal bezaro function
function closePage() {
    window.close();
}
// Result divet bezaro function
function closeResult() {
    document.getElementById("resultDiv").style.display = "none";
}
