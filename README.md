# no-push n_2_

Klientowy mod do Minecrafta (**Fabric 1.21.4**), który blokuje odpychanie Twojej postaci (i wypychanie z bloków)
przez innych graczy i moby. Dzięki temu rzucanie pereł Endu nie jest zaburzane przez tłok.

## Funkcje
- brak odpychania przez graczy i moby,
- brak wypychania z bloków,
- perła trafiająca w blok teleportuje Cię w jego głąb (działa na własnym świecie / singleplayer; na serwerze teleportację liczy serwer).

## Wymagania
- Minecraft 1.21.4
- [Fabric Loader](https://fabricmc.net/use/) 0.16+
- [Fabric API](https://modrinth.com/mod/fabric-api)

## Instalacja
1. Pobierz `.jar` z zakładki **Releases** (albo z artefaktów w **Actions**).
2. Wrzuć do `.minecraft/mods`.

## Budowanie lokalnie
Wymagana Java 21 (Gradle wrapper jest w repo):

```bash
./gradlew build      # Windows: gradlew.bat build
```

Wynik: `build/libs/nopush_n_2_-1.0.0.jar`

## Uwaga
Na wielu serwerach mod blokujący odpychanie może być uznany za cheat (antykonwencjonalna
zmiana kolizji po stronie klienta). Używaj na własnym świecie lub tam, gdzie masz zgodę administracji.

## Licencja
MIT
