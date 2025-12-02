package co.udea.edu.innosistemas.f3.pruebasInnosistemas.stepdefinitions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateSendResponse;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.EnterTheProject;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.FillThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.OpenThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.SendTheComment;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_CURRENT_DATE;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class SendResponseStepDefinition {
    public final Actor student = Actor.named("Juanito");
    private String comment = "Gracias profe";
    private String currentDate = "1/12/2025";
    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        student.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("user");
    }
    @Given("I access the details of a delivery as Student")
    public void iAccessTheDetailsOfADeliveryAsStudent() {
        student.attemptsTo(OpenThe.navigator(new InnoSistemasPage()));
        Person studentKeys = new Person("estudiante","1234");
        student.attemptsTo(FillThe.loginAsStudent(studentKeys));
        student.attemptsTo(EnterTheProject.feedback());

    }
    @When("I write a reply")
    public void iWriteAReply() {
        student.attemptsTo(SendTheComment.asStudent(comment));
    }

    @Then("I can see my response with name, date, and time.")
    public void iCanSeeMyResponseWithNameDateAndTime() {
        student.should(
                seeThat(ValidateSendResponse.dateAndComment(),
                        containsString(currentDate))
        );
    }
}
