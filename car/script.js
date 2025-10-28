//dodge árnyek
function dodge_ravitel() {
  document.getElementById("dodge1").style.boxShadow = "10px 10px 5px grey";
}

function dodge_elvitel() {
  document.getElementById("dodge1").style.boxShadow = "";
}

//Audi-R8 árnyék
function audi_ravitel() {
  document.getElementById("audi1").style.boxShadow = "10px 10px 5px grey";
}

function audi_elvitel() {
  document.getElementById("audi1").style.boxShadow = "";
}

//Nissan R34 gt r
function nissan_ravitel() {
  document.getElementById("nissan1").style.boxShadow = "10px 10px 5px grey";
}

function nissan_elvitel() {
  document.getElementById("nissan1").style.boxShadow = "";
}

const el = document.getElementById('select');
const elso_generacio = document.getElementById('elso_gen');
const masodik_generacio = document.getElementById('masod_gen');
const harmadik_generacio = document.getElementById('harmad_gen');
const alap = document.getElementById('alap');

el.addEventListener('change', function handleChange(event) {
  if (event.target.value === 'elso') {
    elso_generacio.style.display = '';
    masodik_generacio.style.display = 'none';
    harmadik_generacio.style.dispay = 'none';
  }
});

el.addEventListener('change', function handleChange(event) {
  if (event.target.value === 'masodik') {
    masodik_generacio.style.display = '';
    elso_generacio.style.display = 'none';
    harmadik_generacio.style.display = 'none';
  }
});

el.addEventListener('change', function handleChange(event) {
  if (event.target.value === 'harmadik') {
    harmadik_generacio.style.display = '';
    masodik_generacio.style.display = 'none';
    elso_generacio.style.display = 'none';
  }
});

el.addEventListener('change', function handleChange(event) {
  if (event.target.value === 'alap') {
    harmadik_generacio.style.display = 'none';
    elso_generacio.style.display = 'none';
    masodik_generacio.style.display = 'none';
  }
});