package service;
import java.util.ArrayList;

public class  Shelf <S>{
    private ArrayList<S> items;
    public Shelf(){
        items = new ArrayList<>();
    }
    public void add(S item){
        items.add(item);
    }
    public S get(int index){
        return items.get(index);
    }
}