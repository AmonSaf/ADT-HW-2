class AppConfig{
    public static final String Connection_String =
            "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";
}

class DatabaseService{

    public void connect(){
        String connectionString = AppConfig.Connection_String;
        System.out.println("Подключаемся к базе данных через: " + connectionString);
    }
}

class LoggingService{

    public void log(String message){
        String connectionString = AppConfig.Connection_String;
        System.out.println("Подключаемся к базе данных: " + message + " | " + connectionString);
    }
}

class MainApp {
    public static void main(String[] args) {
        DatabaseService db = new DatabaseService();
        db.connect();

        LoggingService logger = new LoggingService();
        logger.log("Тест...");
    }
}