package test.java;
import com.kriss.UserRepository;
import com.kriss.UserService;
import io.cucumber.java.en.*;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class UserSteps {

    private UserRepository repository;
    private UserService service;
    private String result;

    @Given("un utilisateur avec id {int} existe")
    public void utilisateurExiste(int id) {

        repository = Mockito.mock(UserRepository.class);

        Mockito.when(repository.findUser(id)).thenReturn("Alice");

        service = new UserService(repository);
    }

    @When("je demande son nom")
    public void jeDemandeSonNom() {

        result = service.getUserName(1);
    }

    @Then("le nom retourné est {string}")
    public void verifierNom(String expected) {

        assertEquals(expected, result);
    }
}
