package DP;

public class File extends Component {

    public File(String name) {
        super(name);
    }

    @Override
    public  void print(){
        System.out.println(tbas()+"File "+name);
    }
}
