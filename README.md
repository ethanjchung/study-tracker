# "Locked In" Tracker
## A Studying Tracker Game With Friends

A **Study Tracker Game** to track how long you study each day, and compare your studying time against your friends! This application will track study sessions, each with details such as subject, duration, time, and location. Each sessions will be stored per each user, which can calculate statistics like total hours studied, most active subjects, or longest study streaks, and average studying done per day.  While also tracking your study habits, this application will feature leaderboards comparing friends' daily and weekly totals.

### Why Use This Application?
- Encourages study habits, discipline, and motivation
- Fun way to study with your friends
- Can keep your friends accountable about their studying habits

### Target Audience:
This project is targeted towards friends in university or high school who want to see an analysis of their studying and comparing it with one another. It is a fun and rewarding way to get more studying done!

### Idea Behind This Application:
This idea was founded when my friends and I were studying together, and we got into an argument about who spends the
most time studying in the group. So I decided to track our studying for a week, but realized that logging and calculating hours 
studied everyday into an excel spreadsheet was too much work.

### User Stories:
- As a user, I want to be able to create a study session
- As a user, I want to be able to add the amount of hours studied, the subject(s) of what I studied, what time I studied at, and the location of where I studied into my study session
- As a user, I want to be able to view my average hours studied per day
- As a user, I want to be able to see my most studied subject
- As a user, I want to be able to see the location of where I study the most frequent
- As a user, I want to be able to view a leaderboard showing who studied the longest out of my friends and I
- As a user, I want to have the option to be able to to save all my study sessions and users to file
- As a user, I want to have the option to reload all my saved study sessions and users from file

### Instructions for End User:
- You can view the panel that displays the study sessions that have already been added to the user by selecting the user on the left hand panel.
- You can generate the first and second actions "create a study session and add amount of hours studied, the subject(s) of what I studied, etc." by clicking the clicking the "Add Session" button on the buttons panel, then follow the instructions given.
- You can generate the third action "view my average hours studied per day" by clicking the "Stats" button on the buttons panel, which will show you your average hours, as well as total hours studied.
- You can generate the fourth action "view my most studied subject" by clicking the "Top Subject" button on the buttons panel, which shows your top subject, as well as how many hours you have studied that subject.
- You can generate the fifth action "location where I study the most frequent" by clicking the "Top Location" button on the buttons panel, which shows your most frequent location, including how many sessions you had at that location.
- You can generate the sixth action "view a leaderboard" by clicking the "Leaderboard" button on the buttons panel, which shows a rank of all users by total hours studied.
- You can locate my visual component when you run the application, as my visual component is a Splash Screen at the start of the application.
- You can save the state of my application by clicking the "Save" button on the buttons panel. This will automatically save all users and all study sessions for those users.
- You can reload the state of my application by clicking the "Load" button on the buttons panel. This will automatically load all users and study sessions from previous save. Although, my application auto-reloads the previous save on start!

### Phase 4: Task 2
A representative example of the log of events when the StudyTracker runs:

Fri Nov 28 00:19:45 PST 2025
Added user: Bob @bob123

Fri Nov 28 00:19:54 PST 2025
Added user: Ethan @ethanchung

Fri Nov 28 00:20:16 PST 2025
Added user: Paul @paulcarter

Fri Nov 28 00:20:40 PST 2025
Added new study session for Bob (@bob123) at IKB Library

Fri Nov 28 00:21:16 PST 2025
Added new study session for Bob (@bob123) at Life Building

Fri Nov 28 00:22:11 PST 2025
Added new study session for Ethan (@ethanchung) at ICICS Building

Fri Nov 28 00:22:36 PST 2025
Added new study session for Paul (@paulcarter) at Life Building

### Phase 4: Task 3
If I had more time to work on my project, the main refactoring I would focus on would be to improve the balance between the model and the UI classes. Currently, the GUI is responsible for managing Swing components, handling user interactions, JSON, and includes helper methods for User readability. This makes the class quite large and assigns it too many responsibilities, making the GUI harder to read and more difficult to find errors. 

The main component I would refactor would be the helper methods for statistics and analysis of each user. Currently, methods like computing average study hours, top subjects, and top locations are implemented in the GUI instead of in the model. Moving this logic into helper classes in the model package would reduce coupling, duplication, and improve code readability. Also, it would help distribute responsibilities more evenly across the project and make the system easier to maintain and extend in the future.


