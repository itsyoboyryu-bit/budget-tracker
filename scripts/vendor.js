// Kinokopya ang OCR files (Tesseract) sa www/vendor para gumana ang auto-read OFFLINE.
const fs=require('fs'),path=require('path');
const out='www/vendor',nm=p=>path.join('node_modules',p),list=[];
fs.mkdirSync(out+'/core',{recursive:true});fs.mkdirSync(out+'/lang',{recursive:true});
for(const f of ['tesseract.min.js','worker.min.js']){fs.copyFileSync(nm('tesseract.js/dist/'+f),out+'/'+f);list.push('vendor/'+f)}
for(const f of fs.readdirSync(nm('tesseract.js-core')))if(/\.(js|wasm)$/.test(f)){fs.copyFileSync(nm('tesseract.js-core/'+f),out+'/core/'+f);list.push('vendor/core/'+f)}
const find=d=>fs.readdirSync(d,{withFileTypes:true}).flatMap(e=>e.isDirectory()?find(path.join(d,e.name)):[path.join(d,e.name)]);
const td=find(nm('@tesseract.js-data/eng')).filter(f=>f.endsWith('eng.traineddata.gz')).sort((a,b)=>b.includes('best_int')-a.includes('best_int'))[0];
fs.copyFileSync(td,out+'/lang/eng.traineddata.gz');list.push('vendor/lang/eng.traineddata.gz');
fs.writeFileSync(out+'/list.json',JSON.stringify(list));console.log('OCR files ready:',list.length);
