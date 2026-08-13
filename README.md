# InterfazGraficaPrimefaces

Frontend en JSF (Jakarta Faces) + PrimeFaces que consume la API de proyectos y comentarios ([APIQuarkus](https://github.com/jairocodes/APIQuarkus)).

## Configuracion

La URL base de la API se lee de una variable de entorno, con `http://localhost:8081` como valor por defecto para desarrollo local:

| Variable | Descripcion | Default |
|---|---|---|
| `API_BASE_URL` | URL base de la API de comentarios/proyectos | `http://localhost:8081` |

## Ejecutar en local

Este es un proyecto `war` de Jakarta EE 10 (JSF + PrimeFaces). Se empaqueta con:

```shell script
./mvnw package
```

y se despliega el `.war` resultante en un servidor compatible con Jakarta EE 10 (por ejemplo Payara o WildFly).
