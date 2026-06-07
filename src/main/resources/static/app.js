async function guardar(){

let paciente={

nombre:
document.getElementById("nombre").value,

edad:
document.getElementById("edad").value,

correo:
document.getElementById("correo").value,

telefono:
document.getElementById("telefono").value

};

await fetch("/api/pacientes",{

method:"POST",

headers:{

"Content-Type":
"application/json"

},

body:
JSON.stringify(paciente)

});

listar();

}

async function listar(){

let r=
await fetch(
"/api/pacientes"
);

let datos=
await r.json();

let html="";

datos.forEach(p=>{

html+=`

<div class='card'>

<h3>${p.nombre}</h3>

<p>${p.edad}</p>

<p>${p.correo}</p>

<p>${p.telefono}</p>

</div>

`;

});

document.getElementById(
"resultado"
).innerHTML=html;

}