import * as THREE from 'three';
const lbar = document.getElementById('lbar'), ltxt = document.getElementById('ltxt');
let loadResolve; const loadedP = new Promise(r=>loadResolve = r);
function setProgress(p){ p = Math.max(0, Math.min(1, p)); lbar.style.width = (p*100)+'%'; ltxt.textContent = 'Cargando '+Math.round(p*100)+'%'; }
setTimeout(()=>loadResolve(), 25000); // nunca bloquear la página
import {GLTFLoader} from 'three/addons/loaders/GLTFLoader.js';
import {RoomEnvironment} from 'three/addons/environments/RoomEnvironment.js';

const canvas = document.getElementById('bg');
const renderer = new THREE.WebGLRenderer({canvas, antialias:true, alpha:true});
renderer.setPixelRatio(Math.min(devicePixelRatio, 2));
const scene = new THREE.Scene();
scene.fog = new THREE.FogExp2(0x05060a, 0.045);
const camera = new THREE.PerspectiveCamera(50, 1, 0.1, 100);
camera.position.set(0, 0, 9);

// Lights
scene.add(new THREE.AmbientLight(0x404868, 1.2));
const l1 = new THREE.PointLight(0xe0343c, 90, 30); l1.position.set(5, 4, 6); scene.add(l1);
const l2 = new THREE.PointLight(0xf08a3c, 70, 30); l2.position.set(-6, -3, 4); scene.add(l2);
const l3 = new THREE.PointLight(0xf2c14e, 50, 30); l3.position.set(0, 6, -4); scene.add(l3);
const key = new THREE.DirectionalLight(0xffffff, 2.4); key.position.set(4, 6, 5); scene.add(key);
const rim = new THREE.DirectionalLight(0x4cff9a, 1.6); rim.position.set(-6, 2, -5); scene.add(rim);

// Hero object group
const hero = new THREE.Group(); scene.add(hero);

const core = new THREE.Mesh(
  new THREE.IcosahedronGeometry(1.7, 1),
  new THREE.MeshPhysicalMaterial({color:0x1a2040, metalness:.9, roughness:.18, clearcoat:1, clearcoatRoughness:.1, flatShading:true, emissive:0x101a46, emissiveIntensity:.6})
);
hero.add(core);

const wire = new THREE.Mesh(
  new THREE.IcosahedronGeometry(2.05, 1),
  new THREE.MeshBasicMaterial({color:0xe0343c, wireframe:true, transparent:true, opacity:.28})
);
hero.add(wire);

const rings = [];
[[2.8,0xe0343c,.012],[3.3,0xf08a3c,.009],[3.9,0xf2c14e,.006]].forEach(([r,c,t],i)=>{
  const m = new THREE.Mesh(new THREE.TorusGeometry(r, t*2.2, 16, 200),
    new THREE.MeshBasicMaterial({color:c, transparent:true, opacity:.7}));
  m.rotation.set(Math.PI/2.4 + i*.5, i*.7, 0);
  hero.add(m); rings.push(m);
  const orb = new THREE.Mesh(new THREE.SphereGeometry(.09,16,16), new THREE.MeshBasicMaterial({color:c}));
  m.add(orb); orb.userData = {r, speed:.5 + i*.25, ph:i*2};
});


// 3D model (Kawasaki Ninja H2R) replaces the placeholder core
const pmrem = new THREE.PMREMGenerator(renderer);
scene.environment = pmrem.fromScene(new RoomEnvironment(), 0.04).texture;
scene.environmentIntensity = .45;
renderer.toneMapping = THREE.ACESFilmicToneMapping; renderer.toneMappingExposure = 1.15;
const bikeHolder = new THREE.Group(); hero.add(bikeHolder);
const hueU = {value:0};
const loader = new GLTFLoader();
const MODEL_URLS = ['/_blob/c634e8ed46349628120ab51d184f58d6', 'models/moto.glb'], MODEL_BYTES = 7703464;
(function loadBike(i){
loader.load(MODEL_URLS[i], gltf=>{
  const m = gltf.scene, box = new THREE.Box3().setFromObject(m), size = box.getSize(new THREE.Vector3()), c = box.getCenter(new THREE.Vector3());
  const k = 5.6/Math.max(size.x,size.y,size.z);
  m.scale.setScalar(k); m.position.sub(c.multiplyScalar(k));
  m.traverse(o=>{ if(o.isMesh){ o.frustumCulled=false;
    [].concat(o.material).forEach(mt=>{ if(!mt) return;
      mt.envMapIntensity = .55;                       // menos reflejo/brillo lavado
      if(mt.roughness!==undefined) mt.roughness = Math.min(1, mt.roughness*1.15 + .05);
      if('clearcoat' in mt) mt.clearcoat = Math.min(mt.clearcoat, .35);
      if(mt.color){ const hsl={}; mt.color.getHSL(hsl); mt.color.setHSL(hsl.h, Math.min(1, hsl.s*1.5), Math.min(.9, hsl.l*1.1)); } // colores más vivos
      mt.onBeforeCompile = sh=>{ sh.uniforms.uHue = hueU;
        sh.fragmentShader = sh.fragmentShader.replace('#include <common>', `#include <common>
uniform float uHue;
vec3 hueRot(vec3 c,float a){ const mat3 toYIQ=mat3(.299,.596,.211,.587,-.274,-.523,.114,-.322,.312); const mat3 toRGB=mat3(1.,1.,1.,.956,-.272,-1.106,.621,-.647,1.703);
  vec3 y=toYIQ*c; float ca=cos(a),sa=sin(a); y.yz=mat2(ca,-sa,sa,ca)*y.yz; return toRGB*y; }`)
        .replace('#include <map_fragment>', `#include <map_fragment>
float sat_=max(diffuseColor.r,max(diffuseColor.g,diffuseColor.b))-min(diffuseColor.r,min(diffuseColor.g,diffuseColor.b));
diffuseColor.rgb=mix(diffuseColor.rgb,clamp(hueRot(diffuseColor.rgb,uHue),0.,1.),smoothstep(.1,.28,sat_));`); };
      mt.customProgramCacheKey = ()=>'hue';
      mt.needsUpdate = true; }); } });
  bikeHolder.add(m); bikeHolder.rotation.y = -0.6;
  core.visible = false; wire.visible = false; bikeHolder.userData.ready = true; setProgress(1); setTimeout(loadResolve, 350);
}, e=>setProgress(e.loaded/(e.total||MODEL_BYTES)), err=>{ if(i+1<MODEL_URLS.length) loadBike(i+1); else { console.warn('No se pudo cargar la moto', err); loadResolve(); } });
})(0);

// Particles
const N = 1800, pos = new Float32Array(N*3), col = new Float32Array(N*3);
const pal = [new THREE.Color(0xe0343c), new THREE.Color(0xf08a3c), new THREE.Color(0xf2c14e)];
for(let i=0;i<N;i++){
  const r = 6 + Math.random()*22, th = Math.random()*Math.PI*2, ph = Math.acos(2*Math.random()-1);
  pos.set([r*Math.sin(ph)*Math.cos(th), r*Math.sin(ph)*Math.sin(th)*.7, r*Math.cos(ph)-4], i*3);
  const c = pal[i%3]; col.set([c.r,c.g,c.b], i*3);
}
const pg = new THREE.BufferGeometry();
pg.setAttribute('position', new THREE.BufferAttribute(pos,3));
pg.setAttribute('color', new THREE.BufferAttribute(col,3));
const stars = new THREE.Points(pg, new THREE.PointsMaterial({size:.05, vertexColors:true, transparent:true, opacity:.85, depthWrite:false, blending:THREE.AdditiveBlending}));
scene.add(stars);

// Floating shards
const shards = [];
const sg = new THREE.OctahedronGeometry(.22);
for(let i=0;i<14;i++){
  const m = new THREE.Mesh(sg, new THREE.MeshPhysicalMaterial({color:pal[i%3], metalness:.8, roughness:.2, emissive:pal[i%3], emissiveIntensity:.25, flatShading:true}));
  const a = Math.random()*Math.PI*2, d = 4.5+Math.random()*3;
  m.position.set(Math.abs(Math.cos(a))*d+1.5, (Math.random()-.5)*6, Math.sin(a)*d*.5-1);
  m.userData = {s:.3+Math.random()*.6, o:Math.random()*10};
  scene.add(m); shards.push(m);
}

// Layout: object sits right on desktop, center-behind on mobile
function resize(){
  const w = innerWidth, h = innerHeight;
  renderer.setPixelRatio(Math.min(devicePixelRatio, w<800 ? 1.5 : 2));
  renderer.setSize(w,h,false); camera.aspect = w/h; camera.updateProjectionMatrix();
  const wide = w > 900;
  hero.position.set(wide ? 3.1 : 0, wide ? 0 : -2.6, 0);
  hero.scale.setScalar(wide ? 1 : .62);
}
addEventListener('resize', resize); resize();

// Interaction
const mouse = {x:0,y:0,tx:0,ty:0}; let drag = false, dragX = 0, spin = 0, spinV = 0;
addEventListener('pointermove', e=>{
  mouse.tx = e.clientX/innerWidth*2-1; mouse.ty = e.clientY/innerHeight*2-1;
  if(drag){ spinV = (e.clientX-dragX)*.01; dragX = e.clientX; }
});
addEventListener('pointerdown', e=>{ if(!e.target.closest('a,button,.card,nav')){ drag=true; dragX=e.clientX; }});
addEventListener('pointerup', ()=>drag=false);
let scrollY = 0; addEventListener('scroll', ()=> scrollY = window.scrollY/innerHeight, {passive:true});

const reduce = matchMedia('(prefers-reduced-motion: reduce)').matches;
// ===== Interactive 3D world background =====
const wc = document.getElementById('world');
const wr = new THREE.WebGLRenderer({canvas:wc, antialias:true});
wr.setPixelRatio(Math.min(devicePixelRatio, 1.75));
wr.toneMapping = THREE.ACESFilmicToneMapping; wr.toneMappingExposure = .9;
const ws = new THREE.Scene(); ws.background = new THREE.Color(0x2a1a14);
ws.environment = new THREE.PMREMGenerator(wr).fromScene(new RoomEnvironment(), 0.04).texture;
const wcam = new THREE.PerspectiveCamera(55, 1, .1, 400);
const W = {az:.6, el:.16, dist:19, tdist:19, target:new THREE.Vector3(0,3,0), ready:false};
const USE_WORLD = false; // true = fondo 3D del complejo japonés (models/world.glb)
const photoFg = document.getElementById('photofg'), photoBlur = document.querySelector('#photo .blur'); const P = {x:0};
if(USE_WORLD) wc.style.display='block';
const wl = new GLTFLoader(), WORLD_URLS = ['/_blob/c027e280779e1cf2f8b847e68fa5dc46', 'models/world.glb'];
(function loadWorld(i){
  if(!USE_WORLD) return;
  wl.load(WORLD_URLS[i], g=>{ ws.add(g.scene); W.ready = true; document.body.classList.add('world-on'); },
    undefined, err=>{ if(i+1<WORLD_URLS.length) loadWorld(i+1); else console.warn('No se pudo cargar el mundo 3D', err); });
})(0);
function resizeWorld(){ wr.setSize(innerWidth, innerHeight, false); wcam.aspect = innerWidth/innerHeight; wcam.updateProjectionMatrix(); }
addEventListener('resize', resizeWorld); resizeWorld();
addEventListener('pointermove', e=>{ if(drag){ P.x = Math.max(-220, Math.min(220, P.x + e.movementX*.6)); } });
addEventListener('pointermove', e=>{ if(drag){ W.az -= e.movementX*.006; W.el = Math.min(.9, Math.max(-.05, W.el + e.movementY*.004)); } });
const ZMIN = 2.5, ZMAX = 34, zoomBy = f => { W.tdist = Math.min(ZMAX, Math.max(ZMIN, W.tdist*f)); };
addEventListener('wheel', e=>{ if(scrollY<.3 || e.ctrlKey) zoomBy(Math.exp(e.deltaY*.0015)); }, {passive:true});
document.getElementById('zin').onclick = ()=>zoomBy(.7);
document.getElementById('zout').onclick = ()=>zoomBy(1/.7);
addEventListener('keydown', e=>{ if(e.key==='+'||e.key==='=') zoomBy(.8); if(e.key==='-') zoomBy(1.25); });
// pinch to zoom (touch)
const tp = new Map(); let pd = 0;
addEventListener('pointerdown', e=>{ if(e.pointerType==='touch') tp.set(e.pointerId, e); });
addEventListener('pointermove', e=>{
  if(e.pointerType!=='touch' || !tp.has(e.pointerId)) return; tp.set(e.pointerId, e);
  if(tp.size===2){ const [a,b] = [...tp.values()], d = Math.hypot(a.clientX-b.clientX, a.clientY-b.clientY); if(pd) zoomBy(pd/d); pd = d; }
});
const tpEnd = e=>{ tp.delete(e.pointerId); pd = 0; };
addEventListener('pointerup', tpEnd); addEventListener('pointercancel', tpEnd);
const veil2 = document.getElementById('veil2');
function worldFrame(t){
  if(!USE_WORLD){
    W.dist += (W.tdist - W.dist)*.12;
    const z = Math.min(2.6, Math.max(.9, Math.pow(19/W.dist, .6)));
    photoFg.style.transform = `translate(${P.x + mouse.x*-22}px, ${mouse.y*-14 - scrollY*40}px) scale(${z + Math.sin(performance.now()/6000)*.012})`;
    veil2.style.opacity = Math.min(.82, .1 + scrollY*.45);
    const kk = Math.min(1, scrollY/2); veil2.style.background = `rgb(${Math.round(5+34*kk)},6,${Math.round(10-3*kk)})`;
    photoBlur.style.transform = `translateY(${-scrollY*70}px) scale(${1.1 + scrollY*.05})`;
    return;
  }
  if(!W.ready) return;
  W.dist += (W.tdist - W.dist)*.12;
  if(!drag && !reduce) W.az += .0007;
  const az = W.az + mouse.x*.18, el = W.el - mouse.y*.06 + scrollY*.12, d = W.dist + scrollY*3*Math.min(1, W.dist/12);
  wcam.position.set(W.target.x + d*Math.sin(az)*Math.cos(el), W.target.y + d*Math.sin(el) + 1.5, W.target.z + d*Math.cos(az)*Math.cos(el));
  wcam.lookAt(W.target.x, W.target.y - scrollY*1.2, W.target.z);
  wr.render(ws, wcam);
  veil2.style.opacity = Math.min(.82, .12 + scrollY*.45);
}



// ===== Toast =====
const toastEl = document.getElementById('toast'); let toastT;
function toast(msg){ toastEl.textContent = msg; toastEl.classList.add('show'); clearTimeout(toastT); toastT = setTimeout(()=>toastEl.classList.remove('show'), 2200); }

// ===== Copy links =====
document.querySelectorAll('[data-copy]').forEach(b=>b.addEventListener('click', async ()=>{
  const url = b.dataset.copy;
  try{ await navigator.clipboard.writeText(url); toast('Enlace copiado ✓'); }
  catch(_){
    try{ const ta = document.createElement('textarea'); ta.value = url; ta.style.position='fixed'; ta.style.opacity='0'; document.body.appendChild(ta); ta.select(); const ok = document.execCommand('copy'); ta.remove(); toast(ok ? 'Enlace copiado ✓' : url); }
    catch(__){ toast(url); }
  }
}));

// ===== Sound (Web Audio, synthesized — off by default) =====
const sndBtn = document.getElementById('snd'); let actx, master, soundOn = false, ambient;
function noiseBuf(ctx, secs){ const b = ctx.createBuffer(1, ctx.sampleRate*secs, ctx.sampleRate), d = b.getChannelData(0); for(let i=0;i<d.length;i++) d[i] = Math.random()*2-1; return b; }
function startAmbient(){
  const src = actx.createBufferSource(); src.buffer = noiseBuf(actx, 4); src.loop = true;
  const lp = actx.createBiquadFilter(); lp.type='lowpass'; lp.frequency.value = 420;
  const lfo = actx.createOscillator(), lg = actx.createGain(); lfo.frequency.value = .08; lg.gain.value = 220; lfo.connect(lg); lg.connect(lp.frequency); lfo.start();
  const ng = actx.createGain(); ng.gain.value = .22; src.connect(lp); lp.connect(ng); ng.connect(master); src.start();
  const d1 = actx.createOscillator(), d2 = actx.createOscillator(), dg = actx.createGain(); d1.frequency.value = 55; d2.frequency.value = 82.6; d2.detune.value = 6; dg.gain.value = .10;
  d1.connect(dg); d2.connect(dg); dg.connect(master); d1.start(); d2.start();
  ambient = [src, lfo, d1, d2];
}
function stopAmbient(){ (ambient||[]).forEach(n=>{ try{ n.stop(); }catch(_){} }); ambient = null; }
function slashSound(){
  if(!soundOn || !actx) return;
  const t = actx.currentTime, src = actx.createBufferSource(); src.buffer = noiseBuf(actx, .4);
  const bp = actx.createBiquadFilter(); bp.type='bandpass'; bp.Q.value = 1.4; bp.frequency.setValueAtTime(700, t); bp.frequency.exponentialRampToValueAtTime(7000, t+.16);
  const g = actx.createGain(); g.gain.setValueAtTime(0,t); g.gain.linearRampToValueAtTime(.7,t+.03); g.gain.exponentialRampToValueAtTime(.001,t+.3);
  src.connect(bp); bp.connect(g); g.connect(master); src.start(t); src.stop(t+.35);
  const o = actx.createOscillator(), og = actx.createGain(); o.type='sine'; o.frequency.value = 2100; og.gain.setValueAtTime(.0001,t+.08); og.gain.linearRampToValueAtTime(.12,t+.1); og.gain.exponentialRampToValueAtTime(.0001,t+.9);
  o.connect(og); og.connect(master); o.start(t+.08); o.stop(t+1);
}
sndBtn.addEventListener('click', ()=>{
  try{
    if(!actx){ actx = new (window.AudioContext||window.webkitAudioContext)(); master = actx.createGain(); master.gain.value = .5; master.connect(actx.destination); }
    soundOn = !soundOn;
    if(soundOn){ actx.resume(); startAmbient(); slashSound(); } else { stopAmbient(); }
    sndBtn.classList.toggle('on', soundOn); sndBtn.setAttribute('aria-pressed', soundOn);
    sndBtn.textContent = soundOn ? '🔊 Sonido: encendido' : '🔇 Sonido: apagado';
  }catch(err){ toast('Tu navegador no permite sonido aquí'); }
});
document.addEventListener('click', e=>{ if(e.target.closest('.btn,.channel,.gbtn,.fab,.cnav button')) slashSound(); }, true);

// ===== Click on the bike: change its color =====
const ray = new THREE.Raycaster(), ndc = new THREE.Vector2();
const HUES = [0, -2.094, -1.57, 1.745, 2.79], HUE_NAMES = ['Verde original','Rojo','Naranja','Azul','Morado']; let hueIdx = 0, hueTarget = 0, bump = 0, downXY = null;
addEventListener('pointerdown', e=>{ downXY = [e.clientX, e.clientY]; });
addEventListener('pointerup', e=>{
  if(!downXY || !bikeHolder.userData.ready) return;
  const moved = Math.hypot(e.clientX-downXY[0], e.clientY-downXY[1]); downXY = null;
  if(moved > 6 || e.target.closest('a,button,.card,.channel,nav,.frame')) return;
  ndc.set(e.clientX/innerWidth*2-1, -(e.clientY/innerHeight)*2+1); ray.setFromCamera(ndc, camera);
  if(ray.intersectObject(bikeHolder, true).length){
    hueIdx = (hueIdx+1) % HUES.length; hueTarget = HUES[hueIdx]; bump = 1; toast('Color: '+HUE_NAMES[hueIdx]); slashSound();
  }
});

// ===== Magnetic buttons (fine pointers only) =====
const magEls = [...document.querySelectorAll('.mag')], magState = new Map();
const fine = matchMedia('(pointer:fine)').matches; let hasPointer = false;
addEventListener('pointermove', ()=>{ hasPointer = true; }, {once:true});
function magStep(){
  const cx = (mouse.tx+1)/2*innerWidth, cy = (mouse.ty+1)/2*innerHeight;
  magEls.forEach(el=>{
    const st = magState.get(el) || {x:0,y:0}; magState.set(el, st);
    const r = el.getBoundingClientRect(), mx = r.left + r.width/2 - st.x, my = r.top + r.height/2 - st.y;
    const dx = cx-mx, dy = cy-my, d = Math.hypot(dx,dy), reach = Math.max(r.width,r.height)/2 + 70;
    const tx = d < reach ? Math.max(-10, Math.min(10, dx*.28)) : 0, ty = d < reach ? Math.max(-10, Math.min(10, dy*.28)) : 0;
    st.x += (tx-st.x)*.18; st.y += (ty-st.y)*.18;
    el.style.translate = (Math.abs(st.x)+Math.abs(st.y) < .05) ? '' : `${st.x.toFixed(2)}px ${st.y.toFixed(2)}px`;
  });
}

// ===== Falling petals / embers =====
const PN = innerWidth < 800 ? 45 : 110;
const petalTex = (()=>{ const c = document.createElement('canvas'); c.width = c.height = 64; const g = c.getContext('2d');
  g.translate(32,32); g.rotate(-.6); const gr = g.createRadialGradient(0,0,2,0,0,26); gr.addColorStop(0,'#fff'); gr.addColorStop(.6,'#ffd0d4'); gr.addColorStop(1,'rgba(255,255,255,0)');
  g.fillStyle = gr; g.beginPath(); g.ellipse(0,0,24,12,0,0,Math.PI*2); g.fill(); return new THREE.CanvasTexture(c); })();
const pPos = new Float32Array(PN*3), pCol = new Float32Array(PN*3), pVel = [];
const pPal = [new THREE.Color(0xff4d5a), new THREE.Color(0xff9a52), new THREE.Color(0xffd36b), new THREE.Color(0xffb3bd)];
for(let i=0;i<PN;i++){
  pPos.set([(Math.random()-.5)*26, (Math.random()-.5)*16, Math.random()*8-3], i*3);
  const c = pPal[i%pPal.length]; pCol.set([c.r,c.g,c.b], i*3);
  pVel.push({v:.35+Math.random()*.7, ph:Math.random()*6.28, sw:.3+Math.random()*.9});
}
const pGeo = new THREE.BufferGeometry(); pGeo.setAttribute('position', new THREE.BufferAttribute(pPos,3)); pGeo.setAttribute('color', new THREE.BufferAttribute(pCol,3));
const petals = new THREE.Points(pGeo, new THREE.PointsMaterial({size:.34, map:petalTex, vertexColors:true, transparent:true, opacity:.9, depthWrite:false, blending:THREE.AdditiveBlending}));
scene.add(petals);
let lastT = performance.now();
function extrasFrame(){
  const now = performance.now(), dt = Math.min(.05, (now-lastT)/1000); lastT = now;
  for(let i=0;i<PN;i++){
    const v = pVel[i]; pPos[i*3+1] -= v.v*dt; pPos[i*3] += Math.sin(now/1000*v.sw + v.ph)*.006 - .002;
    if(pPos[i*3+1] < -8){ pPos[i*3+1] = 8; pPos[i*3] = (Math.random()-.5)*26; }
  }
  pGeo.attributes.position.needsUpdate = true;
  hueU.value += (hueTarget - hueU.value)*.08;
  if(bump > .001){ bump *= .9; bikeHolder.scale.setScalar(1 + bump*.06); } else bikeHolder.scale.setScalar(1);
  if(fine && !reduce && hasPointer) magStep();
}

const clock = new THREE.Clock();
function tick(){
  const t = clock.getElapsedTime();
  mouse.x += (mouse.tx-mouse.x)*.05; mouse.y += (mouse.ty-mouse.y)*.05;
  spin += spinV; spinV *= .94;
  if(bikeHolder.userData.ready) bikeHolder.rotation.y = -0.6 + t*.35 + spin;
  core.rotation.y = t*.25 + spin; core.rotation.x = t*.12;
  wire.rotation.y = -t*.18 + spin; wire.rotation.z = t*.1;
  const pulse = 1 + Math.sin(t*1.6)*.025; core.scale.setScalar(pulse);
  rings.forEach((r,i)=>{
    r.rotation.z = t*(.15+i*.08)*(i%2?-1:1) + spin*.5;
    const o = r.children[0], u = o.userData, a = t*u.speed + u.ph;
    o.position.set(Math.cos(a)*u.r, Math.sin(a)*u.r, 0);
  });
  shards.forEach(s=>{ const u=s.userData; s.rotation.x=t*u.s; s.rotation.y=t*u.s*.7; s.position.y += Math.sin(t*u.s+u.o)*.002; });
  stars.rotation.y = t*.012 + mouse.x*.1; stars.rotation.x = mouse.y*.05;
  hero.rotation.y += ((mouse.x*.35) - hero.rotation.y*.0)*.0 ; // keep stable base
  hero.rotation.x = mouse.y*.25; hero.rotation.y = mouse.x*.4;
  camera.position.x = mouse.x*.6; camera.position.y = -mouse.y*.4 - scrollY*1.2;
  camera.position.z = 9 + scrollY*1.5; camera.lookAt(0, -scrollY*1.2, 0);
  worldFrame(t); extrasFrame();
  renderer.render(scene, camera);
  if(!reduce) requestAnimationFrame(tick);
}
tick();


// ===== Typewriter text animation =====
const caret = document.createElement('span'); caret.className = 'caret';
function prepType(el){
  if(el._chars) return el._chars;
  const chars = [];
  const walker = document.createTreeWalker(el, NodeFilter.SHOW_TEXT), nodes = [];
  while(walker.nextNode()) nodes.push(walker.currentNode);
  nodes.forEach(n=>{
    const frag = document.createDocumentFragment();
    n.textContent.split(/(\s+)/).forEach(part=>{
      if(!part) return;
      if(/^\s+$/.test(part)){ frag.appendChild(document.createTextNode(part)); return; }
      const w = document.createElement('span'); w.className = 'tw';
      [...part].forEach(ch=>{ const c = document.createElement('span'); c.className = 'tc'; c.textContent = ch; w.appendChild(c); chars.push(c); });
      frag.appendChild(w);
    });
    n.replaceWith(frag);
  });
  el._chars = chars; return chars;
}
function typeIn(el, ms, done){
  const chars = prepType(el);
  if(reduce){ chars.forEach(c=>c.classList.add('on')); done&&done(); return; }
  let i = 0;
  const t0 = performance.now();
  (function step(now){
    const n = Math.min(chars.length, Math.floor((now - t0)/ms));
    while(i < n){ chars[i++].classList.add('on'); }
    if(i > 0 && i < chars.length) chars[i-1].after(caret);
    if(i < chars.length) requestAnimationFrame(step);
    else { chars[chars.length-1]?.after(caret); setTimeout(()=>{ if(caret.previousSibling===chars[chars.length-1] || caret.parentNode===chars[chars.length-1]?.parentNode) caret.remove(); }, 900); done&&done(); }
  })(t0);
}
let countersStarted = false;
function runCounters(){
  if(countersStarted) return; countersStarted = true;
  document.querySelectorAll('[data-n]').forEach(el=>{
    const target = +el.dataset.n, d = +el.dataset.d, t0 = performance.now();
    (function step(now){ const p = Math.min((now-t0)/1600,1), e = 1-Math.pow(1-p,3);
      el.textContent = (target*e).toFixed(d); if(p<1) requestAnimationFrame(step); })(t0);
  });
}
// Hero: tag -> title -> lead -> buttons & stats
const hTag = document.querySelector('.hero .tag'), hH1 = document.querySelector('.hero h1'), hLead = document.querySelector('.hero .lead');
[hTag, hH1, hLead].forEach(prepType);
const heroSeq = ()=> typeIn(hTag, 28, ()=> setTimeout(()=> typeIn(hH1, 45, ()=> setTimeout(()=> typeIn(hLead, 14, ()=>{
  document.querySelectorAll('.hero .cta,.hero .stats').forEach(e=>e.classList.add('show')); runCounters();
}), 150)), 120));
loadedP.then(()=>{ document.getElementById('loader').classList.add('done'); document.body.classList.remove('loading'); setTimeout(heroSeq, 450); });

// Scroll reveal (+ typing for titles)
const typed = new Map([['H2',30],['.eyebrow',34],['.sub',11]]);
document.querySelectorAll('section h2, section .eyebrow, section .sub').forEach(prepType);
const io = new IntersectionObserver(es=>es.forEach(e=>{ if(e.isIntersecting){
  const t = e.target; t.classList.add('in'); io.unobserve(t);
  if(t._chars){ const ms = t.tagName==='H2' ? 30 : t.classList.contains('eyebrow') ? 34 : 11; setTimeout(()=>typeIn(t, ms), 150); }
} }), {threshold:.2});
document.querySelectorAll('.reveal').forEach((el,i)=>{ el.style.transitionDelay = (el.dataset.delay!==undefined ? el.dataset.delay : (i%3)*90)+'ms'; io.observe(el); });
// Section texts that are not .reveal-wrapped also get observed via their own class
if(reduce) runCounters();

// 3D tilt on cards
document.querySelectorAll('.card,a.channel').forEach(c=>{
  c.addEventListener('pointermove', e=>{
    const r = c.getBoundingClientRect(), x = (e.clientX-r.left)/r.width-.5, y = (e.clientY-r.top)/r.height-.5;
    c.style.transform = `perspective(700px) rotateY(${x*12}deg) rotateX(${-y*12}deg) translateZ(8px)`;
  });
  c.addEventListener('pointerleave', ()=> c.style.transform = '');
});

// Carousel
(function(){
  const car=document.getElementById('carousel'); if(!car) return;
  const fr=[...car.querySelectorAll('.frame')], dots=document.getElementById('cdots'); let cur=0, timer;
  fr.forEach((_,i)=>{const d=document.createElement('i'); d.onclick=()=>go(i); dots.appendChild(d);});
  function layout(){
    const n=fr.length;
    fr.forEach((f,i)=>{
      let o=((i-cur+n+Math.floor(n/2))%n)-Math.floor(n/2); // -1,0,1
      const a=o===0;
      f.classList.toggle('active',a);
      f.style.transform=`translateX(calc(-50% + ${o*58}%)) translateZ(${a?0:-260}px) rotateY(${o*-38}deg) scale(${a?1:.86})`;
      f.style.opacity=a?1:.55; f.style.filter=a?'none':'blur(1.5px) brightness(.7)'; f.style.zIndex=a?3:1;
    });
    [...dots.children].forEach((d,i)=>d.classList.toggle('on',i===cur));
  }
  function go(i){cur=(i+fr.length)%fr.length; layout(); restart();}
  function restart(){clearInterval(timer); if(!reduce) timer=setInterval(()=>go(cur+1),3800);}
  fr.forEach((f,i)=>f.addEventListener('click',()=>{ if(i!==cur) go(i); }));
  document.getElementById('cprev').onclick=()=>go(cur-1);
  document.getElementById('cnext').onclick=()=>go(cur+1);
  car.addEventListener('mouseenter',()=>clearInterval(timer)); car.addEventListener('mouseleave',restart);
  let sx=null; car.addEventListener('pointerdown',e=>sx=e.clientX);
  car.addEventListener('pointerup',e=>{ if(sx!==null&&Math.abs(e.clientX-sx)>40) go(cur+(e.clientX<sx?1:-1)); sx=null; });
  addEventListener('keydown',e=>{ if(e.key==='ArrowRight') go(cur+1); if(e.key==='ArrowLeft') go(cur-1); });
  layout(); restart();
})();
