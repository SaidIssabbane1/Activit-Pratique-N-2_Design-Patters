package DP;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Folder root=new Folder("root");
        root.addChild(new File("pom.xml"));
        root.addChild(new File(".git"));
       Folder src=(Folder) root.addChild(new Folder("src"));
       src.addChild(new File("Readme.md"));
       src.addChild(new Folder("JAVA"));
       src.addChild(new Folder("TEST"));
        root.print();
    }
}