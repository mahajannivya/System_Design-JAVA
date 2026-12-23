# LSP( Liskov Substitution Principle) Rules #
There are many types of LSP Rules that are defined so that the child class can properly substitute the parent class. They are as follows:

1. Method Signature Rule: It means a child class should not change the method's expected parameters or make the method harder to use than it was in the parent class.
2. Return Type Rule(Covariance): A child class should return a value of the same type or a compatible(narrower) subtype as expected by the parent class's method.
3. Exception class Rule: A child class should not throw new new or unexpected exceptions that the parent class's users are not prepared to handle. (Mostly in C++)
4. Property Rule: A child class should maintain the expected behavior and conditions of the properties defined by its parent class.
5. History Constraint Rule: child class should not allow changes to an object's state that would violate the rules or expectations established by the parent class.

*NOTE*: In the hierarchy, if there are class relation like Animal->Dog-> Puppy; when we say *NARROW* it means down like for animal it is dog or puppy and if we say *BROADER* it means it is upper class like for puppy it is dog or animal.
