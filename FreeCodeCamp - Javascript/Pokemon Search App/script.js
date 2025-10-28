const pokemonInput = document.getElementById("search-input") //A kereso input
const statDetails = [ "hp", "attack", "defense", "special-attack", "special-defense", "speed"] //
const baseDetails = ["weight", "height", "id"]
const baseDetailsId = ["weight", "height", "pokemon-id"]

//fo function - gombon ez van rajta
async function searchPokemon(){
    let apiCall = await fetch(`https://pokeapi-proxy.freecodecamp.rocks/api/pokemon/${pokemonInput.value.toLowerCase()}`)
    
    // Error eseteben:
    if (apiCall.status >= 300){
        alert("Pokémon not found")
        return
    }
    
    let apiData = await apiCall.json();
    document.getElementById("types").innerHTML = "" //A tipusok helyet nullazuk
    document.getElementById("sprite").src = apiData.sprites.front_default //kep beallitasa
    document.getElementById("pokemon-name").innerHTML = apiData.name.toUpperCase()
    document.getElementById("typeRow").style.display = ""
    document.getElementById("pokemonTitle").style.display = ""

    // Statok beallitasa:
    for(let i = 0; i<statDetails.length; i++){
        document.getElementById(statDetails[i]).innerHTML = apiData.stats[i].base_stat
    }

    // Alap infok beallitasa:
    for(let i = 0; i < baseDetails.length; i++){
        document.getElementById(baseDetailsId[i]).innerHTML = apiData[baseDetails[i]]
    }

    // Tipus beallitas:
    for(let i = 0; i<apiData.types.length; i++){
        document.getElementById("types").innerHTML += `<span>${apiData.types[i].type.name.toUpperCase()}</span>, `
    }

    document.getElementById("types").innerHTML = document.getElementById("types").innerHTML.slice(0, document.getElementById("types").innerHTML.length-2)
}
