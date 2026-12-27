from pydantic import BaseModel


class TaskCreate(BaseModel):
    title: str
    description: str | None = None
    status: bool = False


class TaskResponse(TaskCreate):
    id: int