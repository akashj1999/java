package Polymorphism.MethodOverriding;
/*The access level cannot be more restrictive than the parent class method's access level.
for Example: If the super class method is declared public,
then the Over-ridding*/

class Rule4Parent{
    protected void test(){
        System.out.println("default method of parent class");

    }

}


public class RuleNo4Class extends Rule4Parent {

   @Override
   public void test(){
        System.out.println("public method of child");
    }
}
