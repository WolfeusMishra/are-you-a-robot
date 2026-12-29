const names=['Model A','Claude','Gemini']
function validPack(p,num){
 const safe=v=>typeof v==='string'&&v.trim().length>0&&v.length<=800&&!/[<>&]/.test(v)
 return p?.number===num&&Number.isSafeInteger(num)&&num>1&&/^\d{4}-\d\d-\d\d$/.test(p.date)&&
 [p.deck,p.panel,p.icons].every(a=>Array.isArray(a)&&a.length===100)&&
 p.deck.every((row,i)=>Array.isArray(row)&&row.length===4&&row.every(safe)&&safe(p.icons[i])&&p.panel[i]?.id===i+1&&p.panel[i].title===row[0]&&
 Array.isArray(p.panel[i].votes)&&p.panel[i].votes.length===3&&p.panel[i].votes.every((v,j)=>v?.platform===names[j]&&['A','B'].includes(v.choice)&&safe(v.reason)))
}
const file=process.argv[2],p=JSON.parse(require('fs').readFileSync(file,'utf8'))
if(!file.endsWith('pack-'+p.number+'.json')||!validPack(p,p.number)||new Set(p.deck.map(r=>r[1])).size!==100)throw Error('Invalid pack')
console.log('Validated 100 questions and 300 answers')
