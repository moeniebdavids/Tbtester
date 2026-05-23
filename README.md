# TBTester - QTP-Mirror Test Automation Framework

A comprehensive test automation framework built with Java that mirrors QTP/UFT capabilities with an advanced Object Spy for identifying, recording, and maintaining test objects.

## 🎯 Features

- **Object Spy** - Advanced object identification and analysis tool (similar to QTP's Object Spy)
- **Object Repository** - Centralized management of test objects with multiple storage formats
- **Recording Engine** - Record user interactions and auto-generate test scripts
- **Playback Engine** - Execute recorded tests with keyword-driven approach
- **Keyword Library** - Extensive library of pre-built test actions
- **Multi-browser Support** - Chrome, Firefox, Edge, Safari
- **Intelligent Waits** - Automatic synchronization with configurable timeouts
- **Test Reporting** - Comprehensive test execution reports with screenshots
- **Data-Driven Testing** - Support for external data sources
- **Eclipse Integration** - Maven-based Java project

## 📁 Project Structure

```
Tbtester/
├── src/main/java/com/tbtester/
│   ├── objectspy/          # Object identification engine
│   │   ├── ObjectSpy.java
│   │   └── ObjectProperties.java
│   ├── repository/         # Object repository management
│   │   ├── ObjectRepository.java
│   │   └── RepositoryObject.java
│   ├── recorder/           # Recording & playback engine
│   │   ├── EventRecorder.java
│   │   └── RecordedAction.java
│   ├── keywords/           # Keyword library
│   │   └── KeywordLibrary.java
│   ├── driver/             # WebDriver management
│   │   └── DriverManager.java
│   ├── utils/              # Utilities
│   │   └── ScreenshotUtil.java
│   └── tests/              # Example test cases
├── pom.xml                 # Maven configuration
├── testng.xml              # TestNG suite configuration
└── README.md               # Documentation
```

## 🚀 Quick Start

### 1. Clone Repository
```bash
git clone https://github.com/moeniebdavids/Tbtester.git
cd Tbtester
```

### 2. Build Project
```bash
mvn clean install
```

### 3. Import into Eclipse
- Open Eclipse IDE
- File → Import → Existing Maven Projects
- Select Tbtester directory
- Click Finish

### 4. Run Tests
```bash
mvn test
```

## 📖 Usage Examples

### Using Object Spy

```java
WebDriver driver = DriverManager.initializeChrome();
ObjectSpy spy = new ObjectSpy(driver);

// Spy on an element
ObjectProperties properties = spy.spyByXPath("//button[@id='login']");

// Print spy report
spy.printSpyReport();

// Get best locator
String locator = properties.getBestLocator();

DriverManager.closeDriver();
```

### Using Keyword Library

```java
WebDriver driver = DriverManager.initializeChrome();
KeywordLibrary keywords = new KeywordLibrary(driver);

// Navigate
keywords.navigateTo("https://www.example.com");

// Wait for element
keywords.waitForElementVisible("xpath=//button[@id='submit']");

// Click
keywords.click("xpath=//button[@id='submit']");

// Type text
keywords.type("xpath=//input[@id='username']", "testuser");

// Select from dropdown
keywords.select("xpath=//select[@id='country']", "US");

// Assert
keywords.assertElementText("xpath=//span[@id='message']", "Success!");

DriverManager.closeDriver();
```

### Recording User Actions

```java
WebDriver driver = DriverManager.initializeChrome();
EventRecorder recorder = new EventRecorder();

// Start recording
recorder.startRecording("Google Search Test");

// Record actions
recorder.recordNavigate("https://www.google.com");
recorder.recordClick("xpath=//input[@name='q']");
recorder.recordType("xpath=//input[@name='q']", "automation testing");
recorder.recordClick("xpath=//button[@type='submit']");
recorder.recordWait(2000);

// Stop recording
recorder.stopRecording();

// Generate scripts
String javaScript = recorder.generateJavaTestScript("com.tbtester.tests", "GoogleSearchTest");
String keywordScript = recorder.generateKeywordScript();

// Save to file
recorder.saveScriptToFile("tests/GoogleSearchTest.java", "java");
recorder.saveScriptToFile("tests/GoogleSearchTest.txt", "keyword");

// Print summary
recorder.printRecordingSummary();

DriverManager.closeDriver();
```

### Using Object Repository

```java
ObjectRepository repository = new ObjectRepository();

// Add object
RepositoryObject searchButton = new RepositoryObject("SearchButton");
searchButton.setXPath("//button[@id='search']");
searchButton.setTagName("button");
repository.addObject(searchButton);

// Find object
RepositoryObject obj = repository.getObject("SearchButton");

// Save repository
repository.saveToXml("objects/UIObjectRepository.xml");

// Export to CSV
repository.exportToCsv("objects/UIObjectRepository.csv");
```

## 🔧 Requirements

- **Java 11** or higher
- **Maven 3.6** or higher
- **Eclipse IDE** 2021.06 or later (optional)

## 📦 Dependencies

- **Selenium WebDriver 4.15.0** - Web automation
- **TestNG 7.8.1** - Testing framework
- **Log4J 2.21.1** - Logging
- **Gson 2.10.1** - JSON processing
- **DOM4J 2.1.4** - XML processing
- **WebDriverManager 5.6.3** - Automatic driver setup
- **Appium 8.5.0** - Mobile testing
- **ExtentReports 5.0.9** - Reporting

## 🎓 Keyword Library Methods

### Element Interaction
- `click(locator)` - Click on element
- `doubleClick(locator)` - Double click
- `rightClick(locator)` - Right click
- `hover(locator)` - Hover over element
- `type(locator, text)` - Type text (clears first)
- `typeAppend(locator, text)` - Append text
- `select(locator, value)` - Select dropdown option
- `submit(locator)` - Submit form

### Element Verification
- `isVisible(locator)` - Check visibility
- `isClickable(locator)` - Check if clickable
- `isEnabled(locator)` - Check if enabled
- `elementExists(locator)` - Check existence

### Element Inspection
- `getText(locator)` - Get element text
- `getAttribute(locator, attribute)` - Get attribute value
- `getCssValue(locator, property)` - Get CSS property
- `getElementCount(locator)` - Count elements

### Wait Conditions
- `waitForElementVisible(locator)` - Wait for visibility
- `waitForElementToDisappear(locator)` - Wait to disappear
- `wait(milliseconds)` - Pause execution

### Navigation
- `navigateTo(url)` - Go to URL
- `getCurrentUrl()` - Get current URL
- `getPageTitle()` - Get page title
- `refreshPage()` - Refresh page
- `goBack()` - Navigate back
- `goForward()` - Navigate forward

### Alerts & JavaScript
- `acceptAlert()` - Accept alert
- `dismissAlert()` - Dismiss alert
- `getAlertText()` - Get alert text
- `executeScript(script, args)` - Execute JavaScript

## 🏗️ Object Spy Capabilities

The ObjectSpy can identify and capture:
- Tag name, text content, visibility, enabled state
- Position (X, Y) and dimensions (width, height)
- All HTML attributes
- CSS properties (color, font, display, etc.)
- Multiple locator strategies (XPath, CSS, ID, Name, LinkText, ClassName)
- Page context (URL, title, timestamp)

## 📝 Locator Formats

All keywords support multiple locator formats:
- `xpath=//*[@id='element']` - XPath (default if no prefix)
- `css=.class-name` - CSS Selector
- `id=elementId` - Element ID
- `name=elementName` - Element Name
- `linktext=Link Text` - Link Text
- `class=className` - CSS Class

## 🔐 License

MIT License

## 👤 Author

moeniebdavids

## 📞 Support

For issues, questions, or contributions, please visit the [GitHub repository](https://github.com/moeniebdavids/Tbtester)
