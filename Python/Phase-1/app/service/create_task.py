import sqlite3
from app.schemas.task import TaskCreate, TaskResponse


def create_task(connection: sqlite3.Connection, task: TaskCreate) -> TaskResponse:
    cursor = connection.execute(
        """
        INSERT INTO tasks (title, description, status)
        VALUES (?, ?, ?)
        """,
        (task.title, task.description, task.status),
    )
    connection.commit()

    return TaskResponse(
        id=cursor.lastrowid,
        title=task.title,
        description=task.description,
        status=task.status,
    )