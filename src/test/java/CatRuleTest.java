/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import mx.gob.imss.dpes.common.rule.CatRule;
import org.junit.Test;

/**
 *
 * @author antonio
 */
public class CatRuleTest {
  
  public CatRuleTest() {
  }

  @Test
  public void testSomeMethod() {
    
    CatRule rule = new CatRule();
    
    CatRule.Input input = rule.new Input(3245.75,24,200);
    
    CatRule.Output output = rule.apply(input);
    
    System.out.println( output.getCat() );
    
  }
  
}
