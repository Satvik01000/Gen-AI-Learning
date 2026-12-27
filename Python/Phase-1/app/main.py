from fastapi import FastAPI
from app.routers.health import api_router

app = FastAPI()
app.include_router(api_router)