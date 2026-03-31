# 🏨 Hibernate & Postgres: Hotel Management

Just a backend project I put together to get my hands dirty with **Hibernate ORM** and **PostgreSQL**.
The main goal was to move away from basic console logic and handle real data persistence with a database.

###  Stuff I used
* **Java 17** (clean and simple)
* **Hibernate 6.x** (the core of the project)
* **PostgreSQL** (local DB)
* **Maven** for dependencies

###  What's inside?
It’s a standard **Layered Architecture** (Controller -> Service -> Repository). I didn't want to dump everything in one class, so it's all split up to keep it clean.

* **DB Relations:** Mostly focused on `@OneToMany` and `@ManyToOne` logic between Hotels and Rooms.
* **Data Persistence:** Full CRUD operations. You can create, find, update, and delete stuff from the DB.
* **Entity Mapping:** Used `@Embeddable` for the `Address` class inside `Guest` to keep the DB schema organized.
* **Session Handling:** Built a `HibernateUtils` singleton to manage the SessionFactory without making a mess.
* **Error Handling:** Added some custom exceptions like `HotelNotFoundException` so the app doesn't just crash when something goes missing.

###  How to run it
1. Make sure you have a Postgres DB named `368_hibernateProject`.
2. Check `hibernate.cfg.xml` and update your username/password.
3. Run `HotelManagementSystem.java`.

###  My Focus
I really wanted to understand how Hibernate manages sessions and how to properly map entities in a way that makes sense in a real DB.
It’s a CLI app, but the backend is built like a proper enterprise system.
