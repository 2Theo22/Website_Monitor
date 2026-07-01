package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;


public class WebsiteMonitorTest {

    private User testUser;
    private List<User> allUsers;
    private UpdateChecker checker;
    private TestObserver testObserver;


// Mock Observer which checks if updatechecker notifies the observer correctly
    static class TestObserver implements Observer {
        private String lastUrl;
        private User lastUser;
        private int callCount = 0;
        //updatechecker notifies observer and stores the übergebenen values and counter+1
        @Override
        public void update(String url, User user) {
            this.lastUrl = url;
            this.lastUser = user;
            callCount++;
        }

        public String getLastUrl() { return lastUrl; }
        public User getLastUser() { return lastUser; }
        public int getCallCount() { return callCount; }
    }


    //setup builds a testenvironment before each test
    //containing: A user, u updatechecker with strategy and an obverserver who as above mentions counts
    //This way each test is isolated
    @BeforeEach
    public void setup() {
        testUser = new User("NA", "test@mail.com", "https://test.com", 60, 1);
        allUsers = new ArrayList<>();
        allUsers.add(testUser);

        checker = new UpdateChecker();
        checker.setStrategy(new ContentSize());
        testObserver = new TestObserver();
        checker.addobservation(testObserver);
    }


    //@Test = Marks method as testcase s0 JUnit will automaticly ausführen
    //These are several testcases

    //Here we test teh conentsize strategy for changes in the Inhalts lämge
    //If the length is different then it should identify it as update
    @Test
    public void testContentSize_DetectsChange() {
        ContentSize strategy = new ContentSize();
        assertTrue(strategy.hasUpdates("123456", "1234567"));
    }

    @Test
    public void testContentSize_NoChange() {
        ContentSize strategy = new ContentSize();
        assertFalse(strategy.hasUpdates("1234567", "12345"));
    }


    //Test the HTMLCONtENt Strategy and if changes in the HTML will be correctly recognised
    @Test
    public void testHtmlContent_DetectsChange() {
        HtmlContent strategy = new HtmlContent();
        assertTrue(strategy.hasUpdates("<html><body>Here could be your content</body></html>",
                "<html><body>Here could be your content</body></html>"));
    }

    @Test
    public void testHtmlContent_NoChange() {
        HtmlContent strategy = new HtmlContent();
        assertFalse(strategy.hasUpdates("<html><body>Hello World</body></html>",
                "<html><body>Hello World</body></html>"));
    }

    //Just like the tests above for the Text content strategy
    @Test
    public void testTextContent_DetectsChange() {
        TextContent strategy = new TextContent();
        assertTrue(strategy.hasUpdates("Text content", "New Text content"));
    }

    @Test
    public void testTextContent_NoChange() {
        TextContent strategy = new TextContent();
        assertFalse(strategy.hasUpdates("Text content", "Text    content"));
    }

    // Now we'll check UpdateChecker and if it will send a notification with an update
    @Test
    public void testGetstamp_TriggersNotification() {
        checker.getstamp(allUsers);
        assertEquals(1, testObserver.getCallCount()); //checks if observer was called exactly once
        assertEquals("https://HelloWorld.com", testObserver.getLastUrl()); //checks if ze right URL was send to the obverver
    }

    //Checks how updatechecker will act with several users, who eah has a individual update, that a
    // seperate notification will be send to those users
    @Test
    public void testGetstamp_MultipleUsers_TriggersMultipleNotifications() {
        allUsers.add(new User("NA", "user2@mail.com", "https://google.com", 60, 2));
        allUsers.add(new User("NA", "user3@mail.com", "https://reddit.com", 60, 3));

        checker.getstamp(allUsers);
        assertEquals(3, testObserver.getCallCount());
    }

    //chcekc if updatechcker won't send a notification when the userlist is empty
    @Test
    public void testGetstamp_EmptyList_NoNotifications() {
        TestObserver observer = new TestObserver();
        UpdateChecker localChecker = new UpdateChecker();
        localChecker.setStrategy(new ContentSize());
        localChecker.addobservation(observer);

        localChecker.getstamp(new ArrayList<>());
        assertEquals(0, observer.getCallCount());
    }
    //Checks if updatechcker will send an error if no comparisonstrategy was selected
    @Test
    public void testGetstamp_NoStrategySet_ThrowsException() {
        UpdateChecker localChecker = new UpdateChecker();
        localChecker.addobservation(testObserver);
        assertThrows(NullPointerException.class, () -> {
            localChecker.getstamp(allUsers);
        });
    }

    //Here the observer will be tested

    //checks if updatechecker will update all registered observer when update habbens
    @Test
    public void testMultipleObservers_AllReceiveUpdate() {
        TestObserver observer2 = new TestObserver();
        checker.addobservation(observer2);

        checker.getstamp(allUsers);

        assertEquals(1, testObserver.getCallCount());
        assertEquals(1, observer2.getCallCount());
        assertEquals("https://test.com", testObserver.getLastUrl());
        assertEquals("https://test.com", observer2.getLastUrl());
    }
    //tests if updatechecker runs without registered observer
    @Test
    public void testNoObserver_NoException() {
        UpdateChecker localChecker = new UpdateChecker();
        localChecker.setStrategy(new ContentSize());
        assertDoesNotThrow(() -> {
            localChecker.getstamp(allUsers);
        });
    }
    //Tests if notificatoin is successfully registred and if it won't send an exception when updates happen
    @Test
    public void testNotificationObserver_ReceivesUpdate() {
        Notification notification = new Notification();
        UpdateChecker localChecker = new UpdateChecker();
        localChecker.setStrategy(new ContentSize());
        localChecker.addobservation(notification);

        assertDoesNotThrow(() -> {
            localChecker.getstamp(allUsers);
        });
    }
}