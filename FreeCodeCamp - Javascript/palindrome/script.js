let textInput = document.getElementById("text-input");
const specialCharacter = ["_", ".", ",", "-", "(", ")", ":", "/", ""/"" ]


function check(){
    if(textInput.value == ""){
        alert("Please input a value");
        return
    }

    let originalText = textInput.value.toLowerCase();
    let simpleText = "";
    for(let i = 0; i<originalText.length; i++){
        if(originalText[i] != " " && !specialCharacter.includes(originalText[i])){
            simpleText += originalText[i];
        }
    }

    console.log(simpleText);

    let reverseText = "";

    for(let i = simpleText.length -1; i>=0; i--){
        reverseText += simpleText[i];
    }

    console.log(reverseText);
    const result = document.getElementById("result");

    if(simpleText === reverseText){
        result.innerHTML = `${originalText} is a palindrome`;
    } else{
        result.innerHTML = `${originalText} is not a palindrome`;
    }
}