import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Double>price=new ArrayList<>();
        price.add(12.3);
        price.add(12.4);
        price.add(12.5);

        double total =0;

        for (double p:price) {
            total+=p;
        }
        System.out.println("Total Price: "+total);
    }
}