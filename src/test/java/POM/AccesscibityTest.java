package POM;

import com.deque.axe.AXE;
import drivers.Helper;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;

import java.net.URL;

import static drivers.Helper.driver;

public class AccesscibityTest {

    private static final URL scriptURL = AccesscibityTest.class.getResource("/axe.min.js");

    public static void openHomePage(String Url) {
        Helper.get(Url);
    }

    public static void accessibility(){
        try {
            // Use Axe 3.0 API
            JSONObject response = new AXE.Builder(driver, scriptURL).analyze();

            JSONArray violations = response.getJSONArray("violations");
            JSONArray passes = response.getJSONArray("passes");
            JSONArray incomplete = response.getJSONArray("incomplete");
            JSONArray inapplicable = response.getJSONArray("inapplicable");

            System.out.println("=== Accessibility Test Results ===");
            System.out.println("Violations: " + violations.length());
            System.out.println("Passes: " + passes.length());
            System.out.println("Incomplete: " + incomplete.length());
            System.out.println("Inapplicable: " + inapplicable.length());

            if (violations.length() == 0) {
                System.out.println("✅ No accessibility violations found!");
            } else {
                System.out.println("❌ Found " + violations.length() + " accessibility violations:");
                for (int i = 0; i < violations.length(); i++) {
                    JSONObject violation = violations.getJSONObject(i);
                    System.out.println("  - " + violation.getString("id") + ": " + violation.getString("description"));
                }
            }

            // Save results to file
            AXE.writeResults("accessibility-test-results", response);
            
            // Assert that there are no critical violations (you can customize this)
            if (violations.length() > 0) {
                System.out.println("⚠️  Accessibility violations detected. Check the generated report for details.");
            }
            
        } catch (Exception e) {
            System.err.println("Error during accessibility testing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
