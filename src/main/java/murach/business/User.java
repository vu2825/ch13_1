package murach.business;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "murach")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid")
    private Long userId;

    @Column(name = "firstname")
    private String firstName;

    @Column(name = "lastname")
    private String lastName;

    @Column(name = "email")
    private String email;

    // *** GETTERS (EL cần các hàm này) ***
    public Long getUserId()     { return userId; }
    public String getFirstName(){ return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail()    { return email; }

    // *** SETTERS ***
    public void setUserId(Long id){ this.userId = id; }
    public void setFirstName(String v){ this.firstName = v; }
    public void setLastName(String v){ this.lastName = v; }
    public void setEmail(String v){ this.email = v; }
}
