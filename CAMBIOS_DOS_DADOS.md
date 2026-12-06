# Documentación de cambios: Lanzar dos dados simultáneamente

Este documento resume los cambios realizados en `app/src/main/java/net/ivanvega/diceroller2026b/MainActivity.kt` para mostrar y lanzar dos dados independientes al presionar el botón, siguiendo la indicación de extraer la selección aleatoria de imagen a una función privada `getRandomDiceImage()`.

---

## 1. Función privada `getRandomDiceImage()`

Se creó la función privada solicitada que genera un número aleatorio entre `1` y `6` y devuelve el **ID del recurso Drawable** (`Int`) correspondiente:

```kotlin
private fun getRandomDiceImage(): Int {
    return when ((1..6).random()) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }
}
```

### ¿Por qué conviene hacerlo así?
- **Reutilización:** Evita repetir el bloque `when` para cada dado.
- **Encapsulación:** La lógica de elegir una cara aleatoria y mapearla a un `R.drawable.dice_*` queda en un único lugar.
- **Independencia:** Cada llamada a `getRandomDiceImage()` ejecuta `(1..6).random()`, por lo que llamar la función dos veces produce resultados independientes para cada dado.

---

## 2. Dos variables de estado independientes en `DiceWithButtonAndImage`

Antes existía un único estado `result`:

```kotlin
var result by remember { mutableStateOf(0) }
```

Ahora se reemplaza por dos estados separados que guardan directamente el ID del drawable de cada dado:

```kotlin
var diceImage1 by remember { mutableIntStateOf(getRandomDiceImage()) }
var diceImage2 by remember { mutableIntStateOf(getRandomDiceImage()) }
```

### Detalle importante sobre Jetpack Compose
- Se usa `remember { mutableIntStateOf(...) }` para que:
  1. `getRandomDiceImage()` solo se ejecute la primera vez que se crea el composable (inicialización) y cuando el usuario presione el botón.
  2. Si ocurre una recomposición por otro motivo (por ejemplo, al escribir en el `TextField`), los dados **no** cambien de valor accidentalmente.
- `mutableIntStateOf` es la versión optimizada para valores `Int` (como los IDs de recursos `R.drawable.*`), evitando el boxing innecesario de `mutableStateOf<Int>`.

---

## 3. Mostrar ambos dados lado a lado con `Row`

En lugar de un solo `Image`, se colocaron dos `Image` dentro de un `Row` con separación de `16.dp`:

```kotlin
Row(
    horizontalArrangement = Arrangement.spacedBy(16.dp)
) {
    Image(
        painter = painterResource(id = diceImage1),
        contentDescription = getDiceContentDescription(diceImage1),
    )
    Image(
        painter = painterResource(id = diceImage2),
        contentDescription = getDiceContentDescription(diceImage2),
    )
}
```

También se agregó la función auxiliar `getDiceContentDescription(imageResource: Int)` para mantener una descripción accesible (`"1"` a `"6"`) acorde al drawable actual de cada dado.

---

## 4. Actualizar ambos dados al presionar el botón

Dentro del `onClick` del `Button`, se invoca `getRandomDiceImage()` una vez para cada dado:

```kotlin
Button(onClick = {
    diceImage1 = getRandomDiceImage()
    diceImage2 = getRandomDiceImage()
    Log.d(
        "XXXMainActivity",
        "Button Clicked: dado1=${getDiceContentDescription(diceImage1)}, dado2=${getDiceContentDescription(diceImage2)}"
    )
}) {
    Text(text = stringResource(R.string.roll))
}
```

Cuando el usuario presiona el botón:
1. Se asigna un nuevo drawable aleatorio a `diceImage1`.
2. Se asigna un nuevo drawable aleatorio a `diceImage2`.
3. Compose detecta el cambio en ambos estados y recompone las dos imágenes al mismo tiempo.

---

## 5. Imports añadidos

Se añadieron los siguientes imports en `MainActivity.kt`:
- `androidx.compose.foundation.layout.Arrangement`
- `androidx.compose.foundation.layout.Row`
- `androidx.compose.runtime.mutableIntStateOf`
