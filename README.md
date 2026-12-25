# AI Spam Email Classifier

## About the Project
This project is a Java-based spam message classifier that uses a Naive Bayes machine-learning approach to identify spam and normal messages.

## Features
- Learns from a CSV dataset of labelled messages.
- Identifies common words in spam and normal messages.
- Predicts whether a new message is SPAM or HAM.
- Allows users to test multiple messages in one run.

## Technologies Used
- Java
- Naive Bayes classification
- CSV dataset
- VS Code

## Project Structure
```text
AI-Spam-Email_Classifier/
├── data/
│   └── messages.csv
├── src/
│   └── main/
│       └── java/
│           └── SpamClassifier.java
└── README.md
```

## How to Run
1. Install Java JDK.
2. Open the project folder in VS Code.
3. Run `SpamClassifier.java`.
4. Enter a message when prompted.
5. Type `exit` to close the program.

## Dataset
The included dataset contains labelled example messages:
- `ham`: normal messages
- `spam`: unwanted or suspicious messages

## Machine Learning
The classifier implements a basic Naive Bayes model directly in Java. It learns word frequencies from the training data and uses them to predict the class of new messages.

## Limitations
This is an educational prototype trained on a small dataset. Its predictions may be inaccurate on unfamiliar messages. Do not use it as a production email security system.

## Author
Sonali