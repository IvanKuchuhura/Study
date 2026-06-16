//package pl.kuchuhura.Project2Boot.util;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//import org.springframework.validation.Errors;
//import org.springframework.validation.Validator;
//import pl.kuchuhura.learning.DAO.PersonDAO;
//import pl.kuchuhura.learning.models.Person;
//
//@Component
//public class PersonValidator implements Validator {
//
//
//    @Autowired
//    public PersonValidator() {
//
//    }
//
//    @Override
//    public boolean supports(Class<?> clazz) {
//        return Person.class.equals(clazz);
//    }
//
//    @Override
//    public void validate(Object target, Errors errors) {
//        Person person = (Person) target;
//
//        if(personDAO.findByFullName(person.getFullName()).isPresent())
//            errors.rejectValue("fullName", "","This name is already taken!");
//
//    }
//}
