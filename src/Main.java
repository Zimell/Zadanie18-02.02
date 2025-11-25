import ru.zelmex.tasks.first.firstTask;
import ru.zelmex.tasks.fiveth.fivethTask;
import ru.zelmex.tasks.fourth.fourthTask;
import ru.zelmex.tasks.second.secondTask;
import ru.zelmex.tasks.third.FinancialCalculatorException;
import ru.zelmex.tasks.exceptions.UserInputException;

import java.net.URI;

public class Main {
    public static void main(String[] args) {
        firstTask.first();
        secondTask.second();
        FinancialCalculatorException.outPut();
        fourthTask.outPut();
        fivethTask.outPut();
    }



}