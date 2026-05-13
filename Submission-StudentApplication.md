# Programming Portfolio - Student Application


*Please complete this document to confirm the work that has been done. You will also add your reflective report in the space provided*

Please replace ${\color{green}-- todo}$ with ${\color{blue}-- completed}$ once done.

Include an appropriate screenshot from your application to confirm completion. Screenshots should be added to 
the /images folder in the top-level repo.

PLEASE COMMIT TO THE MAIN BRANCH

---

### Student Application ###
(Please note that all these screens are not required - please add/remove as applicable)

|   **Application Screen 1 ${\color{blue}-- Complete}$**   |   **Application Screen 2 ${\color{blue}-- Complete}$**    | **Application Screen 3 ${\color{blue}-- Complete}$**   |
|:-------------------------------------------:|:-------------------------------------------:|:-------------------------------------------:|
| ![application part 1](./images/StudentAppEx2Screen1a.png) | ![application part 2](./images/studentapp2.png) |  ![application part 3](./images/studentapp3.png) |


|   **Application Screen 4 ${\color{blue}-- Complete}$** |   **Application Screen 5 ${\color{blue}-- Completed}$**   |   **Application Screen 6 ${\color{blue}-- Completed}$**    |
|:-------------------------------------------:|:-------------------------------------------:|:-------------------------------------------:|
| ![application part 4](./images/studentappEX1.png) | ![application part 5](./images/StudentAppEx2Screen4a.png) | ![application part 6](./images/StudentAppEx2Screen5b.png) |


---

# REFLECTIVE REPORT

# Student Application Reflective Report

The purpose of this project was to design and develop an Android quiz application utilising Kotlin and Jetpack Compose. The application lets users select a quiz topic and complete a ten-question quiz. Once completed, the application displays a summary of the quiz, showing the user's score. Beyond these requirements, Extension 1 and Extension 2 were implemented. Extension 1 required adding the questions they had answered and using a colour-coding system to show whether they answered the questions correctly; the correct answer would be displayed for all incorrect answers. Extension 2 required: all tests must be stored in a ROOM database accessible via a new history feature, and a topic filter must be added. Upon selection, they must see the question, answers and correctness using the colour-coding system.

This project was developed in stages using GitHub to store and document the process with regular commits. The application was built using Android development technologies such as Jetpack Compose, Navigation, ROOM, JSON deserialization, ViewModel, Flow, LazyColumn and Material 3 themes.

---

# Initial Application Setup and Home Screen

Development started with the provided starter code. In MainActivity, the starter code had Compose, Material Theme 3, an empty MainPage() composable, and preview support set up (commit [6b33305](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/6b33305)). When initially run, the application showed a blank screen in the emulator.

The first stage of the project focused on replacing the starting screen with a functional home screen that displays the quiz topics and serves as the main navigation page for the application (commits [9aabb7a](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/9aabb7a), [45e1dfd](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/45e1dfd), [8f0ae7b](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/8f0ae7b)). The quiz buttons were created to allow the user to select a quiz topic (Figure 1).

![Figure 1](./images/fig1.png)

*Figure 1 Quiz topic button generation code.*

Jetpack Compose was used as the primary UI toolkit for building the application UI. The home screen was built using composable functions and button components. The quiz topics were then added by creating the QuizTopics composable (commit [7d146af](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/7d146af)).

As development progressed, reusable composables were used to improve consistency across multiple screens (commit [086e8a1](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/086e8a1)).

---

# Navigation and Screen Management

As the application developed, screen navigation became increasingly important as the number of screens increased. These screens were the HomeScreen, QuestionScreen, SummaryScreen, QuizHistoryScreen and PastQuizScreen.

The initial navigation system was placed inside the StudentApplication composable using screen state management ([c886a0c](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/c886a0c)). This was achieved using an Enum called AppScreen and a currentScreen state variable using rememberSavable (Figure 2)

![Figure 2](./images/fig2.png)

*Figure 2 Code displaying AppScreen Enum and rememberSaveable.*

A when statement was also used to determine which screen composable to display based on the application state (figure 3).

![Figure 3](./images/fig3.png)

*Figure 3 Composable selection based on the active AppScreen value.*

In commit [7c19e3d](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/7c19e3d), topic selection and quiz navigation were added, allowing users to move from the HomeScreen to the QuestionScreen by selecting a topic button. The HomeScreen was also updated in commit [36029c7](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/36029c7) to use an onTopicSelected callback to handle topic selection from the topic buttons.

As development progressed, the QuestionScreen and SummaryScreen composables were added to support quiz progression and result display (commit [720e714](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/720e714)).

Commit [fb83ddb](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/fb83ddb) replaced the temporary Quiz Screen placeholder with the QuestionScreen composable, allowing the selected topic to be displayed. Commit [fb83ddb](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/fb83ddb) also added a text composable for the first question, along with multiple buttons for the answers. Although these buttons were not a functional part of the navigation at this time, they provided the visual structure needed for answer selection.

Once the quiz screens were mostly complete, the MainActivity.kt file grew so long and complex that it was difficult to navigate. It was realised that a NavHost and NavController had not been used to improve navigation, as the application was still using the AppScreen enum and when statements to manually change the screen states. Because of this, the navigation was changed to use NavHost and NavController in commit [6930076](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/6930076), which provided a structured screen navigation system and made navigation easier to maintain.

---

# Question Loading and JSON Deserialisation

The application had multiple quiz topics provided in the assets folder using JSON files. Initially, the topics were placed in the HomeScreen composable as a list (commit [8f0ae7b](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/8f0ae7b)), allowing the same screen composable to be used for multiple topics.

The QuestionScreen was updated to allow the question to be displayed rather than placeholder text (commit [4c44d0a](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/4c44d0a)). Parameters were added to the QuestionScreen composable to dynamically display question numbers, question text, and the answer list. This allowed users to see the question, question number and possible answers when the page loads for each new question. Question loading was implemented in commit [c663f70](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/c663f70), allowing the selected file to be loaded when the user selected the quiz topic from the home screen. This also updated the application state to store the loaded questions and question number.

As MainActivity grew, commit [2ea84dd](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/2ea84dd) shows the JSON loading logic was moved into a dedicated QuestionLoader class in the utilities (utils) folder, which improved code organisation and the size of the code in MainActivity.kt. The QuestionLoader utility became responsible for parsing the JSON question files and decoding them into Kotlin objects that could be used by the application. Kotlin Serialization deserialised the quiz data by converting the JSON string into a QuestionList data class using:

```kotlin
return Json.decodeFromString<QuestionList>(jsonString)
```

which this data class is a list of usable question objects that the application uses in the quiz.

Whilst testing the application, the same questions were being used repeatedly, as the application was always loading the first 10 questions from the list, the code was updated to shuffle the questions before selecting the first 10 questions and the limit of 10 questions was maintained (commit [99ae648](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/99ae648)). This meant the quiz always selected random questions, reducing repeatability in the taken quizzes.

---

# Quiz Logic and State Management

As the application grew, additional logic was required to control quiz progression, answer selection, and score tracking. Initially, a score state variable was used via rememberSaveable, allowing the application to track the user’s score throughout the quiz (commit [ad30efb](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/ad30efb)). The user’s score was reset when a new quiz was selected. This ensured a fresh score for each quiz, preventing previous quiz attempts from affecting new ones (Figure 4). Question navigation and answer selection were added in commit [9b3f7d9](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/9b3f7d9) in the QuestionScreen. An onAnswerSelected callback was used to handle answer selection and determine whether the answer was correct. This callback also updated the score state and question number.

![Figure 4](./images/fig4.png)

*Figure 4 The code snippet shows that each new quiz starts with a score of 0.*

Two buttons were also introduced in commit [9b3f7d9](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/9b3f7d9) to control quiz progression: “Previous” and “Next.” Fundamentally, these buttons caused layout issues in the QuestionScreen. Due to this, they were removed, and the system was simplified to allow automated progression upon answer selection.

State management was crucial to the application's development, as dynamic UI updates were heavily relied upon. Compose state variables were used to track values such as selectedTopic, questionNumber, questions and score. As these values changed, recomposition automatically updated the UI to reflect the changes. When the question number changed, the next question was displayed, the score variable was updated, and the final score was displayed in the SummaryScreen. Without state management, the application would not have been able to track the quiz and dynamically update the UI.

The SummaryScreen was updated in commits [691dd1f](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/691dd1f) and [062e187](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/062e187) to display the final score and total of correct answers. A reset quiz button was also introduced in the SummaryScreen, allowing the user to return to the home screen once they had completed the quiz (commit [f0b772c](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/f0b772c)). This was expanded in commit [5a0d227](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/5a0d227) to reset the score, quiz number, and quiz state whenever a quiz was restarted (Figure 5).

![Figure 5](./images/fig5.png)

*Figure 5 Code snippet showing question number and score reset on pressing the Restart Quiz button.*

---

# Extension 1: Summary Screen

Extension 1 required the SummaryScreen to display all answered questions alongside the user's final score. In addition, the answered questions had to be colour-coded to indicate whether the answer was correct or incorrect, and to display the correct answer for incorrect choices. A data class called AnswerResult was introduced in commit [bc866c3](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/bc866c3). This data class stored the question text, selected answer, answer correctness, and correct answer, allowing each question to be stored so it could later be displayed in the SummaryScreen. A state variable was introduced in commit [7846722](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/7846722) to store a list containing AnswerResult items. This was later refactored in commit [b7319fb](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/b7319fb) so that the application could recognise changes in the list and make the necessary UI updates.

A LazyColumn was introduced to assist with the dynamic display of the answered question results (commit [1a93ce0](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/1a93ce0)). This allowed the application to efficiently display multiple answer cards with a scrollable layout. Each answer result was displayed using the SummaryAnswerCard composable that shows the question number, question text, selected answer and the result status. LazyColumn was also beneficial for resource-constrained devices, as only visible items are rendered, which reduces memory usage.

SummaryScreen was extended further to introduce SummaryAnswerCard and colour-coded answer feedback; the border and label colours were dependent on the answer result. Correct answers used the primary colour and incorrect answers used the secondary colour (Figure 6). These cards displayed the question number, question text, selected answer, answer result, and, if incorrect, the correct answer. This was to improve user experience through quiz feedback and meet the requirements of extension 1.

![Figure 6](./images/fig6.png)

*Figure 6 Code snippet showing the introduction of SummaryAnswerCard and the colour-coding feedback.*

---

# UI Design, Themes and Reusable Components

Material Theme 3 was used throughout the application, providing a modern UI structure and also allowing custom colours, typography and reusable composable components to be seamlessly integrated into the application.

The application theme was customised using light and dark colour schemes, each for their respective screen modes, colour values such as Quiz Purple, QuizPink and QuizBlue for light mode and QuizPurpleDark, QuizPinkDark and QuizBlueDark for dark mode (Figure 7) this gave a consistent visual identity across the application (Commits [deadcaf](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/deadcaf) and [d4a007a](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/d4a007a)).

![Figure 7](./images/fig7.png)

*Figure 7 Color.kt showing light and dark mode colour selections.*

The typography was chosen to improve the visual appearance and ensure the application did not look too simple in the design. Using these fonts gives the text a fun, rounded feel that aligns with the rounded corners of the card. Baloo2 and Nunito font families were added in commit [c7dff2e](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/c7dff2e) and integrated into the system in commit [5d34797](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/5d34797), thus allowing the different typography styles to be used in the application.

Reusable composable components were introduced in commit [086e8a1](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/086e8a1) to improve UI consistency and reduce code repetition. Components such as QuizPrimaryButton, QuizCard and QuizScreenContainer were created and reused across screens, including HomeScreen, QuestionScreen and SummaryScreen. This improved maintainability by allowing reusable components to be updated in QuizUIComponents instead of individually across each screen. This also ensured that styling and layout behaviour remained visually consistent throughout the application, creating a consistent user experience.

The SummaryScreen and QuestionScreen layouts were altered multiple times throughout the development to improve readability, spacing, and usability. Commits such as [00365c8](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/00365c8) and [f096765](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/f096765) introduced additional UI improvements to spacing, card layout and screen layout. Compose preview was used for each screen to ensure that any changes could be visually tracked instead of loading the emulator every time a change was made. Effectively reducing development speed and simplifying testing.

---

# ROOM Database and Extension 2

Extension 2 required all completed quizzes to be stored in a ROOM database and accessed through a new quiz history feature. This history feature needed to display the quiz topic, the date of completion, and the score, along with a topic filtering system that allows the user to view the selected answers and their correctness for each previous quiz attempt.

QuizAttempt was created in MainActivity to store quiz data: topic, score, quiz date, and results (commits [ad88b71](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/ad88b71), [294a9c3](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/294a9c3) and Figure 8). This was later moved into the data package to improve code organisation and to ease project structure management (commit [b7fa12c](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/b7fa12c)).

![Figure 8](./images/fig8.png)

*Figure 8 QuizAttempt data class: showing the variables stored.*

As the ROOM database development progressed, database support was added in commit [54deaa8](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/54deaa8), including configuration of the ROOM dependencies for permanent data storage. During this stage, issues were encountered with the ROOM compatibility and the JDK version being used in Android Studio. Because of this, the Java language level and the JVX toolchain were from Java 21 to Java 17. Additional ROOM and KSP dependencies were also added to support database integration. The compatibility issue was difficult to resolve, so AI assistance was used to identify the issue and the correct configuration changes needed.

The ROOM database responsible for tracking the quiz history was implemented in commit [597e1fc](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/597e1fc), which included the layer that would store the quiz attempts between sessions. The QuizAttempt table was altered in commit [5ce84e8](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/5ce84e8), where ROOM annotations such as @Entity and @PrimaryKey(autogenerate=true) were added so the data class could act as a ROOM database entity, allowing quiz attempts to be stored permanently. The @PrimaryKey annotation is how the ROOM database identifies each quiz attempt.

To allow quiz attempts to be inserted and retrieved using database queries rather than manually handling SQL operations, A DAO (Data Access Object) was implemented to manage interaction with the ROOM database. The DAO also allowed quiz history to be ordered by date and allowed the UI to update automatically when the quiz history changed. This was done using Flow (Figure 9).

The QuizHistoryScreen was created in commits [b5cbfd0](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/b5cbfd0), [67d27ad](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/67d27ad) and [f17578d](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/f17578d). The QuizHistoryScreen displays all previous quiz attempts and allows users to review individual quiz attempts. Additional navigation and detail view were implemented through the PastQuizView screen in commits [009bef2](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/009bef2), [682afeb](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/682afeb) and [79d6692](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/79d6692). This allowed users to review previously answered questions, score and answer correctness.

A drop-down filter was implemented in commit [d25864c](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/d25864c), which allowed users to filter quiz attempts by topic. Each topic only becomes available upon completion of a quiz on that topic. The filter ability allows users to locate previous tests quickly and more efficiently.

![Figure 9](./images/fig9.png)

*Figure 9 DAO query retrieving quiz attempts ordered by date using Flow.*

---

# ViewModel and Lifecycle Handling

As the application became more complex, the ViewModel was introduced in commit [d25864c](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/d25864c) to better manage quiz history data and to separate UI and application logic. A QuizViewModel was created to manage quiz history operations and move the database away from the composable screens. Before this, the composable directly interacted with the DAO and the ROOM database inside MainActivity, see Figure 10

![Figure 10](./images/fig10.png)

*Figure 10: Direct DAO database insertion previously handled inside MainActivity before ViewModel implementation.*

MainActivity was updated to use quizViewModel: QuizViewModel = viewModel(), and history data was collected using:

```kotlin
val historyItems by quizViewModel.allHistory.collectAsState(initial = emptyList())
```

which allowed Compose to see changes in the quiz history and update the QuizHistoryScreen when a new attempt has been added to the database.

Using model-improved lifecycle handling, the data was able to survive configuration changes such as screen rotation, preventing unnecessary database reloads and reducing the risk of UI state being lost. This also reduced unnecessary processing and memory usage on resource-restrained services.

---

# GitHub Workflow and Development Process

GitHub was used to manage the development process and document the application's progress via regular commits. Commits were used after each main task was completed to aid in tracking new features, UI changes and debugging. This allowed development to proceed despite critical issues that would have otherwise made the application unusable, as rollback points were always available to ensure development could be rolled back to the last working point.

Commit messages were auto-generated as they contained much useful information which described exactly what happened between each commit. This enables documenting the project’s development timeline and auto-generating commit messages, making commits easier to understand when reviewing the repository.

---

# Use of AI During development

AI was used in both the development of the application and the learning process throughout the project. AI tools were used to aid with debugging, problem solving, understanding Android concepts and development of some complex parts of the application. AI was used for quiz logic, ROOM database implementation, ViewModel functionality, UI design choices, and Gradle configuration fixes.

One of the main issues AI supported was the resolution of the compatibility issues between ROOM, Gradle and the JDK version being used, as this issue was difficult to diagnose; therefore, AI was used to debug the code and identify the necessary dependencies and configuration changes needed for the application to run.

All AI-generated code needed to be tested and, if necessary, updated to ensure it worked with the application before final integration. Although AI tools were used throughout this project, the development process, decisions, and integration were undertaken manually; other avenues, such as internet searches and documentation review, were explored before AI was used.

---

# Challenges Encountered

Challenges were encountered throughout the development of the application, especially as the application became large and complex. One of the main challenges was managing navigation and application state as multiple screens and quiz features were being added. Navigation was originally controlled using screen state variables and when statements in MainActivity.kt, but as this grew, it became difficult to manage, which was when it was realised that a NavHost and Nav controller needed to be utilised.

Implementing the ROOM database and compatibility between ROOM, Gradle, and the JDK versions was the biggest challenge. The application had build issues and dependency issues which prevented the application from compiling. Resolving this issue required adjustments to the JVM toolchain, Gradle dependencies and ROOM configuration (commits [54deaa8](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/54deaa8), [5ce84e8](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/5ce84e8), [4c308c7](https://github.com/comp-bkt/dma-portfolio-exercises-2026-Kylesuthers/commit/4c308c7)). This challenge was beyond anything experienced previously, so special support was sought, and with the use of AI and this special support, the changes were made that made the application compile again.
Challenges were encountered at the end of development during the final UI testing. The QuestionScreen would go blank, and the application would freeze upon device rotation. To resolve this behaviour, scrolling was implemented in the QuestionScreen and HomeScreen to ensure the application didn’t encounter rendering issues again. GitHub version control presented a challenge after the previous commit history unexpectedly disappeared from the repository, despite the files remaining intact and up-to-date locally. A new branch, studentappV2, was created to preserve the remaining commit history and allow development to continue.
