let result = document.createElement("p");
result.classList.add("text-center", "my-4")
function check(){
    result.id = "result"
    let phoneNumber = document.getElementById("user-input").value;
    
    const numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 0]
    if(phoneNumber === ""){
        alert("Please provide a phone number")
    }

    let test = "";
    let brackets = "";

    for(let i = 0; i<phoneNumber.length; i++){
        if(numbers.includes(parseInt(phoneNumber[i]))){
            test+=phoneNumber[i];
        } else if (phoneNumber[i] == "(" || phoneNumber[i] == ")"){
            brackets += phoneNumber[i];
            
        }
    }

    console.log(phoneNumber[phoneNumber.length -2]);

    
    if(test.length === 11 && phoneNumber[0] === "1" && !numbers.includes(parseInt(phoneNumber[1])) && (brackets === "()" || brackets === "") ){
        result.innerHTML = `Valid US number: ${phoneNumber}`
    }else if(phoneNumber[0] == "(" && phoneNumber[phoneNumber.length -1] == ")" && brackets === "()"){
        result.innerHTML = `Invalid US number: ${phoneNumber}`
    }else if (test.length == 10 && (brackets === "()" || numbers.includes(parseInt(phoneNumber[0])) ) && (brackets === "()" || brackets === "") && numbers.includes(parseInt(phoneNumber[phoneNumber.length -2]))){
        result.innerHTML = `Valid US number: ${phoneNumber}`
    } else if( brackets === ")" || brackets === "(" ){
        result.innerHTML = `Invalid US number: ${phoneNumber}`
    } else if(!numbers.includes(phoneNumber[phoneNumber.length -2])){
        result.innerHTML = `Invalid US number: ${phoneNumber}`
    } 
    else{
        result.innerHTML = `Invalid US number: ${phoneNumber}`
    }

    document.getElementById("results-div").appendChild(result);
}


document.getElementById("clear-btn").onclick = function clear(){
    document.getElementById("results-div").innerHTML = ""
}