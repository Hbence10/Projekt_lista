const numberPairs = {1000: "M", 900: "CM", 500: "D", 400: "CD", 100: "C", 90: "XC", 50: "L", 40: "XL", 10: "X", 9: "IX", 5: "V", 4: "IV", 1: "I"} //Az alapszamok romai szamainak az erteke
const baseNumbers = [1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000] //Azok az alapszamok amelyeknek van alap romai szam ertekuk
const numberInput = document.getElementById("number") //Az alap input
const output = document.getElementById("output") //Az output helye

// Alap function:
function convert(){
    document.getElementById("outputRow").style.display = ""
    if (checkInput()){
        return
    }

    let choosedNumber = parseInt(numberInput.value) //Az atvaltando szam
    let romanNumber = "" //Az atalakitott szam

    if(baseNumbers.includes(choosedNumber)){ //Ha egy olyan szamot ker a user ami egy alapszam
        romanNumber += numberPairs[choosedNumber];
    } else {
        while(choosedNumber != 0){
            if(choosedNumber === 1){
                romanNumber += numberPairs[1]
                break;
            }
            
            const lesserNumbers = baseNumbers.filter(element => element < choosedNumber)

            romanNumber += numberPairs[lesserNumbers[lesserNumbers.length - 1]]
            choosedNumber -= lesserNumbers[lesserNumbers.length - 1]

            if(baseNumbers.includes(choosedNumber)){
                romanNumber += numberPairs[choosedNumber]
                break
            }
        }
    }

    output.innerHTML = romanNumber
}

// Input ellenorzo function
function checkInput(){
    if(numberInput.value == ""){
        output.innerHTML = "Please enter a valid number"       
        return true
    } else if (numberInput.value < 0){
        output.innerHTML = "Please enter a number greater than or equal to 1"
        return true
    } else if (numberInput.value >= 4000){
        output.innerHTML = "Please enter a number less than or equal to 3999"
        return true
    }

    return false
}

/* 
    Logika:
        Van egy adott szam, a szambol kivonjuk a nala kisebb legnagyobb olyan szamot, amelynek van alap romai szam alakja, ilyen pl az 5
        Ezt addig csinaljuk mig a szam nem lesz egyenlo eggyel/ameddig a szam nem lesz egyenlo egy alap romai szammal
*/