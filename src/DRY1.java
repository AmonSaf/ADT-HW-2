//public void LogError(string message)
//
//{
//
//    Console.WriteLine($"ERROR: {message}");
//
//}
//
//public void LogWarning(string message)
//
//{
//
//    Console.WriteLine($"WARNING: {message}");
//
//}
//
//public void LogInfo(string message)
//
//{
//
//    Console.WriteLine($"INFO: {message}");
//
//}      Прежнее


enum LogLevel{
    INFO,
    Warning,
    Error
}

class Logger {
    public void log(LogLevel level, String message) {
        System.out.println(level + ": " + message);
    }
}

// Новое с использованием Dry