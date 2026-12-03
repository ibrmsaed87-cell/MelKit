import com.spinel.melkit.ui.ShizukuSetupAction;
import static com.spinel.melkit.ui.ShizukuSetupAction.*;

public final class ShizukuSetupActionCheck {
    private static int checks;

    private static void expect(boolean installed, boolean running, boolean connected, ShizukuSetupAction expected) {
        var actual = ShizukuSetupAction.resolve(installed, running, connected);
        if (actual != expected) {
            throw new AssertionError(installed + "/" + running + "/" + connected + ": " + actual + " != " + expected);
        }
        checks++;
    }

    public static void main(String[] args) {
        expect(false, false, false, INSTALL);
        expect(false, false, true, INSTALL);
        expect(false, true, false, INSTALL);
        expect(false, true, true, INSTALL);
        expect(true, false, false, OPEN);
        expect(true, false, true, OPEN);
        expect(true, true, false, CONNECT);
        expect(true, true, true, BROWSE);
        System.out.println("Shizuku setup action checks passed: " + checks);
    }
}
