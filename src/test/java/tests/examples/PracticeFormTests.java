package tests.examples;

import org.junit.jupiter.api.Test;
import tests.TestBase;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class PracticeFormTests extends TestBase {

    @Test
    void successfulFillFormTest() {
        open("/automation-practice-form");
        $("[id= firstName]").setValue("Kseniia");
        $("[id= lastName]").setValue("Alekseeva");
        $("[id= userEmail]").setValue("123@123.ru");
        $("[id= gender-radio-2]").click();
        $("[id= userNumber]").setValue("9264467746");
        $("[id= dateOfBirthInput]").click();
        $("[class= react-datepicker__month-select]").selectOption("September");
        $("[class= react-datepicker__year-select]").selectOption("1993");
        $(".react-datepicker__day--014:not(.react-datepicker__day--outside-month)").shouldBe(visible).click();
        $("[id= subjectsInput]").setValue("Comp").pressEnter();
        $("[id= hobbies-checkbox-1]").click();
        $("[id= uploadPicture]").uploadFromClasspath("my_abstract_scr.jpg");
    }

}
