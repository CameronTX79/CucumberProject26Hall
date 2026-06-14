package pages;

import Utils.CommonMethods;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage extends CommonMethods {
    @FindBy(id = "menu_pim_viewPimModule")
    public WebElement pimMenu;

    @FindBy(id = "menu_pim_addEmployee")
    public WebElement addEmployeeSubMenu;

    @FindBy(id = "firstName")
    public WebElement firstNameField;

    @FindBy(id = "middleName")
    public WebElement middleNameField;

    @FindBy(id = "lastName")
    public WebElement lastNameField;

    @FindBy(id = "employeeId")
    public WebElement employeeIdField;

    @FindBy(id = "btnSave")
    public WebElement saveButton;

    @FindBy(id = "personal_txtEmployeeId")
    public WebElement savedEmployeeId;

    public AddEmployeePage() {
        PageFactory.initElements(driver, this);
    }

}
