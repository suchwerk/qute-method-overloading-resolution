import io.quarkus.qute.TemplateExtension;

@TemplateExtension(namespace = "my")
public class MyExtensions {

    static String someFunctionName(Number a, Number b) {
        return "Number, Number";
    }

    static String someFunctionName(String a, String b) {
        return "String, String";
    }

    static String someFunctionName(String a, Number b) {
        return "String, Number";
    }

}