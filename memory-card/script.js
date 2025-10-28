"use strict";
const allCard = []; //Az osszes kartya
const shuffledCard = []; //A kevert pakli
const numberList = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12,]; //A szamok listaja, ezekkel a szamokkal erjuk el a kepeket
const choosedCards = []; //A mar kivalasztott kartyak, max 2db elemet tartalmaz
const foundedPairs = []; //A mar megtalallt kartyak
// Lenyegeben felsetupolja a "palyat"
function setTable() {
    for (let i = 0; i < 24; i += 8) { //Vegigmegy a kartyakon
        const selectedRow = shuffledCard.slice(i, i + 8); //egy sorban 8db kartya talalhato
        const divRow = document.createElement("div"); //Az adott sornak a divje
        divRow.classList.add("row");
        for (let j = 0; j < selectedRow.length; j++) { //Hozzaadja a sorhoz az adott sornak a kepeit
            divRow.appendChild(selectedRow[j]);
        }
        document.getElementById("cardContainer").appendChild(divRow); //Es a sort hozzaadja a cardContainerhez
    }
}
// Kartyavalszto fuggveny:
function selectCard(cardNumber, wantedCard) {
    if (foundedPairs.includes(wantedCard) || choosedCards.filter(c => c.img == wantedCard).length > 0) { //Csak akkor fut le ha meg nem talalta meg a user vagy nem epp azt a kartyat valasztotta ki elsonek
        return;
    }
    wantedCard.src = `./images/card-imgs/${cardNumber}.jpg`; //Beallitjuk az adott kepet
    choosedCards.push({ cardN: cardNumber, img: wantedCard });
    if (choosedCards.length == 2) { //Ha mar a masodik kartya lett kivalasztva
        if (choosedCards[0].cardN == cardNumber) { //Ha a user part talalt
            foundedPairs.push(choosedCards[0].img); //Lementjuk a ket kepet
            foundedPairs.push(wantedCard);
            if (foundedPairs.length == 24) { //Es megvizsgaljuk, hogy vege lett-e a jateknak
                setResult(true); //Ha vege lett akkor kiirjuk az eredmenyeket
                return;
            }
            choosedCards.splice(0, 2);
            return;
        }
        setTimeout(() => {
            choosedCards[0].img.src = "./images/other/card-bg.png";
            choosedCards[1].img.src = "./images/other/card-bg.png";
            choosedCards.splice(0, 2);
        }, 1000);
    }
}
// Oldal ujraindito fuggveny
function pageReaload() {
    location.reload();
}
// Oldal bezaro fuggveny
function closePage() {
    window.close();
}
// Eredmenyjelzo divet bezaro fuggveny
function closeResult() {
    document.getElementById("resultDiv").style.display = "none";
}
// Oldal betoltesekor a kovetkezoket csinalja meg a script:
document.addEventListener("DOMContentLoaded", () => {
    for (let i = 0; i < 24; i++) { //Letrehozzuk a paklit
        const eachCard = document.createElement("img");
        eachCard.src = "./images/other/card-bg.png"; //Eredetileg a kartyaknak csak a hat oldalat latjuk
        eachCard.classList.add("cardImg", "img-fluid");
        allCard.push(eachCard);
    }
    // Megkeverjuk a paklit
    for (let i = 0; i < 24; i++) {
        let randomIndex = Math.floor(Math.random() * allCard.length);
        let selectedNumber = numberList[randomIndex];
        let selectedImg = allCard[randomIndex];
        allCard[randomIndex].addEventListener("click", () => {
            selectCard(selectedNumber, selectedImg);
        });
        // Es az adott kartyat hozzarakjuk a kevert paklihoz es altavolitjuk a nem kevert paklibol
        shuffledCard.push(allCard[randomIndex]);
        allCard.splice(randomIndex, 1);
        numberList.splice(randomIndex, 1);
    }
    setTable();
    // Idozito
    let minuteCounter = 120; //Az ido limit masodpercben
    const testInterval = setInterval(() => {
        if (foundedPairs.length == 24) { //Ha megvan az osszes par akkor abba marad az idozito
            clearInterval(testInterval);
        }
        minuteCounter -= 1;
        if (minuteCounter == 0) { //Ha lejar a timer akkor kiirjuk az eredmenyt
            setResult(false);
            clearInterval(testInterval);
        }
        // HTML-ben formazottan kiirjuk, hogy mennyi ido van vissza
        document.getElementById("timerTitle").innerHTML = `${String(Math.floor(minuteCounter / 60)).length == 2 ? Math.floor(minuteCounter / 60) : '0' + Math.floor(minuteCounter / 60)}:${String(Math.round(minuteCounter % 60)).length == 2 ? Math.round(minuteCounter % 60) : "0" + Math.round(minuteCounter % 60)}`;
    }, 1000);
});
// Eredmenyt kiiro fuggveny:
function setResult(win) {
    document.getElementById("resultDiv").style.display = "";
    document.getElementById("resultImg").src = win ? "./images/other/victory.gif" : "./images/other/lose.gif";
    document.getElementById("resultImg").alt = win ? "You won" : "You lost";
    document.getElementById("resultText").innerHTML = win ? "Congratulation!! You are the winner!!" : "Unfortunetly, you lost the game!!";
}
