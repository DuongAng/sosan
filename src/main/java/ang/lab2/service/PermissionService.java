package ang.lab2.service;

import ang.lab2.domain.Person;
import ang.lab2.exception.NoPermissionException;
import ang.lab2.security.entity.Role;
import ang.lab2.security.entity.User;
import org.springframework.stereotype.Service;

@Service
public class PermissionService {
    public void checkPermission(User user, Person person) {
        if (!canEditOrDelete(user, person)) throw new NoPermissionException("No permission to edit this object");
    }


    private boolean canEditOrDelete(User currentUser, Person person) {
        if (person.getCreatedBy().equals(currentUser)) {
            return true;
        }
        return currentUser.getRoles().contains(Role.ADMIN);
    }


}
