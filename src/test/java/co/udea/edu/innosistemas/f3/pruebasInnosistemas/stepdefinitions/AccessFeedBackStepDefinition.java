package co.udea.edu.innosistemas.f3.pruebasInnosistemas.stepdefinitions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateProjectSelect;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateViewProject;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.FillThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.OpenThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.ViewTheProject;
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

public class AccessFeedBackStepDefinition {
    private Person teacherKeys = new Person("profesor","prof123");
    public final Actor teacher = Actor.named("Juanito");
    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        teacher.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("user");
    }
    @Given("I have successfully logged in as a teacher.")
    public void iHaveSuccessfullyLoggedInAsATeacher() {
        teacher.attemptsTo(OpenThe.navigator(new InnoSistemasPage()));
        teacher.attemptsTo(FillThe.loginAsTeacher(teacherKeys));
    }

    @When("I am trying to access an authorized project.")
    public void iAmTryingToAccessAnAuthorizedProject() {
        teacher.attemptsTo(ViewTheProject.innoSistemas());

    }

    @Then("I can view the project content.")
    public void iCanViewTheProjectContent() {
        teacher.should(
                seeThat(ValidateViewProject.innoSistemas(),
                        containsString("Desarrollar la plataforma web"))
        );
    }
}
