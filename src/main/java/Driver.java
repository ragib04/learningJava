import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class Driver {

    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory(
                "teacher-persistence-unit");
        EntityManager em = factory.createEntityManager();

//
//        em.getTransaction().begin();
//        em.createQuery("Delete From Teacher").executeUpdate();
//        em.getTransaction().commit();
//
//        System.out.println("All teachers deleted");
//
//        //create teacher object
//        Teacher teacher = new Teacher();
//        teacher.setName("Imran");
//        teacher.setAge(30);
//
//        Teacher teacher2 = new Teacher();
//        teacher2.setName("Aleen");
//        teacher2.setAge(25);
//        // em.persist(teacher2);
//
//        Teacher teacher3 = new Teacher();
//        teacher3.setName("Ragib");
//        teacher3.setAge(22);
//
//
////saving teacher object
//        em.getTransaction().begin();
//        em.persist(teacher);
//        em.persist(teacher2);
//        em.persist(teacher3);
//        em.getTransaction().commit();
//
//        System.out.println("Teacher saved");
//
//        //geting teacher by id
//Teacher teacher1 = em.find(Teacher.class, teacher.getId());
//if (teacher1 != null) {
//            System.out.println("Id: " + teacher1.getId());
//            System.out.println("Name: " + teacher1.getName());
//            System.out.println("Age: " + teacher1.getAge());
//        } else {
//            System.out.println("Invalid id");
//        }
//        System.out.println("-------------Getting Teacher by Id is completed-----------------");
//
////fetching all teacher
//        List<Teacher> teachers = em.createQuery("FROM Teacher", Teacher.class).getResultList();
//
//        for(Teacher t : teachers) {
//            System.out.println("Id: " + t.getId());
//            System.out.println("Name: " + t.getName());
//            System.out.println("Age: " + t.getAge());
//        }
//
////deleting teacher
//        em.getTransaction().begin();
//        Teacher dlt = em.find(Teacher.class, teacher3.getId());
//        em.remove(dlt);
//        em.getTransaction().commit();
//        System.out.println("Teacher deleted");
//
//        //updating teacher
//        em.getTransaction().begin();
//        Teacher teacher5 = em.find(Teacher.class, 6);
//        if(teacher5 != null) {
//            teacher5.setName("Ragib Updated");
//            em.getTransaction().commit();
//            System.out.println("Teacher updated");
//        } else {
//            System.out.println("Teacher not found");
//        }
//
//
//        em.close();
//        factory.close();

        //----------one to one mapping-------------

// CREATE student with teacher
Teacher mappingTeacher = new Teacher();
mappingTeacher.setName("Girish");
mappingTeacher.setAge(22);

Student student = new Student(
        "Ragib",
        20,
        mappingTeacher
);

em.getTransaction().begin();
em.persist(mappingTeacher);
em.persist(student);
em.getTransaction().commit();

System.out.println("Student saved with teacher");

// READ student
Student foundStudent = em.find(Student.class, student.getId());

if (foundStudent != null) {
    System.out.println("Student ID: " + foundStudent.getId());
    System.out.println("Student Name: " + foundStudent.getName());
    System.out.println("Teacher Name: "
            + foundStudent.getTeacher().getName());
}

// UPDATE student
em.getTransaction().begin();

Student studentToUpdate = em.find(Student.class, student.getId());

if (studentToUpdate != null) {
    studentToUpdate.setName("Updated Student");
    studentToUpdate.setAge(21);
}

em.getTransaction().commit();

System.out.println("Student updated");

// DELETE student
em.getTransaction().begin();

Student studentToDelete = em.find(Student.class, student.getId());

if (studentToDelete != null) {
    em.remove(studentToDelete);
}

em.getTransaction().commit();

System.out.println("Student deleted");

    }
}
