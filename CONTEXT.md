# Contexto y Glosario

Vocabulario común del proyecto TVMaze. Se usa de forma consistente en código, UI y documentación.

## Glosario

### Serie (`Show`)
Programa o serie de televisión devuelto por la API pública de TVMaze (`https://api.tvmaze.com`). Incluye identificador único, título, imagen, puntuación media, géneros, estado de emisión, año de estreno y sinopsis en texto plano.

### Consulta normalizada (`NormalizedQuery`)
Texto introducido por el usuario en la barra de búsqueda tras eliminar espacios sobrantes en los extremos y pasarlo a minúsculas (`trim().lowercase()`). Se usa como clave de caché para evitar duplicados equivalentes (por ejemplo `"Breaking "` y `"breaking"`).

### Entrada de caché (`CacheEntry`)
Resultado de una búsqueda guardado en memoria junto a su instante de almacenamiento. Es válida mientras no haya superado el TTL configurado (3 minutos).

### TTL (*Time To Live*)
Tiempo máximo de vigencia de una entrada en memoria (3 minutos por defecto). Superado ese límite, la entrada se considera expirada y la siguiente búsqueda vuelve a consultar red.

### Error de sincronización
Fallo de red o de API que ocurre durante una nueva búsqueda cuando la pantalla ya muestra resultados previos. En lugar de vaciar la pantalla, se mantienen esos resultados y se muestra un aviso inferior con acción de reintento.

### Transición Hero
Animación de elemento compartido (*shared element transition*) que conecta el póster de una tarjeta de la búsqueda con el póster principal de la pantalla de detalle.

## Términos descartados o ambiguos

### Película / Contenido audiovisual
Usar **Serie (`Show`)**. TVMaze cataloga series y programas de TV, no películas de cine.

### Base de datos / Persistencia local
Usar **Caché en memoria**. El alcance no incluye almacenamiento en disco ni Room.

### Filtro local
Usar **Búsqueda remota (con caché)**. El campo de texto consulta la API de TVMaze (o la caché vigente por consulta), no filtra una lista descargada al inicio.
