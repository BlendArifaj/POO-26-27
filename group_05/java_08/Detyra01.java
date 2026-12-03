package group_05.java_08;

import java.util.ArrayList;

/*
Professor -> ProfessorCard
Student -> StudentCard
Person -> Card

Scanner -> card reader -> card.log()

 */
public class Detyra01 {
    public static void main(String[] args){
        IDScanner scanner = new IDScanner("621");

        IDCard student1 = new IDStudentCard("100-200-300", "202505101");
        IDStudentCard student2 = new IDStudentCard("100-200-301", "202605200");
        IDCard person1 = new IDCard("542-232-653");
        IDCard professor1 = new IDProfessorCard("312-321-531", "Sinjale dhe Sisteme");
        IDProfessorCard professor2 = new IDProfessorCard("231-532-531", "POO");

        scanner.scanId(student1);
        scanner.scanId(student2);
        scanner.scanId(person1);
        scanner.scanId(professor1);
        scanner.scanId(professor2);
    }
}

class IDScanner{
    private final String room;
    private ArrayList<IDCard> idCards;

    public IDScanner(String room){
        this.room = room;
        this.idCards = new ArrayList<>();
    }

    public void scanId(IDCard idCard){
        idCard.log(room);
        this.idCards.add(idCard);
    }
}

class IDCard{
    private final String uuid;
    public IDCard(String uuid){
        this.uuid = uuid;
    }
    public String getUuid(){
        return this.uuid;
    }
    public void log(String room){
        System.out.println("Unknown card with uuid " + this.uuid + " has been scanned!");
    }
}
class IDProfessorCard extends IDCard{
    private final String subject;
    public IDProfessorCard(String uuid, String subject){
        super(uuid);
        this.subject = subject;
    }
    @Override
    public void log(String room){
        System.out.printf(
                "Professor's card with uuid %s, for subject %s, has been scanned in room %s\n",
                this.getUuid(), this.subject, room
        );
    }
}
class IDStudentCard extends IDCard{
    private final String id;
    public IDStudentCard(String uuid, String id){
        super(uuid);
        this.id = id;
    }

    @Override
    public void log(String room){
        System.out.printf(
                "Student with id %s is present in room %s\n",
                this.id, room
                );
    }
}

//class IDAdministrationCard extends IDCard{
//
//}









