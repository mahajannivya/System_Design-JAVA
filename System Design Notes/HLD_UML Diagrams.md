# UML Diagrams #
UML(Unified Modified Language) is a visual way for writing the structure of the software application before writing the code. It helps us understand :
- Classes and their relationships
- how objects communicate
- how a process works
- how different parts of application communicate

## Types of UML Diagrams ##
1. Structural(Static) Diagram : Shows how the application is structured.
   - Class Diagrams: Use to represent the class diagram. This works as:
      - 1st column is Class Name
      - 2nd column is Access Modifier symbol then variables name and then type
      - 3rd column is Access Modifier symbol then Class Methods then their type
      - If the class is Abstract , write it with IClassName or above the diagram <<abstract>>
      - For access modifier symbol : private (-), public(+), protected(#).
    - Association : It means the relationship. It has further two types :
      - Class Association : It used to represent class relationship mainly by inheritance. Inheritance represent the (is -a) relationship.
          - For Example : If Animal is a parent class, the child class would be Dog, Cat. The dog is a animal and the cat is a animal.
          - It is represented by an closed arrow (-➤).
      - Object Association : It represents the object relationship .It consists of (has-a) relationship. All 3 are collectively called as composition . It is of 3 types:
          - Simple Association: Simple relationship.  It is represented by open arrow(➔). Example : Arjun has a house or Arjun lives in a house.
          - Aggregation : More complex than simple. A one to many relationship bw objects.  Example : A room has a sofa , chair , etc. It is represented by hollow diamond (-◇).Objects can individually exist.
          - Composition : Objects can't individually exists. Most strong. Example: Chair is made of wood and cushion. Represents by solid diamond(-♦).
2. Sequence Diagram : It represents interaction/communication.
  - Objects are denoted as 🄰
  - Lifeline(how long objects exist) as a vertical stripped line
  - Activation period  (Actively interacting) by rectangle boxes on lifeline
  - Messages :Info sent. It has 2 types :
           - Async(do not wait for the response)
           - Sync(sent after response)
           - Create msg : used to activate the object.
           - Delete msg : used to delete the object.
       
      
            
