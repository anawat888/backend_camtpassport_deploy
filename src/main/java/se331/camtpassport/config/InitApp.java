package se331.camtpassport.config;
import lombok.RequiredArgsConstructor;
import se331.camtpassport.repository.*;

import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationListener;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import jakarta.transaction.Transactional;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.Benefit;
import se331.camtpassport.entity.ServiceItem;
import se331.camtpassport.repository.ServiceItemRepository;
import se331.camtpassport.repository.QuestionRepository;
import se331.camtpassport.entity.Question;
import se331.camtpassport.user.Role;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;
import se331.camtpassport.repository.ExamAttemptRepository;
import se331.camtpassport.entity.ExamAttempt;
import se331.camtpassport.entity.ElearningContent;
import java.time.LocalDateTime;
import java.util.List;




@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent>{
    final LevelRepository levelRepository;
    final BenefitRepository benefitRepository;
    final ServiceItemRepository serviceItemRepository;
    final QuestionRepository questionRepository;
    final UserRepository userRepository;
    final ExamAttemptRepository examAttemptRepository;
    final ElearningContentRepository elearningContentRepository;

    static final List<String> PROVINCES = List.of("Chiang Mai", "Bangkok", "Phuket", "Khon Kaen", "Songkhla", "Nakhon Ratchasima");
    static final List<String> FIRST_NAMES = List.of("Somchai", "Suda", "Anan", "Malee", "Kittisak", "Pranee", "Nattapong", "Waraporn", "Thanakorn", "Siriporn");
    static final List<String> SURNAMES = List.of("Jaidee", "Srisuk", "Thongdee", "Wongsa", "Kaewmanee", "Boonmee", "Chaiyaporn", "Rattanakul", "Saelim", "Phromma");

    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent event) {

        if (levelRepository.count() > 0) return;

        Level level1, level2, level3, level4;
        level1 = levelRepository.save(Level.builder()
                .levelNumber(1)
                .name("Introduction to Programming")
                .description("learn java (เดี๋ยวมาใส่ด้วย)")
                .passScore(60)
                .build());
        level2 = levelRepository.save(Level.builder()
                .levelNumber(2)
                .name("Object-Oriented Programming")
                .description("basic oop(เดี๋ยวมาใส่ด้วย)")
                .passScore(70)
                .build());
        level3 = levelRepository.save(Level.builder()
                .levelNumber(3)
                .name("Advanced Programming")
                .description("advanced concepts(เดี๋ยวมาใส่ด้วย)")
                .passScore(80)
                .build());
        level4 = levelRepository.save(Level.builder()
                .levelNumber(4)
                .name("Component-Based Programming")
                .description("component-based concepts(เดี๋ยวมาใส่ด้วย)")
                .passScore(90)
                .build());

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        Benefit tempBenefit;
        //Benefit ของเวล 1
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 1")
            .description("description of benefit 1")
            .build());
        tempBenefit.setLevel(level1);
        level1.getBenefits().add(tempBenefit);
    
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 2")
            .description("description of benefit 2")
            .build());
        tempBenefit.setLevel(level1);
        level1.getBenefits().add(tempBenefit);
        
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 3")
            .description("description of benefit 3")
            .build());
        tempBenefit.setLevel(level1);
        level1.getBenefits().add(tempBenefit);
        
        //Benefit ของเวล 2
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 1")
            .description("description of benefit 1")
            .build());
        tempBenefit.setLevel(level2);
        level2.getBenefits().add(tempBenefit);
    
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 2")
            .description("description of benefit 2")
            .build());
        tempBenefit.setLevel(level2);
        level2.getBenefits().add(tempBenefit);
        
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 3")
            .description("description of benefit 3")
            .build());
        tempBenefit.setLevel(level2);
        level2.getBenefits().add(tempBenefit);

        //Benefit ของเวล 3
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 1")
            .description("description of benefit 1")
            .build());
        tempBenefit.setLevel(level3);
        level3.getBenefits().add(tempBenefit);
    
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 2")
            .description("description of benefit 2")
            .build());
        tempBenefit.setLevel(level3);
        level3.getBenefits().add(tempBenefit);
        
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 3")
            .description("description of benefit 3")
            .build());
        tempBenefit.setLevel(level3);
        level3.getBenefits().add(tempBenefit);

        //Benefit ของเวล 4
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 1")
            .description("description of benefit 1")
            .build());
        tempBenefit.setLevel(level4);
        level4.getBenefits().add(tempBenefit);
    
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 2")
            .description("description of benefit 2")
            .build());
        tempBenefit.setLevel(level4);
        level4.getBenefits().add(tempBenefit);
        
        tempBenefit = benefitRepository.save(Benefit.builder()
            .title("Benefit 3")
            .description("description of benefit 3")
            .build());
        tempBenefit.setLevel(level4);
        level4.getBenefits().add(tempBenefit);

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        ServiceItem tempServiceItem;
        //Service Item ของเวล 1
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 1")
            .description("description of service item 1")
            .build());
        tempServiceItem.setLevel(level1);
        level1.getServiceItems().add(tempServiceItem);
    
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 2")
            .description("description of service item 2")
            .build());
        tempServiceItem.setLevel(level1);
        level1.getServiceItems().add(tempServiceItem);
        
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 3")
            .description("description of service item 3")
            .build());
        tempServiceItem.setLevel(level1);
        level1.getServiceItems().add(tempServiceItem);
        
        //Service Item ของเวล 2
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 1")
            .description("description of service item 1")
            .build());
        tempServiceItem.setLevel(level2);
        level2.getServiceItems().add(tempServiceItem);
    
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 2")
            .description("description of service item 2")
            .build());
        tempServiceItem.setLevel(level2);
        level2.getServiceItems().add(tempServiceItem);
        
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 3")
            .description("description of service item 3")
            .build());
        tempServiceItem.setLevel(level2);
        level2.getServiceItems().add(tempServiceItem);
        

        //Service Item ของเวล 3
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 1")
            .description("description of service item 1")
            .build());
        tempServiceItem.setLevel(level3);
        level3.getServiceItems().add(tempServiceItem);
    
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 2")
            .description("description of service item 2")
            .build());
        tempServiceItem.setLevel(level3);
        level3.getServiceItems().add(tempServiceItem);
        
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 3")
            .description("description of service item 3")
            .build());
        tempServiceItem.setLevel(level3);
        level3.getServiceItems().add(tempServiceItem);

        //Service Item ของเวล 4
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 1")
            .description("description of service item 1")
            .build());
        tempServiceItem.setLevel(level4);
        level4.getServiceItems().add(tempServiceItem);
    
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 2")
            .description("description of service item 2")
            .build());
        tempServiceItem.setLevel(level4);
        level4.getServiceItems().add(tempServiceItem);
        
        tempServiceItem = serviceItemRepository.save(ServiceItem.builder()
            .name("Service Item 3")
            .description("description of service item 3")
            .build());
        tempServiceItem.setLevel(level4);
        level4.getServiceItems().add(tempServiceItem);

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        Question tempQuestion;
        //Question ของเวล 1
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 1")
            .correctAnswer("Answer 1")
            .build());
        tempQuestion.setLevel(level1);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level1.getQuestions().add(tempQuestion);
    
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 2")
            .correctAnswer("Answer 2")
            .build());
        tempQuestion.setLevel(level1);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level1.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 3")
            .correctAnswer("Answer 3")
            .build());
        tempQuestion.setLevel(level1);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level1.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 4")
            .correctAnswer("Answer 4")
            .build());
        tempQuestion.setLevel(level1);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level1.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 5")
            .correctAnswer("Answer 1")
            .build());
        tempQuestion.setLevel(level1);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level1.getQuestions().add(tempQuestion);


        //Question ของเวล 2
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 1")
            .correctAnswer("Answer 2")
            .build());
        tempQuestion.setLevel(level2);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level2.getQuestions().add(tempQuestion);
    
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 2")
            .correctAnswer("Answer 4")
            .build());
        tempQuestion.setLevel(level2);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level2.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 3")
            .correctAnswer("Answer 3")
            .build());
        tempQuestion.setLevel(level2);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level2.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 4")
            .correctAnswer("Answer 2")
            .build());
        tempQuestion.setLevel(level2);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level2.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 5")
            .correctAnswer("Answer 1")
            .build());
        tempQuestion.setLevel(level2);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level2.getQuestions().add(tempQuestion);


        //Question ของเวล 3
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 1")
            .correctAnswer("Answer 3")
            .build());
        tempQuestion.setLevel(level3);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level3.getQuestions().add(tempQuestion);
    
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 2")
            .correctAnswer("Answer 4")
            .build());
        tempQuestion.setLevel(level3);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level3.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 3")
            .correctAnswer("Answer 3")
            .build());
        tempQuestion.setLevel(level3);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level3.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 4")
            .correctAnswer("Answer 2")
            .build());
        tempQuestion.setLevel(level3);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level3.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 5")
            .correctAnswer("Answer 1")
            .build());
        tempQuestion.setLevel(level3);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level3.getQuestions().add(tempQuestion);


        //Question ของเวล 4
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 1")
            .correctAnswer("Answer 4")
            .build());
        tempQuestion.setLevel(level4);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level4.getQuestions().add(tempQuestion);
    
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 2")
            .correctAnswer("Answer 4")
            .build());
        tempQuestion.setLevel(level4);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level4.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 3")
            .correctAnswer("Answer 3")
            .build());
        tempQuestion.setLevel(level4);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level4.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 4")
            .correctAnswer("Answer 2")
            .build());
        tempQuestion.setLevel(level4);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level4.getQuestions().add(tempQuestion);
        
        tempQuestion = questionRepository.save(Question.builder()
            .question("Question 5")
            .correctAnswer("Answer 1")
            .build());
        tempQuestion.setLevel(level4);
        tempQuestion.getChoices().add("Answer 1");
        tempQuestion.getChoices().add("Answer 2");
        tempQuestion.getChoices().add("Answer 3");
        tempQuestion.getChoices().add("Answer 4");
        level4.getQuestions().add(tempQuestion);

        //eLearning ของเวล 1
        elearningContentRepository.save(ElearningContent.builder()
                .title("Introduction to Programming")
                .description("Learn the fundamentals of programming with Java: variables, data types, operators and control flow.")
                .videoUrl("https://www.youtube.com/embed/23HFxAPyJ9U")
                .level(level1)
                .build());

        //eLearning ของเวล 2
        elearningContentRepository.save(ElearningContent.builder()
                .title("Object-Oriented Programming")
                .description("Learn classes, objects, inheritance, polymorphism, abstraction and encapsulation.")
                .videoUrl("https://www.youtube.com/embed/DYbi93vuSaU")
                .level(level2)
                .build());

        //eLearning ของเวล 3
        elearningContentRepository.save(ElearningContent.builder()
                .title("Advanced Programming")
                .description("Work with collections, generics, exception handling, lambda expressions and streams.")
                .videoUrl("https://www.youtube.com/embed/oZc26IvwAVw")
                .level(level3)
                .build());

        //eLearning ของเวล 4
        elearningContentRepository.save(ElearningContent.builder()
                .title("Component-Based Programming")
                .description("Build full-stack applications with Spring Boot REST APIs and Vue components")
                .videoUrl("https://www.youtube.com/embed/K7XQm9M0wbw")
                .level(level4)
                .build());

        addUsers(List.of(level1, level2, level3, level4));
    }

    private void addUsers(List<Level> levels) {
        userRepository.save(User.builder()
                .username("admin")
                .password("admin1234")
                .name("Admin")
                .surname("System")
                .email("admin@example.com")
                .province("Chiang Mai")
                .image(avatar("admin"))
                .active(true)
                .roles(List.of(Role.ROLE_ADMIN))
                .build());

        String password = "user1234";
        addUser("user1", "Somchai", "Jaidee", "Chiang Mai", 0, true, password, levels);
        addUser("user2", "Suda", "Srisuk", "Bangkok", 2, true, password, levels);
        for (int i = 3; i <= 32; i++) {
            addUser("user" + i,
                    FIRST_NAMES.get(i % FIRST_NAMES.size()),
                    SURNAMES.get((i + i / FIRST_NAMES.size()) % SURNAMES.size()),
                    PROVINCES.get(i % PROVINCES.size()),
                    i % levels.size(),
                    i % 7 != 0,
                    password,
                    levels);
        }
    }

    private void addUser(String username, String name, String surname, String province,
                         int levelIndex, boolean active, String password, List<Level> levels) {
        User user = userRepository.save(User.builder()
                .username(username)
                .password(password)
                .name(name)
                .surname(surname)
                .email(username + "@example.com")
                .province(province)
                .image(avatar(username))
                .active(active)
                .roles(List.of(Role.ROLE_USER))
                .level(levels.get(levelIndex))
                .build());

        for (int i = 0; i < levelIndex; i++) {
            LocalDateTime passedAt = LocalDateTime.now().minusDays((levelIndex - i) * 3L);
            if ((username.length() + i) % 2 == 0) {
                addAttempt(user, levels.get(i), 40, false, passedAt.minusDays(1));
            }
            addAttempt(user, levels.get(i), 100, true, passedAt);
        }
    }

    private void addAttempt(User user, Level level, int score, boolean passed, LocalDateTime at) {
        examAttemptRepository.save(ExamAttempt.builder()
                .user(user).level(level).score(score).passed(passed).attemptedAt(at).build());
    }

    private String avatar(String username) {
        return "https://i.pravatar.cc/300?u=" + username;
    }
}
