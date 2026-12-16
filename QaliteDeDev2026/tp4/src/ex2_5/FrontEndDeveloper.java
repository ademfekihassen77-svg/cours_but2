package ex2_5;

public class FrontEndDeveloper implements Developer {

    public void writeJavascript(){
        System.out.println("le developpeur ecrit du javascript");
    }
    @Override
    public void develop(){
        writeJavascript();
    }
}
