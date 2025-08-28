# Accessibility Testing Framework

A comprehensive framework for automated accessibility testing of websites using Deque Axe-core, with a beautiful React-based HTML report generator.

## 🚀 **Features**

- **Automated Accessibility Testing**: Uses Axe-core for comprehensive WCAG compliance scanning
- **Interactive HTML Reports**: Beautiful React-based UI with expandable sections
- **Modern Tech Stack**: Built with the latest stable versions of all dependencies
- **Responsive Design**: Works on all devices and screen sizes
- **Real-time Results**: Shows violations, passes, incomplete tests, and inapplicable rules

## 🏗️ **Architecture**

### **Backend (Test Automation)**
- **Java 21**: Modern Java with latest features
- **Selenium 4.18.1**: Latest web automation framework
- **Cucumber BDD 7.17.0**: Behavior-driven development testing
- **Deque Axe 3.0**: Industry-standard accessibility testing engine
- **WebDriverManager 5.7.0**: Automatic webdriver management
- **TestNG 7.9.0**: Advanced testing framework

### **Frontend (HTML Reporter)**
- **React 18.3.1**: Latest React with modern hooks
- **Tailwind CSS 3.4.1**: Utility-first CSS framework
- **Node.js**: JavaScript runtime
- **PostCSS 8.4.35**: CSS processing

## 🌐 **Demo Website**

The framework is configured to test: **https://dequeuniversity.com/demo/mars/**

This is a reliable demo website specifically designed for accessibility testing and is maintained by Deque University.

## 📋 **Quick Start**

### **Prerequisites**
- Java 21 or higher
- Node.js 18 or higher
- Maven 3.6 or higher

### **1. Clone and Setup**
```bash
git clone <your-repository-url>
cd Accessibility-Testing-main
```

### **2. Run Accessibility Tests**
```bash
mvn clean test
```

### **3. Start HTML Reporter**
```bash
cd htmlReporter
npm install
npm start
```

### **4. View Report**
Open `http://localhost:3000` in your browser

## 🔧 **Project Structure**

```
Accessibility-Testing-main/
├── src/
│   └── test/
│       ├── java/
│       │   ├── drivers/          # WebDriver setup
│       │   ├── POM/              # Page Object Models
│       │   ├── Runner/            # Test runners
│       │   └── StepDefs/         # Cucumber step definitions
│       └── resources/
│           ├── axe.min.js         # Axe-core library
│           └── Features/          # Cucumber feature files
├── htmlReporter/                  # React-based HTML reporter
│   ├── src/
│   │   ├── Components/           # React components
│   │   └── data.json            # Test results data
│   └── package.json
└── pom.xml                       # Maven configuration
```

## 📊 **Test Results**

The framework generates comprehensive reports including:

- **Violations**: Accessibility issues that need to be fixed
- **Passes**: Successful accessibility checks
- **Incomplete**: Tests that couldn't complete
- **Inapplicable**: Rules that don't apply to the page

## 🎯 **Accessibility Rules Tested**

The framework tests against WCAG 2.0/2.1 guidelines including:

- **Color Contrast**: Ensures sufficient contrast ratios
- **Image Alt Text**: Verifies images have descriptive alt attributes
- **Form Labels**: Checks form elements have proper labels
- **Keyboard Navigation**: Tests keyboard accessibility
- **Semantic HTML**: Validates proper HTML structure
- **ARIA Attributes**: Checks ARIA implementation

## 🚀 **Customization**

### **Adding New Test Scenarios**
1. Create new feature files in `src/test/resources/Features/`
2. Add step definitions in `src/test/java/StepDefs/`
3. Create page objects in `src/test/java/POM/`

### **Modifying Test Rules**
- Configure Axe rules in the `AccesscibityTest.java` file
- Add custom accessibility checks as needed

### **Customizing Reports**
- Modify React components in `htmlReporter/src/Components/`
- Update styling using Tailwind CSS classes
- Add new report sections as needed

## 🔍 **Troubleshooting**

### **Common Issues**

1. **Java Version Mismatch**
   ```bash
   java -version  # Should show Java 21
   ```

2. **Node.js Version Issues**
   ```bash
   node --version  # Should show 18+
   ```

3. **Maven Dependencies**
   ```bash
   mvn clean compile  # Should compile without errors
   ```

4. **React App Not Starting**
   ```bash
   cd htmlReporter
   rm -rf node_modules package-lock.json
   npm install
   npm start
   ```

## 📈 **Performance**

- **Test Execution**: Typically completes in 30-60 seconds
- **Report Generation**: React app loads in under 3 seconds
- **Memory Usage**: Optimized for minimal resource consumption

## 🤝 **Contributing**

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Run tests to ensure everything works
5. Submit a pull request

## 📝 **License**

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 **Acknowledgments**

- **Deque University** for providing the demo website
- **Axe-core team** for the accessibility testing engine
- **React and Tailwind teams** for the frontend frameworks

## 📞 **Support**

For issues and questions:
- Check the troubleshooting section above
- Review the code comments for guidance
- Open an issue in the repository

---

**Built with ❤️ using modern web technologies**

