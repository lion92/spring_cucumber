package test.java;

import com.kriss.User;
import com.kriss.UserRepository;
import com.kriss.UserService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.mockito.Mockito;
import org.mockito.stubbing.OngoingStubbing;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserSteps {

    private UserRepository repository;
    private UserService service;
    private String result;

    @Given("un utilisateur avec id {int} existe")
    public void utilisateurExiste(int id) {

        repository = Mockito.mock(UserRepository.class);

        OngoingStubbing<Optional<User>> alice = Mockito.when(repository.findById(id));

        service = new UserService(repository);

        alice.thenReturn(Optional.of(new User(1L, "Alice")));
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
