package org.example.demojsfcore;
import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import java.util.ArrayList;
import java.util.List;

@Named("bean")
@RequestScoped
public class Bean_Exercice1 {
    private int startNumber;

    public int getStartNumber() { return startNumber; }
    public void setStartNumber(int startNumber) { this.startNumber = startNumber; }

    public List<Integer> getNextNumbers() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {       // start from i=1 to get the NEXT 5
            numbers.add(startNumber + i);
        }
        return numbers;
    }
}


