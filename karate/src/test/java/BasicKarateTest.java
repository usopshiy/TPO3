import com.intuit.karate.junit5.Karate;
import io.qameta.allure.karate.AllureKarate;

public abstract class BasicKarateTest {

    public Karate run() {
        return Karate.run(getFilePath(getFeatureName())).hook(new AllureKarate());
    }

    private String getFilePath(String feature) {
        return "classpath:features/" + feature + ".feature";
    }

    private String getFeatureName() {
        String className = this.getClass().getSimpleName();
        if (className.endsWith("Test")) {
            className = className.substring(0, className.length() - "Test".length());
        }

        return className
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toLowerCase();
    }
}