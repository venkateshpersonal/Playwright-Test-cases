package ifa;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaBulkTaskCreationForVenkateshQA {

    @Test(invocationCount = 0)
    public void assignTasksToVenkateshQA() throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://qa.ifaclick.com/login");
        driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
        driver.findElementById("password").sendKeys("Manuvenky7#");
        driver.findElementByXPath("//button[@type='submit']").click();

        // Go to Tasks tab
        driver.findElementByXPath("//span[text()='Tasks']").click();

        String[] taskTitles = {
        	    "Follow up tomorrow", "Schedule demo call", "Send proposal", "Document collection",
        	    "Initial intro call", "Fix meeting slot", "Quotation email", "Update pipeline",
        	    "Discuss requirements", "Site visit scheduling", "Feedback collection", "Trial coordination",
        	    "Negotiate pricing", "Review documents", "Brochure dispatch", "Close pending task",
        	    "Collect client feedback", "Demo arrangement", "Eligibility check", "Reminder setup",
        	    "Arrange internal meet", "Evaluate service fit", "Explain product flow", "Cold call retry",
        	    "Discussion with manager", "Product pitch", "Invoice generation", "Welcome onboard call",
        	    "Initial checklist review", "Onboarding task", "Pipeline cleanup", "Clarify offering",
//        	    "Share price breakup", "Send WhatsApp pitch", "Activation task", "Product walkthrough",
//        	    "Reschedule pending call", "Finalize task", "Confirm client intent", "Lead validation",
//        	    "Meeting confirmation", "Trial status check", "Feature list share", "Sales stage review",
//        	    "Call summary note", "Closure verification", "PO collection", "WhatsApp greeting",
//        	    "Client interest check", "Weekly update", "Verify lead docs", "Send follow-up email",
//        	    "Query clarification", "Demo summary note", "Reactivation step", "Closure confirmation",
        	    
//        	    // 50 more new tasks
//        	    "Send pricing brochure", "Arrange callback", "Get updated number", "Confirm visit schedule",
//        	    "Call on alternate number", "Finalize agreement", "Send calendar invite", "Coordinate team call",
//        	    "Get GST details", "Send T&C document", "Log WhatsApp conversation", "Confirm email ID",
//        	    "Collect business proof", "Request referral", "Ask for testimonial", "Update contact info",
//        	    "Send service details", "Share onboarding video", "Follow-up feedback", "Confirm PO sent",
//        	    "Confirm invoice paid", "Send festive greetings", "Share client success story",
//        	    "Get decision maker details", "Schedule onboarding session", "Send account activation",
//        	    "Get payment confirmation", "Upload documents", "Send case study", "Verify requirement again",
//        	    "Assign account manager", "Escalate to senior", "Prepare demo report", "Verify lead stage",
//        	    "Draft agreement", "Add WhatsApp tag", "Confirm intent via call", "Lead nurturing",
//        	    "Lead qualification", "Handle objections", "Send follow-up SMS", "Check for budget approval",
//        	    "Mark as high priority", "Add to re-target list", "Get meeting feedback", "Send intro PDF",
//        	    "Send competitor comparison", "Assign sales rep", "Ask for alternate contact", "Confirm proposal review",
//        	    "Follow up tomorrow", "Schedule demo call", "Send proposal", "Document collection",
//        	    "Initial intro call", "Fix meeting slot", "Quotation email", "Update pipeline",
//        	    "Discuss requirements", "Site visit scheduling", "Feedback collection", "Trial coordination",
//        	    "Negotiate pricing", "Review documents", "Brochure dispatch", "Close pending task",
//        	    "Collect client feedback", "Demo arrangement", "Eligibility check", "Reminder setup",
//        	    "Arrange internal meet", "Evaluate service fit", "Explain product flow", "Cold call retry",
//        	    "Discussion with manager", "Product pitch", "Invoice generation", "Welcome onboard call",
//        	    "Initial checklist review", "Onboarding task", "Pipeline cleanup", "Clarify offering",
//        	    "Share price breakup", "Send WhatsApp pitch", "Activation task", "Product walkthrough",
//        	    "Reschedule pending call", "Finalize task", "Confirm client intent", "Lead validation",
//        	    "Meeting confirmation", "Trial status check", "Feature list share", "Sales stage review",
//        	    "Call summary note", "Closure verification", "PO collection", "WhatsApp greeting",
//        	    "Client interest check", "Weekly update", "Verify lead docs", "Send follow-up email",
//        	    "Query clarification", "Demo summary note", "Reactivation step", "Closure confirmation"
        	};


        for (String taskTitle : taskTitles) {
            // Click "Add Task"
            driver.findElementByXPath("//button[contains(text(),'Add Task')]").click();
            Thread.sleep(1000);

            // Enter Task Details
            driver.findElementById("task-title").sendKeys(taskTitle);
            driver.findElementById("description").sendKeys("Automated task: " + taskTitle);

            // Set Due Date
            driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, "15/09/2025");

            // Assign to 'Venkatesh QA'
            driver.findElementById("task-related-to").click();
            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN, "Venkatesh qa");
            Thread.sleep(500);
            driver.findElementByXPath("//div[text()='Venkatesh QA ']").click();

            // Submit Task
            driver.findElementByXPath("//button[@type='submit']").click();
            Thread.sleep(1500);
        }

        driver.close();
    }
}
