package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_FEEDBACK_SEND;

public class ValidateSendFeedback implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        WebElementFacade element = TXT_FEEDBACK_SEND.resolveFor(actor);
        element.waitUntilVisible();
        return element.getText().trim();
    }
    public static ValidateSendFeedback verify() {
        return new ValidateSendFeedback();
    }
}
