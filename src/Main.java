//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    for (Subject s : Subject.values()) {

        s.info();
        s.teach();

        Subject.slojnost(s);

        System.out.println("----------------");
    }


    System.out.println("Общее время: " + Subject.totalHours());



}



