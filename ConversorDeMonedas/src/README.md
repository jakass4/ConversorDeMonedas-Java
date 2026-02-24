# 💱 Conversor de Monedas en Java

Proyecto desarrollado en Java que consume la API ExchangeRate para obtener tasas de cambio en tiempo real.

---

## 📌 Descripción

El programa permite:

- Ingresar una moneda base (ej: USD)
- Consumir una API REST
- Analizar respuesta JSON
- Mostrar resultados en tabla
- Filtrar monedas específicas

---

## 🛠 Tecnologías utilizadas

- Java 17+
- Gson
- HttpURLConnection
- API ExchangeRate

---

## 📂 Estructura del Proyecto

```
src/
 ├── Main.java
 ├── ApiService.java
 └── MonedaResponse.java
```

---

## 🚀 Cómo ejecutar

1. Clonar el repositorio
2. Abrir en IntelliJ IDEA
3. Agregar tu API KEY en ApiService
4. Ejecutar la clase Main

---

## 🔑 Configuración de API

En ApiService.java reemplazar:

```java
private static final String API_KEY = "TU_API_KEY_AQUI";
```

Por tu clave personal.

---

## 🧠 Conceptos aplicados

- Programación Orientada a Objetos
- Consumo de APIs
- Manejo de JSON
- Uso de Map en Java

---

## 👨‍💻 Autor

Proyecto realizado como práctica de desarrollo en Java.