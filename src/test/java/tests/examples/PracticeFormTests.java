package tests.examples;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;
import tests.TestBase;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
        import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.files.DownloadActions.click;

public class PracticeFormTests extends TestBase {

    @Test
    void successfulFillFormTest() {
        open("/automation-practice-form");

        // Заполнение формы
        $("[id= firstName]").setValue("Kseniia");
        $("[id= lastName]").setValue("Alekseeva");
        $("[id= userEmail]").setValue("123@123.ru");
        $("[id= gender-radio-2]").click();
        $("[id= userNumber]").setValue("9264467746");
        $("[id= dateOfBirthInput]").click();
        $("[class= react-datepicker__month-select]").selectOption("September");
        $("[class= react-datepicker__year-select]").selectOption("1993");
        $(".react-datepicker__day--012:not(.react-datepicker__day--outside-month)").shouldBe(visible).click();
        $("[id= subjectsInput]").setValue("Comp").pressEnter();
        $("[id= hobbies-checkbox-1]").click();
        $("[id= uploadPicture]").uploadFromClasspath("image3HW.png");
        $("[id= currentAddress]").setValue("ул. Рогова, д 1");
        $("[id= state]").click();
        $("#react-select-3-option-0").click();
        $("[id= city]").click();
        $("#react-select-4-option-1").click();
        $("[id= submit]").click();

        // Проверки
        $(".modal-content").shouldBe(visible);
        $(".modal-header").shouldHave(text("Thanks for submitting the form"));
        $("[id= closeLargeModal]").shouldBe(visible);

        $(".table-responsive").$(byText("Student Name")).parent().shouldHave(text("Kseniia Alekseeva"));
        $(".table-responsive").$(byText("Student Email")).parent().shouldHave(text("123@123.ru"));
        $(".table-responsive").$(byText("Gender")).parent().shouldHave(text("Female"));
        $(".table-responsive").$(byText("Mobile")).parent().shouldHave(text("9264467746"));
        $(".table-responsive").$(byText("Date of Birth")).parent().shouldHave(text("12 September,1993"));
        $(".table-responsive").$(byText("Subjects")).parent().shouldHave(text("Computer Science"));
        $(".table-responsive").$(byText("Hobbies")).parent().shouldHave(text("Sports"));
        $(".table-responsive").$(byText("Picture")).parent().shouldHave(text("image3HW.png"));
        $(".table-responsive").$(byText("Address")).parent().shouldHave(text("ул. Рогова, д 1"));
        $(".table-responsive").$(byText("State and City")).parent().shouldHave(text("NCR Gurgaon"));
    }

    @Test
    void successfulCloseModal() {
        open("/automation-practice-form");

        // Заполнение формы
        $("[id= firstName]").setValue("Kseniia");
        $("[id= lastName]").setValue("Alekseeva");
        $("[id= userEmail]").setValue("123@123.ru");
        $("[id= gender-radio-2]").click();
        $("[id= userNumber]").setValue("9264467746");
        $("[id= dateOfBirthInput]").click();
        $("[class= react-datepicker__month-select]").selectOption("September");
        $("[class= react-datepicker__year-select]").selectOption("1993");
        $(".react-datepicker__day--012:not(.react-datepicker__day--outside-month)").shouldBe(visible).click();
        $("[id= subjectsInput]").setValue("Comp").pressEnter();
        $("[id= hobbies-checkbox-1]").click();
        $("[id= uploadPicture]").uploadFromClasspath("image3HW.png");
        $("[id= currentAddress]").setValue("ул. Рогова, д 1");
        $("[id= state]").click();
        $("#react-select-3-option-0").click();
        $("[id= city]").click();
        $("#react-select-4-option-1").click();
        $("[id= submit]").click();

            // Проверки
            $("[id= closeLargeModal]").click();
            $(".modal-content").shouldNotBe(visible);
            $("[id= uploadPicture]").uploadFromClasspath("my_abstract_scr.jpg");
        }

        @Test
        void SubmitEmptyForm() {
            open("/automation-practice-form");

            $("[id= submit]").click();

            // Проверки
            $(".modal-content").shouldNotBe(visible);
        }

        @Test
        void NoLastName() {
            open("/automation-practice-form");

            // Заполнение формы
            $("[id= firstName]").setValue("Kseniia");
            $("[id= userEmail]").setValue("123@123.ru");
            $("[id= gender-radio-2]").click();
            $("[id= userNumber]").setValue("9264467746");
            $("[id= dateOfBirthInput]").click();
            $("[class= react-datepicker__month-select]").selectOption("September");
            $("[class= react-datepicker__year-select]").selectOption("1993");
            $(".react-datepicker__day--012:not(.react-datepicker__day--outside-month)").shouldBe(visible).click();
            $("[id= subjectsInput]").setValue("Comp").pressEnter();
            $("[id= hobbies-checkbox-1]").click();
            $("[id= uploadPicture]").uploadFromClasspath("image3HW.png");
            $("[id= currentAddress]").setValue("ул. Рогова, д 1");
            $("[id= state]").click();
            $("#react-select-3-option-0").click();
            $("[id= city]").click();
            $("#react-select-4-option-1").click();
            $("[id= submit]").click();

            // Проверки
            $("[id= lastName]").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
        }
    }