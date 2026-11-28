#!/usr/bin/env python3
"""Ejecuta los mismos 18 casos sin Android SDK ni JUnit. No sustituye Gradle."""
from pathlib import Path
import tempfile, subprocess
p=Path(__file__).resolve().parents[1]
s=p/'app/src/main/java/com/example/ruralsos/refactor/sos'
t=p/'app/src/test/java/com/example/ruralsos/refactor/sos'
with tempfile.TemporaryDirectory() as tmp:
    d=Path(tmp); stub=d/'android/content/Context.java'; stub.parent.mkdir(parents=True)
    stub.write_text('package android.content; public abstract class Context {}')
    sources=[stub, *(s/(n+'.java') for n in ('CanalEnvioSOS','GestorEnvioSOS','ResultadoEnvioSOS','SosMessageBuilder')), t/'CasosRegresionV2.java', p/'tools/VerificadorV2.java']
    subprocess.run(['javac','--release','17','-encoding','UTF-8','-d',tmp,*map(str,sources)],check=True)
    subprocess.run(['java','-cp',tmp,'VerificadorV2'],check=True)
