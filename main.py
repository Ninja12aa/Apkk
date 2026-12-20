"""Backend FastAPI del Monedero Naranja. Sin login, sin base de datos, sin guardar nada.

Ejecutar:  uvicorn main:app --host 127.0.0.1 --port 8000
Variables: LACOMER_TOKEN, LACOMER_APPKEY, LACOMER_APPTOKEN (solo en el servidor)
"""
from pathlib import Path

from fastapi import FastAPI, HTTPException
from fastapi.exceptions import RequestValidationError
from fastapi.responses import FileResponse, JSONResponse
from pydantic import BaseModel, Field
from starlette.concurrency import run_in_threadpool

import lacomer_client as lc

QR_TTL = 25
app = FastAPI(title="Monedero Naranja", docs_url="/api/docs", redoc_url=None)


class Cuenta(BaseModel):
    id_user: int = Field(gt=0)


class Monedero(Cuenta):
    numero_monedero: str = Field(pattern=r"^\d{8,25}$")


@app.exception_handler(HTTPException)
async def _err(_, e: HTTPException):  # el HTML lee "mensaje"
    return JSONResponse({"mensaje": e.detail}, status_code=e.status_code)


@app.exception_handler(RequestValidationError)
async def _val(_, e):
    return JSONResponse({"mensaje": "Datos inválidos (revisa el ID y el número de monedero)"}, status_code=400)


async def upstream(fn, *a):
    try:
        return await run_in_threadpool(fn, *a)
    except lc.UpstreamError as e:
        raise HTTPException(502, f"La Comer: {e}")
    except KeyError as e:
        raise HTTPException(500, f"Falta configurar {e.args[0]} en el servidor")


@app.post("/api/monedero/consulta-monederos")
async def consulta_monederos(b: Cuenta):
    ms = await upstream(lc.consulta_monederos, b.id_user)
    if not ms:
        raise HTTPException(404, "No se encontró ningún monedero para ese ID")
    m = next((x for x in ms if x.get("favorito")), ms[0])
    return {"numero_monedero": m["numeroMonedero"]}


@app.post("/api/monedero/consulta-saldo")
async def consulta_saldo(b: Monedero):
    rows = await upstream(lc.consulta_saldo, b.id_user, b.numero_monedero)
    saldo = next((r["saldo"] for r in rows if r.get("tipo") == 1), 0)
    timbres = next((r["saldo"] for r in rows if r.get("tipo") == 2), 0)
    return {"saldo": saldo, "timbres": int(timbres), "tarjeta": f"{b.numero_monedero} - Digital"}


@app.post("/api/monedero/generar-qr")
async def generar_qr(b: Monedero):
    return {"qr": await upstream(lc.pagar, b.id_user, b.numero_monedero), "expira_en": QR_TTL}


@app.get("/")
async def index():
    return FileResponse(Path(__file__).parent / "static/index.html")
