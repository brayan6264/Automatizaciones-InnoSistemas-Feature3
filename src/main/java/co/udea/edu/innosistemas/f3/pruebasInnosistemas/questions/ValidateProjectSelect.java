package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FEEDBACK_COMMENT;

public class ValidateProjectSelect implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        WebElementFacade element = FEEDBACK_COMMENT.resolveFor(actor);
        element.waitUntilVisible();
        return element.getText().trim();
    }
    public static ValidateProjectSelect feedbackProject() {
        return new ValidateProjectSelect();
    }
}
