import sqlite3
from app.schemas.task import TaskResponse

def get_task(connection: sqlite3.Connection, task_id: int) -> TaskResponse | None:
    cursor = connection.execute(
        """
        SELECT id, title, description, status
        FROM tasks
        WHERE id = ?
        """,
        (task_id,),
    )
    row = cursor.fetchone()
    if row is None:
        return None
    return TaskResponse(**dict(row))