# Phase - 1 
- This Phase involves learning API Development in Go lang.
- The first step in this phase will be to make a running Go lang server.
	- For this first we made the standard Go lang project structure which is
	#### Project Structure

	```
	├── cmd
	│   └── api
	│       └── main.go
	├── internal/ (All the business logic, entities, etc. go in this directory)
	│
	├── go.mod
	└── go.sum
	```
	- In this the second thing was to go to main.go and start an HTTP server on localhost by first importing the "net/http" package and then using the `http.ListenAndServe()` function (and checking the returned error with `log/slog` + `os.Exit(1)`).
- The second step was to add a `GET /health` API
	- For this in main.go we registered an `http.NewServeMux()`, registered `GET /health`, and updated it to return JSON with `Content-Type: application/json` using `encoding/json`.
- The third step was to organize code into `internal/` packages
	- Moved the health-check entity (`HealthCheck` struct with JSON tags) and handler (`HealthCheckService`) into `internal/health-check/` (`HealthCheckEntity.go` and `HealthCheckService.go`) and imported them into `main.go`.
- The fourth step was to build the `tasks` endpoints (initially in-memory)
	- Created `internal/tasks/TaskEntity.go` defining the `Task` struct with JSON tags.
	- Added `GET /tasks` (`GetTasks.go`) to return a JSON slice of tasks.
	- Added `POST /add-task` (`CreateTask.go`) to decode JSON from `r.Body` via `json.NewDecoder` (`400 Bad Request` on invalid input, `201 Created` on success).
	- Added `GET /tasks/{id}` (`GetTaskById.go`) using `r.PathValue("id")` and `strconv.Atoi` (`400` on invalid ID, `404` when not found).
- The fifth step was to connect a SQLite database
	- Installed `modernc.org/sqlite` (`go get modernc.org/sqlite`).
	- Created `internal/db/db.go` with `InitDB()` using `database/sql` (`sql.Open`, `db.Ping()`, and `db.Exec` for `CREATE TABLE IF NOT EXISTS tasks`), and wired `defer database.Close()` in `main.go`.
- The sixth step was to add dependency injection and migrate CRUD to SQLite
	- Created `TaskHandler` (holding `*sql.DB`) and `NewTaskHandler` constructor in `internal/tasks/TaskHandler.go`.
	- Converted `GetTask` (`db.Query` + `rows.Next()` + `rows.Scan`), `CreateTask` (`db.Exec` + `LastInsertId()` + title validation), and `GetTaskById` (`db.QueryRow` + `sql.ErrNoRows`) into methods on `*TaskHandler`.
	- Added `PUT /tasks/{id}` (`UpdateTask.go`) and `DELETE /tasks/{id}` (`DeleteTask.go`) using `db.Exec` + `RowsAffected()`, and wired all routes to `taskHandler` in `main.go`.