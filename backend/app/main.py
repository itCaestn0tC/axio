from fastapi import FastAPI
from app.routers import proof, generator

app = FastAPI()

app.include_router(proof.router)
app.include_router(generator.router)

@app.get("/")
def index():
    return {"Axio Backend": "Running"}
