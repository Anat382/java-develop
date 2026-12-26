import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;

public class HelloOtus {
    public static void main(String[] args) {
        ImmutableList<String> words = ImmutableList.of("Hello", "OTUS", "Java", "Developer");
        String result = Joiner.on(" ").join(words);
        System.out.println(result);
    }
}
