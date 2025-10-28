const spells = ["rock", "paper", "scissor"]
const botImg = document.getElementById("botPick")
const resultPlace = document.getElementById("result")
const allImg = document.getElementsByTagName("img")
let result = ""

function game(selected){
    let botPick = spells[Math.round(Math.floor(Math.random() * 3))] //bot valasztasa
    
    if(selected == botPick){ //dontetlen
        result = "Draw"
    } else if (selected == "rock" && botPick == "scissor" || selected == "scissor" && botPick == "paper" || selected == "paper" && botPick == "rock"){ //user gyoztes esetek
        result = "You are the winner!!!!"
    } else { //vesztes eset
        result = "You lost :("
    }

    for(let i = 0; i<allImg.length; i++){
        
    }

    // a bot kepenek adatai:
    botImg.src = `img/${botPick}.png`
    botImg.alt = botPick
    botImg.title = botPick
    resultPlace.innerHTML = result

}

function reload() {
    window.location.reload();
  }
