package ang.lab2.audit;
import ang.lab2.audit.entity.ActionType;
import ang.lab2.audit.entity.PersonLog;
import ang.lab2.audit.repository.PersonLogRepository;
import ang.lab2.dto.response.PersonResponseDTO;
import ang.lab2.security.entity.User;
import ang.lab2.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.Optional;

//Ghi lại lịch sử các thay đổi vào cơ sở dữ liệu (PersonLog).

@Aspect
@Component
@RequiredArgsConstructor
public class PersonLoggingAspect {
    private final PersonLogRepository logRepository;
    private final UserRepository userRepository;

    @Pointcut("execution(* ang.lab2.service.PersonService.createPerson(..))")
    private void createMethod() {
    }

    @Pointcut("execution(* ang.lab2.service.PersonService.updatePerson(..))")
    private void updateMethod() {
    }

    @Pointcut("execution(* ang.lab2.service.PersonService.deletePerson(..))")
    private void deleteMethod() {
    }

    @AfterReturning(pointcut = "createMethod()", returning = "createdPerson")
    public void logCreateStudyGroup(JoinPoint joinPoint, PersonResponseDTO createdPerson) {
        Long userId = createdPerson.getCreatedBy();

        logAction(ActionType.CREATE, userId, createdPerson.getId());
    }

    @AfterReturning(pointcut = "updateMethod()", returning = "updatedPerson")
    public void logUpdateStudyGroup(JoinPoint joinPoint, PersonResponseDTO updatedPerson) {
        Long userId = updatedPerson.getCreatedBy();

        logAction(ActionType.UPDATE, userId, updatedPerson.getId());
    }

    @AfterReturning(pointcut = "deleteMethod()")
    public void logDeleteStudyGroup(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        Long id = ((Long) args[0]);
        String username = ((String) args[1]);

        logAction(ActionType.DELETE, username, id);
    }

    private void logAction(ActionType action, String username, Long id) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        userOptional.ifPresent(user -> logAction(action, user, id));
    }

    private void logAction(ActionType action, Long userId, Long id) {
        Optional<User> userOptional = userRepository.findById(userId);
        userOptional.ifPresent(user -> logAction(action, user, id));
    }

    private void logAction(ActionType action, User user, Long id) {
        PersonLog log = new PersonLog();
        log.setAction(action);
        log.setUser(user);
        log.setStudyGroupId(id);
        log.setActionTime(ZonedDateTime.now());
        logRepository.save(log);
    }
}
