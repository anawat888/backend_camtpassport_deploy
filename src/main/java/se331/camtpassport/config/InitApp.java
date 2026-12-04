package se331.camtpassport.config;
import lombok.RequiredArgsConstructor;
import se331.camtpassport.repository.BenefitRepository;
import se331.camtpassport.repository.LevelRepository;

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




@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent>{
    final LevelRepository levelRepository;
    final BenefitRepository benefitRepository;
    final ServiceItemRepository serviceItemRepository;
    final QuestionRepository questionRepository;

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
    }
}
