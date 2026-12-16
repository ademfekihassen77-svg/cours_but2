package ex2_5;

public class BackEndDeveloper implements Developer {

    public void writeJava(){
        System.out.println("le developpeur ecrit du java");

    }
    @Override
    public void develop(){
        writeJava();
    }
}

