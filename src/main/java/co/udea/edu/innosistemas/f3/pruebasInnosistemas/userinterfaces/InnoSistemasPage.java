package co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class InnoSistemasPage extends PageObject {
    public static final Target USERNAME_TEXTBOX =Target.the("Username Text Box").locatedBy("//*[@id=\"username\"]");
    public static final Target PASSWORD_TEXTBOX = Target.the("Password Text Box").locatedBy("//*[@id=\"password\"]");
    public static final Target BTN_LOGIN = Target.the("Button login").locatedBy("//*[@id=\"root\"]/div[2]/div/div[2]/div[2]/form/button");
    public static final Target STUDENT_TXT_LOGIN = Target.the("Student text in page").locatedBy("//p[normalize-space(text())=\"estudiante\"]");
    public static final Target FAIL_LOGIN_TXT = Target.the("Fail login text").locatedBy("//div[@class='text-sm [&_p]:leading-relaxed text-destructive font-medium']");
    public static final Target BTN_LOGOUT = Target.the("Button log out").locatedBy("//*[@id=\"root\"]/div[2]/header/div/div[2]/button[2]") ;
    public static final Target LOGIN_TITLE_TXT = Target.the("Title of login").locatedBy("//h3[contains(text(), 'Iniciar Sesión')]");
    public static final Target FEEDBACK_PROJECT = Target.the("Card of feedback project").locatedBy("//*[@id=\"root\"]/div[2]/main/div/div[2]/div[1]");
    public static final Target FEEDBACK_COMMENT = Target.the("Feedback comment for sprint 1").locatedBy("//p[contains(text(), 'Excelente trabajo en esta entrega')]");
    public static final Target BTN_VIEW_FEEDBACK = Target.the("Feedback for sprint 1").locatedBy("//*[@id=\"root\"]/div[2]/main/div[3]/div[2]/div/div[1]/div[3]/button");
    public static final Target TXT_BOX_RESPONSE = Target.the("Textbox for send response").locatedBy("//*[@id=\"root\"]/div[2]/main/div/div[1]/div/div[3]/textarea");
    public static final Target BTN_SEND_RESPONSE = Target.the("Button for send response").locatedBy("//*[@id=\"root\"]/div[2]/main/div/div[1]/div/div[3]/button");
    public static final Target TXT_CURRENT_DATE = Target.the("Current date of comment send").locatedBy("//*[@id=\"root\"]/div[2]/main/div/div[1]/div/div[2]/div[10]/div[1]/span[2]");
    public static final Target TXT_RESPONSE = Target.the("Text of response").locatedBy("(//span[contains(@class,'text-sm') and contains(@class,'text-muted-foreground')])[1]");
    public static final Target FEEDBACK_TXT_BOX = Target.the("Text box for feedback").locatedBy("//*[@id=\"root\"]/div[2]/main/div[1]/div[2]/textarea");
    public static final Target BTN_SEND_FEEDBACK = Target.the("Button to send feedback").locatedBy("//*[@id=\"root\"]/div[2]/main/div[1]/div[2]/div/button");
    public static final Target TXT_FEEDBACK_SEND = Target.the("Text for successful feedback").locatedBy("//*[@id=\"root\"]/div[2]/main/div[2]/div[4]/div/div[1]/p");
    public static final Target TXT_FEEDBACK_PROJECT = Target.the("Description of project").locatedBy("//p[contains(@class,'text-foreground') and contains(text(),'Desarrollar la plataforma web')]\n");
    public static final Target BTN_DOWNLOAD_REPORT = Target.the("Button to download report").locatedBy("//*[@id=\"root\"]/div[2]/main/div[2]/div[2]/div/button[1]");
    public static final Target TXT_SUCCESSFUL_DOWNLOAD = Target.the("Seccessful download message").locatedBy("(//li[contains(@class, 'bg-background') and contains(., 'Reporte descargado') and @data-state='open'])[1]");
}