import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    public static List<Question> getQuestions(String level) {
        List<Question> list = new ArrayList<>();

        if (level.equals("Easy")) {

            list.add(new Question("HTML stands for?",
                    new String[]{"Hyper Text Markup Language", "High Text Mark Language", "Hyper Tool Mark Language", "None"}, 0));

            list.add(new Question("Java is a?",
                    new String[]{"Programming Language", "OS", "Browser", "Hardware"}, 0));

            list.add(new Question("CSS is used for?",
                    new String[]{"Styling", "Logic", "Database", "Networking"}, 0));

            list.add(new Question("CPU is?",
                    new String[]{"Brain of Computer", "Memory", "Software", "App"}, 0));

            list.add(new Question("Binary system uses?",
                    new String[]{"0 and 1", "1-9", "A-Z", "None"}, 0));

            list.add(new Question("RAM is?",
                    new String[]{"Memory", "Storage", "CPU", "OS"}, 0));

            list.add(new Question("HTTP is?",
                    new String[]{"Protocol", "Language", "Software", "Hardware"}, 0));

            list.add(new Question("Java created by?",
                    new String[]{"Sun Microsystems", "Google", "Microsoft", "Apple"}, 0));

            list.add(new Question("File extension of Java?",
                    new String[]{".java", ".js", ".class", ".exe"}, 0));

            list.add(new Question("Which is not programming language?",
                    new String[]{"HTML", "Java", "Python", "C++"}, 0));
        }

        else if (level.equals("Medium")) {

            list.add(new Question("OOP principle?",
                    new String[]{"Encapsulation", "Loop", "Array", "File"}, 0));

            list.add(new Question("JVM means?",
                    new String[]{"Java Virtual Machine", "Java Visual Mode", "Joint Virtual Model", "None"}, 0));

            list.add(new Question("Inheritance keyword?",
                    new String[]{"extends", "this", "import", "static"}, 0));

            list.add(new Question("ArrayList belongs to?",
                    new String[]{"Collection", "Thread", "File", "System"}, 0));

            list.add(new Question("Method overloading means?",
                    new String[]{"Same name diff parameter", "Same name same parameter", "Delete method", "None"}, 0));

            list.add(new Question("Constructor name is same as?",
                    new String[]{"Class", "Method", "Object", "Variable"}, 0));

            list.add(new Question("Access modifier?",
                    new String[]{"public", "loop", "class", "void"}, 0));

            list.add(new Question("Java is?",
                    new String[]{"Object Oriented", "Procedural only", "Hardware", "None"}, 0));

            list.add(new Question("int default value?",
                    new String[]{"0", "null", "undefined", "1"}, 0));

            list.add(new Question("Compilation produces?",
                    new String[]{".class file", ".exe", ".txt", ".doc"}, 0));
        }

        else if (level.equals("Hard")) {

            list.add(new Question("HashMap stores?",
                    new String[]{"Key-Value", "Only Key", "Only Value", "None"}, 0));

            list.add(new Question("Thread method?",
                    new String[]{"start()", "run()", "execute()", "compile()"}, 0));

            list.add(new Question("Exception handling?",
                    new String[]{"try-catch", "loop", "class", "object"}, 0));

            list.add(new Question("JDBC used for?",
                    new String[]{"Database", "UI", "Game", "File only"}, 0));

            list.add(new Question("Garbage collection?",
                    new String[]{"Memory management", "Loop", "Class", "Compile"}, 0));

            list.add(new Question("Serialization means?",
                    new String[]{"Object to byte stream", "Compile", "Run", "Delete"}, 0));

            list.add(new Question("NullPointerException is?",
                    new String[]{"Runtime error", "Compile error", "Syntax error", "Logic"}, 0));

            list.add(new Question("final keyword means?",
                    new String[]{"Cannot change", "Loop", "Delete", "Create"}, 0));

            list.add(new Question("String is?",
                    new String[]{"Immutable", "Mutable", "Array", "Object only"}, 0));

            list.add(new Question("Array index starts from?",
                    new String[]{"0", "1", "-1", "10"}, 0));
        }

        return list;
    }
}