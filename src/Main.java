//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Region region = Region.CHUY;

    switch (region) {

        case CHUY:
            System.out.println("Чуйская область - столица Бишкек");
            break;

        case OSH:
            System.out.println("Ошская область - южная столица");
            break;

        case JALAL_ABAD:
            System.out.println("Жалал-Абадская область - Жангаг");
            break;

        case ISSYK_KUL:
            System.out.println("Иссык-Кульская область -  озеро Иссык-Куль");
            break;

        case NARYN:
            System.out.println("Нарынская область - Мясооо");
            break;

        case TALAS:
            System.out.println("Таласская область - Трррр");
            break;

        case BATKEN:
            System.out.println("Баткенская область - билбейм");
            break;

        default:
            System.out.println("Такой области нет");


    }
}


