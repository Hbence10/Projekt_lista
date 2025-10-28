let price = parseFloat(19.5);
let cid = [["PENNY", 0.01], ["NICKEL", 0], ["DIME", 0], ["QUARTER", 0], ["ONE", 0], ["FIVE", 0], ["TEN", 0], ["TWENTY", 0], ["ONE HUNDRED", 0]]



let result = document.getElementById("change-due");


function check(){
    const objectByPriceAndName = {0.01: "PENNY", 0.05: "NICKEL" , 0.1: "DIME", 0.25: "QUARTER", 1: "ONE", 5: "FIVE", 10: "TEN", 20: "TWENTY", 100: "ONE HUNDRED"}

    let totalMoney = 0;

    for(let i = 0; i<cid.length; i++){
        cid[i][1] = parseFloat(cid[i][1])
        totalMoney += cid[i][1]
    }

    totalMoney = Math.floor(totalMoney*100)/100;
    let cash = parseFloat(document.getElementById("cash").value)
    if(price === cash){
        result.innerHTML = "No change due - customer paid with exact cash";
        return
    }else if(price>cash){
        alert("Customer does not have enough money to purchase the item")
        return
    } 

    const objectForIndex = {"PENNY": 0, "NICKEL": 1, "DIME": 2, "QUARTER": 3, "ONE": 4, "FIVE": 5, "TEN": 6, "TWENTY": 7, "ONE HUNDRED": 8}

    const objectForWriting = {100: 0, 20: 0, 10: 0, 5: 0, 1: 0, 0.25: 0, 0.1: 0, 0.05: 0, 0.01: 0}
    const moneysValue = [0.01, 0.05, 0.1, 0.25, 1, 5, 10, 20, 100];
    let remainingMoney = []
    let nameOfMoney = []

    for(let i = 0; i<cid.length; i++){
        remainingMoney.push(cid[i][1])
        nameOfMoney.push(cid[i][0])
    }

    let change = Math.round((cash - price)*100)/100;
  
    let statustext = "Status: OPEN"
    
    console.log("asd: ",totalMoney + change);

    if(totalMoney == change){
        statustext = "Status: CLOSED"
    } 

    if(parseFloat(totalMoney)<parseFloat(change)){
        result.innerHTML = "Status: INSUFFICIENT_FUNDS"
        return
    }
    
        do {
            let lesserList = []
            for(let i = 0; i<moneysValue.length; i++){
                if(moneysValue[i]<=change && cid[i][1] >0){
                    lesserList.push(moneysValue[i])
                }
            }

            if(Math.max(...lesserList) === -Infinity){
                break;
            }
           
            objectForWriting[Math.max(...lesserList)] += (Math.round(Math.max(...lesserList) * 100) / 100)
            
    
            try {
                cid[objectForIndex[objectByPriceAndName[Math.max(...lesserList)]]][1] -= Math.max(...lesserList)
            } catch (error) {
                break;
            }
    
            change = Math.round((change-Math.max(...lesserList))*100)/100
            totalMoney = Math.round((totalMoney - Math.max(...lesserList)) * 100)/100
            console.log(totalMoney);
            } while (change != 0);
    
    const listForOrder = []

    for(const i in objectForWriting){
        if(objectForWriting[i]>0){
            listForOrder.push(parseFloat(i));
        }
    }

    listForOrder.sort(function(a,b){return a-b})
    
    listForOrder.push(statustext)
    
    let text = "";
    for(let i = listForOrder.length-1; i>=0; i--){
        if(i==listForOrder.length-1){
            text+=listForOrder[i]
        }else{
            console.log(`${objectByPriceAndName[listForOrder[i]]}: $${Math.floor(objectForWriting[listForOrder[i]] *100)/100}`);
        text += ` ${objectByPriceAndName[listForOrder[i]]}: $${Math.floor(objectForWriting[listForOrder[i]] *100)/100} `
        }
        
        result.innerHTML = text
       
    }
    
}