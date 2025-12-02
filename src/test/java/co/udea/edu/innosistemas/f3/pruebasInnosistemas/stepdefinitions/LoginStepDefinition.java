package co.udea.edu.innosistemas.f3.pruebasInnosistemas.stepdefinitions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateLogOut;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions.ValidateLogin;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.FillThe;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks.LogOut;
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

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FAIL_LOGIN_TXT;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.STUDENT_TXT_LOGIN;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinition {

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

    @Given("I am on the login screen.")
    public void iAmOnTheLoginScreen() {
        student.attemptsTo(OpenThe.navigator(new InnoSistemasPage()));
    }
    @When("Enter a valid username and password.")
    public void enterAValidUsernameAndPassword() {

        student.attemptsTo(FillThe.loginAsStudent(studentKeys));
    }
    @Then("It redirects me to my main dashboard.")
    public void itRedirectsMeToMyMainDashboard() {
        student.should(
                seeThat(ValidateLogin.asStudent(STUDENT_TXT_LOGIN),
                        equalTo("estudiante"))
        );
    }


    @When("Enter incorrect credentials.")
    public void enterIncorrectCredentials() {
        Person studentKeys  = new Person("juanito","elmascapito");
        student.attemptsTo(FillThe.loginAsStudent(studentKeys));
    }
    @Then("I see a message saying that the username or password is incorrect.")
    public void iSeeAMessageSayingThatTheUsernameOrPasswordIsIncorrect() {
        student.should(
                seeThat(ValidateLogin.asStudent(FAIL_LOGIN_TXT),
                        equalTo("Usuario o contraseña incorrectos"))
        );
    }
    @Given("I have successfully logged in.")
    public void iHaveSuccessfullyLoggedIn() {
        //TODO Its ok
    }

    @When("I use the logout option.")
    public void iUseTheLogoutOption() {
        student.attemptsTo(LogOut.logOut());
    }
    @Then("I am redirected to the login screen..")
    public void iAmRedirectedToTheLoginScreen() {
        student.should(
                seeThat(ValidateLogOut.areInLoginPage(),
                        equalTo("Iniciar Sesión"))
        );
    }


}
