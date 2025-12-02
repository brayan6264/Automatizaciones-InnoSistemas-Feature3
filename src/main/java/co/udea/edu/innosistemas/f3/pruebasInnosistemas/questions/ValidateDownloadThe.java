package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FAIL_LOGIN_TXT;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_SUCCESSFUL_DOWNLOAD;

public class ValidateDownloadThe implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        WebElementFacade element = TXT_SUCCESSFUL_DOWNLOAD.resolveFor(actor);
        element.waitUntilVisible();
        return element.getText().trim();
    }
    public static ValidateDownloadThe report(){
        return new ValidateDownloadThe();
    }
}
