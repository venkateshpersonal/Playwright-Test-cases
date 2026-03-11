package ifa;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaBulkTaskCreationforLeads {

    @Test(invocationCount = 0)
    public void assignTasksToBulkLeads() throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://qa.ifaclick.com/login");
        driver.findElementById("email").sendKeys("savitha.s@techcanopy.com");
        driver.findElementById("password").sendKeys("Savitha@123");
        driver.findElementByXPath("//button[@type='submit']").click();

        // Go to Tasks tab
        driver.findElementByXPath("//span[text()='Tasks']").click();

        // Lead and Task arrays
        String[] leads = {
            "John", "Latha", "Raman", "Chirakash", "Aarav", "Diya", "Neha", "Rohit", "Priya", "Sanjay",
            "Kiran", "Sneha", "Rahul", "Megha", "Vikram", "Anjali", "Manoj", "Pooja", "Suresh", "Divya",
            "Karthik", "Swathi", "Arjun", "Lakshmi", "Vinay", "Nikita", "Harsha", "Rekha", "Siddharth", "Kavya",
            "Girish", "Anusha", "Deepak", "Radhika", "Abhishek", "Shreya", "Tarun", "Preethi", "Naveen", "Ishita",
            "Jay", "Yamini", "Kunal", "Smitha", "Aditya", "Bhavana", "Suraj", "Chaitra", "Ritesh", "Varsha",
            "Amit", "Lavanya", "Shyam", "Madhu", "Sachin", "Tanvi"
        };

        String[] taskTitles = {
            "Follow up tomorrow", "Schedule demo call", "Send proposal", "Document collection",
            "Initial intro call", "Fix meeting slot", "Quotation email", "Update pipeline",
            "Discuss requirements", "Site visit scheduling", "Feedback collection", "Trial coordination",
            "Negotiate pricing", "Review documents", "Brochure dispatch", "Close pending task",
            "Collect client feedback", "Demo arrangement", "Eligibility check", "Reminder setup",
            "Arrange internal meet", "Evaluate service fit", "Explain product flow", "Cold call retry",
            "Discussion with manager", "Product pitch", "Invoice generation", "Welcome onboard call",
            "Initial checklist review", "Onboarding task", "Pipeline cleanup", "Clarify offering",
            "Share price breakup", "Send WhatsApp pitch", "Activation task", "Product walkthrough",
            "Reschedule pending call", "Finalize task", "Confirm client intent", "Lead validation",
            "Meeting confirmation", "Trial status check", "Feature list share", "Sales stage review",
            "Call summary note", "Closure verification", "PO collection", "WhatsApp greeting",
            "Client interest check", "Weekly update", "Verify lead docs", "Send follow-up email",
            "Query clarification", "Demo summary note", "Reactivation step", "Closure confirmation"
        };

        for (int i = 0; i < leads.length; i++) {
            String lead = leads[i];
            String taskTitle = taskTitles[i];

            // Click "Add Task"
            driver.findElementByXPath("//button[contains(text(),'Add Task')]").click();
            Thread.sleep(1000);

            // Enter Task Details
            driver.findElementById("task-title").sendKeys(taskTitle);
            driver.findElementById("description").sendKeys("Automated task: " + taskTitle);

            // Set Due Date
            driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, "03/08/2025");

            // Assign Lead
            driver.findElementById("task-related-to").click();
            driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN, lead);
            Thread.sleep(500);
            driver.findElementByXPath("//div[text()='" + lead + "']").click();

            // Submit Task
            driver.findElementByXPath("//button[@type='submit']").click();
            Thread.sleep(1500);
        }

        driver.close();
    }
}
