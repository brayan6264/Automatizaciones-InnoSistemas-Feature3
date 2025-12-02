package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_CURRENT_DATE;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_RESPONSE;

public class ValidateSendResponse implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        String fullDate = TXT_CURRENT_DATE.resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();

        return fullDate;
    }
    public static ValidateSendResponse dateAndComment(){
        return new ValidateSendResponse();
    }
}
