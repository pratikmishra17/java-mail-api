# Java Mail API using Spring Boot

A simple yet robust RESTful API built with Spring Boot for sending emails using the Java Mail Sender. This project is configured to use Gmail's SMTP server and demonstrates how to handle credentials securely using environment variables.

## Features

-   **Send Simple Emails:** Endpoint to send plain text emails.
-   **Send Emails with Attachments:** Endpoint to send emails with a file attachment.
-   **Secure Configuration:** Protects sensitive credentials (username, password) by using environment variables instead of hardcoding them in the `application.properties` file.
-   **Spring Security:** Basic security configuration to permit access to mail endpoints while securing the rest of the application.

---

## Prerequisites

Before you begin, ensure you have the following installed:
-   Java 17 or later
-   Apache Maven
-   A Gmail account

---

## Setup & Configuration

This project requires a Gmail account and a special "App Password" to send emails. Using your regular Gmail password will not work.

### 1. Configure Your Gmail Account

1.  **Enable 2-Step Verification:** You must have 2-Step Verification enabled on your Google Account. You can do this by going to your Google Account settings -> Security -> 2-Step Verification.
2.  **Generate an App Password:**
    * In your Google Account's **Security** settings, find and click on **App Passwords**.
    * Under "Select app," choose **"Other (Custom name)"**.
    * Give it a name like "Spring Boot Mail API" and click **GENERATE**.
    * Google will provide you with a **16-character password**. Copy this password; you will need it in the next step.

### 2. Set Environment Variables

This project reads your email credentials from environment variables to keep them secure. You must set the following two variables on the machine where you are running the application.

-   `SPRING_MAIL_USERNAME`: Your full Gmail address (e.g., `youremail@gmail.com`).
-   `SPRING_MAIL_PASSWORD`: The 16-character App Password you generated above.

#### Setting Variables in an IDE (e.g., Eclipse/IntelliJ)
1.  Go to **Run -> Run Configurations...**
2.  Select your Spring Boot application.
3.  Go to the **Environment** tab.
4.  Add the two variables and their values.

#### Setting Variables on the Command Line (macOS/Linux)
```bash
export SPRING_MAIL_USERNAME="youremail@gmail.com"
export SPRING_MAIL_PASSWORD="xxxxxxxxyyyyyyyy"
```

#### Setting Variables on the Command Line (windows)
```bash
$env:SPRING_MAIL_USERNAME="youremail@gmail.com"
$env:SPRING_MAIL_PASSWORD="xxxxxxxxyyyyyyyy"
```
---

## Running the Application
#### 1. Clone the repository
```bash
git clone https://github.com/pratikmishra17/java-mail-api.git
```
#### 2. Navigate to project directory
```bash
cd java-mail-api
```
#### 3. Run the application using Maven
```bash
mvn spring-boot:run
```
#### The application will start on http://localhost:8080.
---
## API Endpoints

#### 1. Send Simple Email
- Method: Post
- URL: http://localhost:8080/sendMail
- Body (raw JSON):
```bash
{
    "recipient": "recipient-email@example.com",
    "msgBody": "This is the body of the email.",
    "subject": "Test Email from Spring Boot"
}
```
#### 2. Send Email with Attachment
- Method: Post
- URL: http://localhost:8080/sendMailWithAttachment
- Body (raw JSON):
```bash
{
    "recipient": "recipient-email@example.com",
    "msgBody": "Please find the attachment.",
    "subject": "Test Email with Attachment",
    "attachment": "C:\\Path\\To\\Your\\File.pdf"
}
```
