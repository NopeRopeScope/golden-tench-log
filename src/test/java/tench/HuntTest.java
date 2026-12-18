package tench;
import org.junit.Test;
import static org.junit.Assert.*;
public class HuntTest {
 @Test public void probability(){
  assertEquals(0,Hunt.odds(0),0);
  assertEquals(41.726,Hunt.odds(10800),0.01);
  assertEquals(63.213,Hunt.odds(20000),0.01);
 }
 @Test public void pauseAndResume(){
  Hunt h=new Hunt();
  h.catchFish(0); h.catchFish(5); h.catchFish(100);
  h.pearls=1; h.gold=2;
  Hunt saved=Hunt.load(h.save());
  saved.catchFish(105);
  assertEquals("4,1,5,2",saved.save());
 }
}
