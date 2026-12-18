package tench;
final class Hunt {
 long rolls, pearls, seconds, gold;
 long last = -1;
 void catchFish(long now){
  if(last>=0 && now>last && now-last<=60) seconds+=now-last;
  last=now;
  rolls++;
 }
 static double odds(long n){return -100*Math.expm1(n*Math.log1p(-1.0/20000));}
 String save(){return rolls+","+pearls+","+seconds+","+gold;}
 static Hunt load(String value){
  Hunt h=new Hunt();
  if(value!=null){
   String[] fields=value.split(",");
   if(fields.length==4){
    try {
     h.rolls=Long.parseLong(fields[0]);
     h.pearls=Long.parseLong(fields[1]);
     h.seconds=Long.parseLong(fields[2]);
     h.gold=Long.parseLong(fields[3]);
    } catch(NumberFormatException invalid){return new Hunt();}
   }
  }
  return h;
 }
}
