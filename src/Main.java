//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Создаем авторов
        Author author1 = new Author("Александр", "Пушкин");
        Author author2 = new Author("Николай", "Гоголь");
        //Создаем книги
        Book book1 = new Book("Евгений Онегин", author1, 1825);
        Book book2 = new Book("Мертвые души", author2, 1842);
        //Выводим информацию
        System.out.println("Книга 1");
        System.out.println("Название: " + book1.getTitle());
        System.out.println("Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName());
        System.out.println("Год издания: " + book1.getYear());
        System.out.println();
        System.out.println("Книга 2");
        System.out.println("Название: " + book2.getTitle());
        System.out.println("Автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName());
        System.out.println("Год издания: " + book2.getYear());
        System.out.println();
        //Меняем год издания первой книги
        book1.setYear(1950);
        //Выводим информацию изменения
        System.out.println("Измененный год издания книги (Евгений Онегин): " + book1.getYear());

    }
}