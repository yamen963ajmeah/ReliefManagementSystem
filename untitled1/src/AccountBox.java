import java.util.ArrayList;
import java.util.List;

public class AccountBox<T>{
    private List<T> items = new ArrayList<>();
void add (T item){
    items.add(item);
}
public List<T> getAll(){
    return items;
}
}
