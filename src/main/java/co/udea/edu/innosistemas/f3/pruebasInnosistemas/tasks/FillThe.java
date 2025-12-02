package co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions.SignInAs;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class FillThe implements Task {
    private static Person person;
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SignInAs.Student(person));
    }
    public static FillThe loginAsStudent(Person student) {
        person = student;
        return Tasks.instrumented(FillThe.class);
    }
    public static FillThe loginAsTeacher(Person teacher) {
        person = teacher;
        return Tasks.instrumented(FillThe.class);
    }
}