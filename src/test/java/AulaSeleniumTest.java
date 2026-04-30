import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AulaSeleniumTest {

    @Test
    public void loginComSucessoTest() {
        // Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        // Quando inserir usuário e senha válidos
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Então deverá ser redirecionado para a página de inventário
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        //driver.quit();
    }

    @Test
    public void loginComUsuarioInvalidoTest() {
        // Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Quando inserir usuário inválido e senha válida
        driver.findElement(By.id("user-name")).sendKeys("usuario_invalido");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Então deverá exibir mensagem de erro
        String mensagemErro = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        assert mensagemErro.contains("Username and password do not match");

        //driver.quit();
    }

    @Test
    public void loginComSenhaInvalidaTest() {
        // Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Quando inserir usuário válido e senha inválida
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("senha_invalida");
        driver.findElement(By.id("login-button")).click();

        // Então deverá exibir mensagem de erro
        String mensagemErro = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        assert mensagemErro.contains("Username and password do not match");

        //driver.quit();
    }

    @Test
    public void loginComCamposVaziosTest() {
        // Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Quando clicar no botão login sem preencher usuário e senha
        driver.findElement(By.id("login-button")).click();

        // Então deverá exibir mensagem de campo obrigatório
        String mensagemErro = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        assert mensagemErro.contains("Username is required");

        //driver.quit();
    }
}