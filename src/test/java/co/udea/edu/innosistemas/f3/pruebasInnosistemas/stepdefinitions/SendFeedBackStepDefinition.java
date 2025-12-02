package co.udea.edu.innosistemas.f3.pruebasInnosistemas.stepdefinitions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateProjectSelect;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateSendFeedback;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.EnterTheProject;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.FillThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.OpenThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.SendTheFeedback;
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

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class SendFeedBackStepDefinition {
    private String feedback = "Excelente trabajo en esta entrega. El código está bien estructurado y documentado.";
    private Person teacherKeys = new Person("profesor","prof123");
    public final Actor teacher = Actor.named("Robinson");
    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        teacher.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("user");
    }
    @Given("I have successfully logged in and I am visualizing the partial delivery of a piece of equipment.")
    public void iHaveSuccessfullyLoggedInAndIAmVisualizingThePartialDeliveryOfAPieceOfEquipment() {
        teacher.attemptsTo(OpenThe.navigator(new InnoSistemasPage()));
        teacher.attemptsTo(FillThe.loginAsTeacher(teacherKeys));
        teacher.attemptsTo(EnterTheProject.feedback());
    }


    @When("I write and send feedback.")
    public void iWriteAndSendFeedback() {
        teacher.attemptsTo(SendTheFeedback.asTeacher(feedback));
    }

    @Then("I can view my feedback with the date, time, and author.")
    public void iCanViewMyFeedbackWithTheDateTimeAndAuthor() {
        teacher.should(
                seeThat(ValidateSendFeedback.verify(),
                        containsString("Excelente trabajo en esta entrega. El código está bien estructurado y documentado."))
        );
    }
}
