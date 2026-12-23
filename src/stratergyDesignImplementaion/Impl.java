package stratergyDesignImplementaion;

interface TextStratergy{
 void format(String text);
}

class upper implements TextStratergy{
    @Override
    public void format(String text) {
        System.out.println(text.toUpperCase());
    }
}

class bold implements TextStratergy{
    @Override
    public void format(String text) {
        System.out.println("**" + text + "**");
    }
}
class lower implements TextStratergy{
    @Override
    public void format(String text) {
        System.out.println( text.toLowerCase());
    }
}
class italic implements TextStratergy{
    @Override
    public void format(String text) {
        System.out.println("*" + text + "*");
    }
}

class TextEditor{
    private TextStratergy stratergy;

    TextEditor(TextStratergy stratergy){
        this.stratergy=stratergy;
    }

    void edit(String text){
        stratergy.format(text);
    }
}
public class Impl {
    public static void main(String[] args) {

        TextEditor editor=new TextEditor(new upper());
        editor.edit("Lavanya");
        TextEditor editor1=new TextEditor(new lower());
        editor1.edit("Lavanya");
        TextEditor editor2=new TextEditor(new bold());
        editor2.edit("Lavanya");
        TextEditor editor3=new TextEditor(new italic());
        editor3.edit("Lavanya");

        //  In this code , Stratergy Design pattern is demonstrated by the texteditor behvior we can quickly change from upper to lower or bold this is stratergy pattern. 

     
    }
}
