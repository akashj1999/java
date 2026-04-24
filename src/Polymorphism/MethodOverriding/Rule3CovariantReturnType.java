package Polymorphism.MethodOverriding;
/*the return type should be the same or a subtype of the return type declared in the
original overridden method in the super class.*/

class CovariantParent{

    CovariantParent returntobj(){
        CovariantParent obj = new CovariantParent();
        return obj;
    }
}




public class Rule3CovariantReturnType extends CovariantParent{

    @Override
    CovariantParent returntobj(){
        CovariantParent parent = new CovariantParent();
        return parent;
    }


}
