package se331.camtpassport.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
// บูปิ้นสร้างตารางเลเวลในดาต้า้เบส
public class Level {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;
    String name;
    String description;
    Integer passScore;


    @OneToMany(mappedBy = "level")
    @Builder.Default
    List<Benefit> benefits = new ArrayList<>();

    @OneToMany(mappedBy = "level")
    @Builder.Default
    List<Question> questions = new ArrayList<>();

    @OneToMany(mappedBy = "level")
    @Builder.Default
    List<ServiceItem> serviceItems = new ArrayList<>();

}
