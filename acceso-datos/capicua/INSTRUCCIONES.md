# Programa Capicua

Este proyecto contiene tres programas Java:

- `Capicua`: lee un dato por la entrada estandar y muestra si es capicua.
- `EjecutaCapicua`: ejecuta `Capicua`, lee el dato por teclado y muestra la salida por pantalla.
- `EjecutaCapicuaFichero`: ejecuta `Capicua`, obtiene la entrada desde un fichero y guarda la salida de error en otro fichero.

## Compilacion

Desde la carpeta del proyecto:

```powershell
javac -d out src\*.java
```

## Ejecucion y pruebas

Ejecutar directamente `Capicua`:

```powershell
echo 121 | java -cp out Capicua
echo 123 | java -cp out Capicua
echo abc | java -cp out Capicua
```

Ejecutar `EjecutaCapicua` con entrada por teclado:

```powershell
java -cp out EjecutaCapicua
```

Ejecutar `EjecutaCapicuaFichero` con entrada desde fichero y errores redirigidos:

```powershell
Set-Content entrada.txt 1221
java -cp out EjecutaCapicuaFichero entrada.txt errores.txt
```

Prueba de error redirigido:

```powershell
Set-Content entrada.txt abc
java -cp out EjecutaCapicuaFichero entrada.txt errores.txt
Get-Content errores.txt
```
