package co.udea.edu.innosistemas.f3.pruebasInnosistemas.stepdefinitions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateDownloadThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateProjectSelect;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.DownloadTheReport;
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

public class DownloadReportStepDefinition {
    public final Actor student = Actor.named("Juanito");
    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;
    private Person studentKeys = new Person("estudiante","1234");

    @Before
    public void config(){
        student.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("user");
    }
    @Given("I have completed all the project deliverables.")
    public void iHaveCompletedAllTheProjectDeliverables() {
        student.attemptsTo(OpenThe.navigator(new InnoSistemasPage()));
        student.attemptsTo(FillThe.loginAsStudent(studentKeys));
        student.attemptsTo(ViewTheProject.innoSistemas());
    }

    @When("I request the generation of the final report.")
    public void iRequestTheGenerationOfTheFinalReport() {
        student.attemptsTo(DownloadTheReport.download());
    }

    @Then("I am downloading a PDF file with the contents of the report.")
    public void iAmDownloadingAPDFFileWithTheContentsOfTheReport() {
        student.should(
                seeThat(ValidateDownloadThe.report(),
                        containsString("Reporte descargado"))
        );
    }
}
