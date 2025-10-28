const buttons : HTMLCollectionOf<HTMLButtonElement> = document.getElementsByClassName("placeButton") as HTMLCollectionOf<HTMLButtonElement> //Az osszes gomb a html-ben
let userSign : string = "" //A felhasznalonak a jele
let botSign : string = "" //A botnak a jele
const userPlaces : number[] = [] //A felhasznalo altal elfoglalt helyek
const botPlaces : number[] = [] //A bot altal elfoglalt helyek
const freePlaces : number[] = [0, 1, 2, 3, 4, 5, 6, 7, 8] //Az osszes lepes lehetoseg
const allWinSit : number[][] = [[0, 1, 2], [3, 4, 5], [6, 7, 8], [0, 3, 6], [1, 4, 7], [2, 5, 8], [0, 4, 8], [2, 4, 6]] //Az osszes gyoztes helyzet

// Jelvalaszto:
function signSelect(selectedSign : string){
    userSign = selectedSign;
    botSign = userSign == "o" ? "x" : "o";
    (document.getElementById("signSelectDiv") as HTMLDivElement).style.display = "none";
    (document.getElementById("starterRow") as HTMLDivElement).style.display = ""
}

// Kezdo jatekos valaszto:
function starterSelect(starter : string){
    setOrder(starter);
    (document.getElementById("starterRow") as HTMLDivElement).style.display = "none";
    (document.getElementById("buttonContainer") as HTMLDivElement).style.display = ""
}

// Helykivalasztas:
function selectPlace(place : number, sign : string, moverPlaces : number[]){
    let newImg = document.createElement("img")
    newImg.src = `img/${sign}.png`
    newImg.alt = "Your Sign"
    newImg.classList.add("img-fluid")
    buttons[place].appendChild(newImg)
    buttons[place].disabled = true
    buttons[place].classList.add("selectedPlace")
    
    if(moverPlaces.length == 4){
        quantityChecker(moverPlaces);
    }

    if(checkWin(moverPlaces)){
        while (freePlaces.length > 0) {
            freePlaces.pop();
        }

        for(let i = 0; i<buttons.length; i++){
            buttons[i].classList.add("end")
            buttons[i].disabled = true
        }

        setTimeout(() => {
            endCredits(sign)
        }, 1500)
    }
}

// Usernek a lepese
function userMovement(place : number){
    userPlaces.push(place)
    freePlaces.splice(freePlaces.indexOf(place), 1)
    selectPlace(place, userSign, userPlaces)
}

// Botnak a lepese:
function botMovement(){    
    let botSelect : number = freePlaces[Math.floor(Math.random() * freePlaces.length)]
    botPlaces.push(botSelect)
    freePlaces.splice(freePlaces.indexOf(botSelect), 1)
    selectPlace(botSelect, botSign, botPlaces)
}

// Gyozelem ellenorzo:
function checkWin(movements: number[]) : boolean{
    for(let i : number = 0; i<allWinSit.length; i++){
        const checkerList : boolean[] = []
        for(let j : number = 0; j< allWinSit[i].length; j++){
            checkerList.push(movements.includes(allWinSit[i][j]))   
        }
        if (checkerList.length == 3 && !(checkerList.includes(false))){
            return true
        }
    }
    return false
}

// Mennyiseg ellenorzo --> Az eredeti szabalyban ha tobb mint 4 lepes van akkor mindig a legutolso torlodik
function quantityChecker(index : number[]){
    freePlaces.push(index[0])
    buttons[index[0]].innerHTML = ""
    buttons[index[0]].classList.remove("selectedPlace")
    buttons[index[0]].disabled = false
    index.splice(0, 1)
}

// End credits kezelo --> Ujra jatszik a user vagy kilep
function endCredits(winSign : string){
    (document.getElementById("resultDiv") as HTMLDivElement).style.display = "";
    (document.getElementById("resultImg") as HTMLImageElement).src = winSign == userSign ? "img/victory.png" : "img/lose.png";
    (document.getElementById("resultImg") as HTMLImageElement).alt = winSign == userSign ? "You won" : "You lost";
    (document.getElementById("resultText") as HTMLTitleElement).innerHTML = winSign == userSign ? "Congratulation!! You are the winner!!" : "Unfortunetly, you lost the game!!"
}

// A sorrend tenyleges beallitasa:
function setOrder(starter : string){
    if (starter == "bot"){
        botMovement()
    }
    for(let i : number = 0  ; i<buttons.length; i++){
        buttons[i].addEventListener("click", () => {
            userMovement(i)
            botMovement()
        })
    }
}

// Oldal ujraindito function
function pageReaload(){
    location.reload()
}

// Oldal bezaro function
function closePage(){
    window.close()
}

// Result divet bezaro function
function closeResult(){
    (document.getElementById("resultDiv") as HTMLDivElement).style.display = "none";
}