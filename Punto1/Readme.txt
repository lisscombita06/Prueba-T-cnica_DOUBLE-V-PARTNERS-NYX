Antes de ejecutar las pruebas, es necesario tener instalado **K6**.

En Windows (PowerShell):
```powershell
choco install k6


##### Simula 150 usuarios concurrentes durante 2 minutos (prueba de carga).
cd "Prueba Tecnica\Punto1\k6"
k6 run test_carga.js


##### Escala usuarios de 100 a 1000 en intervalos de 150
cd "Prueba Tecnica\Punto1\k6"
k6 run test_estres.js


Los resultados se muestran en la terminal.

