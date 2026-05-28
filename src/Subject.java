public enum Subject implements Teacher {

    MATH("Mihalych", 8) {
        @Override
        public void teacher() {

        }

        @Override
        public void teach() {
            System.out.println("Математика учит формулам и вычислениям.");
        }
    },

    PHYSICS("Aziz", 6) {
        @Override
        public void teacher() {

        }

        @Override
        public void teach() {
            System.out.println("Физика учит законам природы.");
        }
    },

    HISTORY("Jumai", 4) {
        @Override
        public void teacher() {

        }

        @Override
        public void teach() {
            System.out.println("История учит о событиях прошлого.");
        }
    },

    IT("Atai", 10) {
        @Override
        public void teacher() {

        }

        @Override
        public void teach() {
            System.out.println("ИТ-специалисты обучают программированию и технологиям.");
        }
    };

    // fields
    private String teacher;
    private int hoursPerWeek;

    // constructor
    Subject(String teacher, int hoursPerWeek) {
        this.teacher = teacher;
        this.hoursPerWeek = hoursPerWeek;
    }

    // info method
    public void info() {
        System.out.println(
                "Subject: " + this.name() +
                        "\nTeacher: " + teacher +
                        "\nHours per week: " + hoursPerWeek
        );
    }

    // static method
    public static int totalHours() {
        int sum = 0;

        for (Subject s : Subject.values()) {
            sum += s.hoursPerWeek;
        }

        return sum;
    }

    // switch-case
    public static void slojnost(Subject subject) {

        switch (subject) {
            case MATH:
                System.out.println("Уровень сложности: Тяжко");
                break;

            case PHYSICS:
                System.out.println("Уровень сложности: Нормальный");
                break;

            case HISTORY:
                System.out.println("Уровень сложности: Нормальный");
                break;

            case IT:
                System.out.println("Уровень сложности: Очень Тяжко");
                break;
        }
    }

    public abstract void teach();
}


