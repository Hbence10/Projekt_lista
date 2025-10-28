const spells : string[] = ["rock", "paper", "scissor"]
const botImg : HTMLImageElement = document.getElementById("botPick") as HTMLImageElement
const resultPlace : HTMLTitleElement = document.getElementById("result") as HTMLTitleElement
const allImg : HTMLCollectionOf<HTMLImageElement> = document.getElementsByTagName("img")
let result = ""

function game(selected : string){
    let botPick : string = spells[Math.round(Math.floor(Math.random() * 3))] //bot valasztasa
    
    if(selected == botPick){ //dontetlen
        result = "Draw"
    } else if (selected == "rock" && botPick == "scissor" || selected == "scissor" && botPick == "paper" || selected == "paper" && botPick == "rock"){ //user gyoztes esetek
        result = "You are the winner!!!!"
    } else { //user vesztes eset
        result = "You lost :("
    }

    // Beallitjuk, hogy ne lehessen a tobbi kepet megnyomni
    for(let i : number = 0; i<allImg.length; i++){
        if (allImg[i].alt != spells[spells.indexOf(selected)] && allImg[i].alt != ""){
            allImg[i].classList.add("unselected")
        }
    }

    // lathatova tesszuk a vs feliratot es az ujraindito gombot:
    (document.getElementById("vsText") as HTMLTitleElement).style.display = "";
    (document.getElementById("reloadButton") as HTMLTitleElement).style.display = "";

    // a bot kepenek adatai:
    botImg.src = `img/${botPick}.png`
    botImg.alt = botPick
    botImg.title = botPick
    resultPlace.innerHTML = result

}

// ujraindito fuggveny
function reload() {
    window.location.reload();
}

