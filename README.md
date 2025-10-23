1. Introduction
UIUVerse is a university social collaboration platform that connects students, faculty, and alumni of  United International University.
The system allows users to share ideas, post in forums, send messages, create polls, and manage events, all within a single, secure university-based network.
It serves as an academic-social bridge, helping the entire UIU community interact productively without relying on external platforms.

a. Objective
The objective of UIUVerse is to create a central digital space for all members of the UIU ecosystem — students, faculty, and alumni — to:
•	Share knowledge and opportunities
•	Discuss academic and non-academic topics
•	Connect through real-time chat and discussion forums
•	Access university announcements, events, and career updates
It aims to reduce fragmentation between departments and roles by offering a unified, structured environment.

b. Background and Motivation
Students and alumni often communicate through disconnected tools like Facebook or WhatsApp, leading to information loss, distractions, and poor coordination.
Meanwhile, faculty announcements or event notifications rarely reach all intended audiences effectively.
We wanted to design a dedicated internal platform that mirrors the best of social media but remains academic, secure, and distraction-free — a place where faculty can post events, alumni can offer mentorship, and students can share experiences and opportunities.


2. Project Description
UIUVerse is built as a JavaFX desktop application following the MVC (Model-View-Controller) architecture.
It uses Java Sockets for real-time communication and MySQL as the database.
The UI is designed using SceneBuilder with CSS theming inspired by UIU brand color — orange.

Core Features
i. User Authentication
•	Users can register and log in securely using BCrypt password hashing.
•	Supports role-based access control (Student, Faculty, Alumni, Admin).
•	Each user has a personal profile and editable avatar.



  





ii. Home (Dashboard)
•	Displays Welcome message, user info, and live Shoutbox chat for all members.
•	Shows the active campus poll (only Admin can create polls; all users can vote).
•	Poll results show real-time percentage bars and vote counts.
•	Admin can also view poll history.



 









iii. Forum
•	Forum with categories like Tech, Gaming, Stories, Buy & Sell.
•	Users can post new topics and reply in threaded discussions (Reddit-style nested comments).
•	Posts can be upvoted or downvoted, influencing user reputation.
•	Admins can lock, edit, or delete posts.



 










iv. Inbox (Private Chat)
•	Real-time person-to-person chat built using Java Sockets.
•	Users can search and start new conversations.
•	Messages are stored in conversations table with message history visible on reload.
•	Includes read/unread message handling.



 











v. Announcements
•	Faculty and Admin can post academic announcements (e.g., deadlines, results, seminars).
•	Students can view all announcements in chronological order.
•	Each new announcement triggers a real-time notification.













vi Events
•	Faculty and Admin can create upcoming university events.
•	Each event includes title, date, location, and description.
•	All users can view event details and receive a push notification when created.




 











vii. Career Corner
•	Admin, Faculty, and Alumni can post job openings with fields like:
o	Job Title, Company Name, Location, Type (Full-time/Part-time), Description, and Application Link.
•	Students can view and apply.


 










viii. Alumni Network
•	Alumni can create detailed profiles with experience, mentorship availability, and skills.
•	Students can browse alumni profiles and send mentorship requests.
•	Alumni can accept/reject mentorship invitations, which updates notifications in real time.



 










ix. Faculty Panel
•	Faculty can create and manage courses.
•	Students can join as participants for each course discussion or activity.



 













x. Activities
•	Shows all recent user actions:
o	Posts made
o	Messages sent
o	Poll votes
o	Shoutbox messages
•	Acts as a personal activity tracker.



 








xi. Notifications
•	Displays real-time notifications for:
o	New messages
o	New events or announcements
o	Poll updates
o	Mentorship actions
•	Uses NotificationRuntime to update badge count live.




 








xii. Profile & Settings
•	Displays user’s personal information and profile picture.
•	User can edit name, email, avatar (from device), and password.
•	Includes dark/light mode toggle and logout button.

  



3. System Design and Architecture
•	Language: Java (JDK 21)
•	Framework: JavaFX
•	Architecture: MVC
•	Database: MySQL (XAMPP / phpMyAdmin)
•	Networking: Java Sockets for Chat & Realtime Features
•	Security: BCrypt Password Hashing
•	UI Tools: SceneBuilder, CSS Styling


4. Future Works
•	Implement full real-time notifications via socket push.
•	Add mobile companion app for Android.
•	Integrate AI-based career suggestions for students.
•	Enable group video chat and file uploads in the forum.
•	Introduce analytics dashboard for Admin (active users, top posts, etc.).

5. Conclusion
UIUVerse successfully connects students, faculty, alumni, and admin under one digital ecosystem.
It merges social interaction with academic productivity, offering structured communication, collaboration, and event participation.
The platform reflects how technology can enhance educational engagement and university community building.
With features like real-time chat, discussion forums, announcements, polls, and mentorship, UIUVerse aims to grow into a complete digital hub for UIU and set an example for other universities.
