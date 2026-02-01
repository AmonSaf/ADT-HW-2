class User {
    private String name;
    private String email;
    private String address;

    // Конструктор
    public User(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
}

class FileReader {
    public String readFile(String filePath) {
        // Простейшая логика чтения файла (заглушка)
        System.out.println("Читаю файл: " + filePath);
        return "Аманат лучший программист";
    }
}

class ReportGenerator {
    public void generatePdfReport() {
        System.out.println("Генерирую отчет ПДФ...");
    }
}

class MainYAGNI {
    public static void main(String[] args) {
        // User
        User user = new User("Аманат", "amanat95@gmail.com", "Kazakhstan");
        System.out.println("User: " + user.getName() + ", " + user.getEmail());

        // FileReader
        FileReader reader = new FileReader();
        String content = reader.readFile("file.txt");
        System.out.println("Содержимое файла: " + content);

        // ReportGenerator
        ReportGenerator report = new ReportGenerator();
        report.generatePdfReport();
    }
}
