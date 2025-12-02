package co.udea.edu.innosistemas.f3.pruebasInnosistemas.stepdefinitions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateLogin;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateProjectSelect;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.EnterTheProject;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.FillThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.OpenThe;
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

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.STUDENT_TXT_LOGIN;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class ViewFeedBackStepDefinition {

    public final Actor student = Actor.named("Juanito");
    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        student.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("user");
    }

    @Given("I am on the student screen.")
    public void iAmOnTheStudentScreen() {
        student.attemptsTo(OpenThe.navigator(new InnoSistemasPage()));
        Person studentKeys = new Person("estudiante","1234");
        student.attemptsTo(FillThe.loginAsStudent(studentKeys));
    }

    @When("I access the details of a delivery")
    public void iAccessTheDetailsOfADelivery() {
        student.attemptsTo(EnterTheProject.feedback());

    }

    @Then("I can see all the comments made on my delivery.")
    public void iCanSeeAllTheCommentsMadeOnMyDelivery() {
        student.should(
                seeThat(ValidateProjectSelect.feedbackProject(),
                        containsString("Excelente trabajo en esta entrega"))
        );
    }
}
