var items = Array.prototype.slice.call(document.querySelectorAll('.item'));
var info = document.getElementById('info');
var idx = 0;
function focusItem(i){ idx = Math.max(0, Math.min(items.length-1, i)); items[idx].focus(); }
document.addEventListener('keydown', function(e){
  switch(e.keyCode){
    case 37: focusItem(idx-1); break;          // izquierda
    case 39: focusItem(idx+1); break;          // derecha
    case 13: info.textContent = 'Abriste: ' + items[idx].dataset.action; break; // OK
    case 461: case 10009: if (window.webOS && webOS.platformBack) webOS.platformBack(); break; // Atrás
  }
});
function tick(){ document.getElementById('clock').textContent = new Date().toLocaleTimeString('es'); }
setInterval(tick, 1000); tick(); focusItem(0);
