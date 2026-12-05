package se331.camtpassport.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;
    String title;
    String description;
    String videoUrl;

    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Level level;
}