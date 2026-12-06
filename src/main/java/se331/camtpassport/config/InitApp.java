package se331.camtpassport.config;
import lombok.RequiredArgsConstructor;
import se331.camtpassport.repository.*;

import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationListener;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.transaction.Transactional;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.Benefit;
import se331.camtpassport.entity.ServiceItem;
import se331.camtpassport.entity.Question;
import se331.camtpassport.user.Role;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;
import se331.camtpassport.repository.ExamAttemptRepository;
import se331.camtpassport.entity.ExamAttempt;
import se331.camtpassport.entity.ElearningContent;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
    final PasswordEncoder passwordEncoder;

    static final List<String> PROVINCES = List.of("Chiang Mai", "Bangkok", "Phuket", "Khon Kaen", "Songkhla", "Nakhon Ratchasima");
    static final List<String> FIRST_NAMES = List.of("Somchai", "Suda", "Anan", "Malee", "Kittisak", "Pranee", "Nattapong", "Waraporn", "Thanakorn", "Siriporn");
    static final List<String> SURNAMES = List.of("Jaidee", "Srisuk", "Thongdee", "Wongsa", "Kaewmanee", "Boonmee", "Chaiyaporn", "Rattanakul", "Saelim", "Phromma");

    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent event) {

        if (levelRepository.count() > 0) return;

        Level level1 = addLevel(1, "Introduction to Programming",
                "Learn the fundamentals of programming with Java: variables, data types, operators and control flow.", 60);
        Level level2 = addLevel(2, "Object-Oriented Programming",
                "Learn classes, objects, inheritance, polymorphism, abstraction and encapsulation.", 70);
        Level level3 = addLevel(3, "Advanced Programming",
                "Work with collections, generics, exception handling, lambda expressions and streams.", 80);
        Level level4 = addLevel(4, "Component-Based Programming",
                "Build full-stack applications with Spring Boot REST APIs and Vue components.", 90);

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //Benefit ของเวล 1
        addBenefit(level1, "eLearning Library", "Access the introductory video lessons.");
        addBenefit(level1, "Practice Exam", "Take the upgrade exam as many times as you need.");
        addBenefit(level1, "Community Forum", "Ask questions and learn together with other students.");

        //Benefit ของเวล 2
        addBenefit(level2, "OOP Video Lessons", "Unlock the object-oriented programming lessons.");
        addBenefit(level2, "Lab Exercises", "Get hands-on exercises on classes and inheritance.");
        addBenefit(level2, "Peer Code Review", "Have your code reviewed by other students.");

        //Benefit ของเวล 3
        addBenefit(level3, "Advanced Video Lessons", "Unlock lessons on collections, generics and streams.");
        addBenefit(level3, "Mentor Session", "Book a monthly one-on-one session with a mentor.");
        addBenefit(level3, "Project Templates", "Download starter templates for your mini projects.");

        //Benefit ของเวล 4
        addBenefit(level4, "Full-Stack Lessons", "Unlock the Spring Boot and Vue lessons.");
        addBenefit(level4, "Capstone Project Support", "Get guidance for your final project.");
        addBenefit(level4, "Career Showcase", "Get your projects featured in the CAMT showcase.");

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //Service Item ของเวล 1
        addService(level1, "Study Room Booking", "Reserve a study room for self-learning.");
        addService(level1, "Help Desk", "Ask the teaching assistants basic questions.");
        addService(level1, "Learning Progress Report", "View a summary of your learning progress.");

        //Service Item ของเวล 2
        addService(level2, "Lab Computer Booking", "Reserve a lab computer for coding practice.");
        addService(level2, "Code Review Request", "Submit your code for review.");
        addService(level2, "Workshop Registration", "Join the monthly OOP workshop.");

        //Service Item ของเวล 3
        addService(level3, "Mentor Appointment", "Make an appointment with a mentor.");
        addService(level3, "Project Server Space", "Get server space to run your project.");
        addService(level3, "Hackathon Registration", "Register for the internal hackathon.");

        //Service Item ของเวล 4
        addService(level4, "Cloud Deployment Credit", "Receive credit to deploy your application.");
        addService(level4, "Industry Talk Registration", "Join talks given by industry speakers.");
        addService(level4, "Portfolio Review", "Have your portfolio reviewed by instructors.");

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        // addQuestion(level, คำถาม, คำตอบที่ถูก, ...ตัวเลือกทั้งหมด)
        // คำตอบที่ถูกต้องพิมพ์ให้ตรงกับตัวเลือกหนึ่งตัวทุกตัวอักษร เพราะตอนตรวจข้อสอบใช้ equals

        //Question ของเวล 1
        addQuestion(level1, "Which keyword declares a constant in Java?", "final",
                "const", "final", "static", "constant");
        addQuestion(level1, "What does System.out.println(7 / 2); print?", "3",
                "3.5", "4", "3", "3.0");
        addQuestion(level1, "Which primitive type stores only true or false?", "boolean",
                "bit", "char", "boolean", "string");
        addQuestion(level1, "Which loop always runs its body at least once?", "do-while",
                "for", "while", "for-each", "do-while");
        addQuestion(level1, "What is the index of the first element in a Java array?", "0",
                "1", "0", "-1", "It depends on the type");

        //Question ของเวล 2
        addQuestion(level2, "Making fields private and exposing them through getters and setters is an example of?", "Encapsulation",
                "Encapsulation", "Inheritance", "Polymorphism", "Overloading");
        addQuestion(level2, "Which keyword makes a class inherit from another class?", "extends",
                "implements", "inherits", "extends", "super");
        addQuestion(level2, "What is method overriding?", "A subclass provides its own version of a superclass method",
                "Two methods in one class share a name but have different parameters",
                "A subclass provides its own version of a superclass method",
                "A method calls itself",
                "A method is hidden from other classes");
        addQuestion(level2, "Which of these cannot be instantiated directly with new?", "An abstract class",
                "A final class", "A class with a constructor", "An abstract class", "A static nested class");
        addQuestion(level2, "How many interfaces can a Java class implement?", "Any number of interfaces",
                "Only one", "At most two", "Any number of interfaces", "None");

        //Question ของเวล 3
        addQuestion(level3, "Which collection does not allow duplicate elements?", "HashSet",
                "ArrayList", "LinkedList", "ArrayDeque", "HashSet");
        addQuestion(level3, "Which of these is a checked exception?", "IOException",
                "NullPointerException", "ArithmeticException", "IOException", "IllegalArgumentException");
        addQuestion(level3, "What is the main benefit of generics?", "Type safety checked at compile time",
                "Faster execution at runtime", "Type safety checked at compile time",
                "Smaller class files", "Automatic memory management");
        addQuestion(level3, "Which Stream operation transforms each element into another value?", "map",
                "filter", "collect", "reduce", "map");
        addQuestion(level3, "Which functional interface takes one argument and returns a boolean?", "Predicate",
                "Supplier", "Consumer", "Function", "Predicate");

        //Question ของเวล 4
        addQuestion(level4, "Which Spring annotation marks a class as a REST controller?", "@RestController",
                "@Repository", "@Entity", "@Configuration", "@RestController");
        addQuestion(level4, "What does dependency injection mean in Spring?", "The container supplies the objects a class depends on",
                "A class creates all of its dependencies itself",
                "The container supplies the objects a class depends on",
                "Dependencies are downloaded at runtime",
                "Every class must be a singleton");
        addQuestion(level4, "Which HTTP status code fits a newly created resource?", "201",
                "200", "204", "201", "404");
        addQuestion(level4, "How does a child Vue component notify its parent?", "By emitting an event",
                "By emitting an event", "By editing the parent's props", "By calling the router", "By using localStorage");
        addQuestion(level4, "What is Pinia used for in a Vue application?", "Shared state management",
                "Form validation", "Shared state management", "Sending HTTP requests", "Styling components");

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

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

    // ===== helper ของส่วน Level / Benefit / Service / Question =====

    private Level addLevel(int number, String name, String description, int passScore) {
        return levelRepository.save(Level.builder()
                .levelNumber(number)
                .name(name)
                .description(description)
                .passScore(passScore)
                .build());
    }

    private void addBenefit(Level level, String title, String description) {
        benefitRepository.save(Benefit.builder()
                .title(title)
                .description(description)
                .level(level)
                .build());
    }

    private void addService(Level level, String name, String description) {
        serviceItemRepository.save(ServiceItem.builder()
                .name(name)
                .description(description)
                .level(level)
                .build());
    }

    private void addQuestion(Level level, String question, String correctAnswer, String... choices) {
        questionRepository.save(Question.builder()
                .question(question)
                .correctAnswer(correctAnswer)
                .choices(new ArrayList<>(List.of(choices)))
                .level(level)
                .build());
    }

    // ===== ส่วนของ user (ของเพื่อน ไม่ได้แก้) =====

    private void addUsers(List<Level> levels) {
        userRepository.save(User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin1234"))
                .name("Admin")
                .surname("System")
                .email("admin@example.com")
                .province("Chiang Mai")
                .image(avatar("admin"))
                .active(true)
                .roles(List.of(Role.ROLE_ADMIN))
                .build());

        String password = passwordEncoder.encode("user1234");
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
