# Proverbes en images (kevrebus)

Rébus en images pour retrouver des mots, puis de vrais proverbes. On lit les dessins à voix haute
(un chat, un pot : « chapeau »), puis on touche les tuiles qui forment la réponse, case après case.
Les lettres et les nombres parlent aussi (K + C = « cassé », 100 = « cent »). Chaque proverbe trouvé
livre son sens et son origine. Baba Hou, le hibou lettré, guide la partie.

« Proverbes en images » est un nom de travail : le nom public reste à choisir.

**Android** : [télécharger la dernière version](https://github.com/YANKAMKEVIN/kevrebus/releases/latest/download/kevrebus.apk)

## Le parti pris

Le genre est dominé par des jeux bien faits mais plombés par la publicité. Celui-ci est aussi soigné
et plus juste :

- aucune publicité, aucun achat, pas de vies, pas d'attente, pas de compte, pas de connexion ;
- annuler, l'indice et vider les cases sont gratuits et sans limite ;
- l'indice explique d'abord comment lire les dessins, puis donne le morceau si on redemande ;
- une réponse fausse montre les morceaux à revoir (une croix, pas seulement du rouge) et se corrige
  d'un toucher ;
- les proverbes sont de vrais proverbes, avec un sens et une origine vérifiés : quand l'origine est
  inconnue, le jeu le dit plutôt que d'en inventer une.

Contenu : 120 rébus en 6 mondes de 20 (les 4 premiers niveaux apprennent le jeu par l'action, une
chose à la fois) : 40 mots-rébus, puis 80 proverbes, de plus en plus de tuiles leurres. Après le
niveau 120, le chemin continue sans fin avec une autre donne. Un coffre toutes les 10 victoires
(une page du carnet des proverbes), des nouveautés annoncées à l'avance, et un proverbe du jour, le
même pour tous, qui fait grandir une série.

## L'identité : « Cahier d'écolier »

L'interface est un cahier d'écolier : page à réglure Seyès et marge rouge, encre violette du
stylo-plume, rouge de la correction (#F8F6EE, #5B3FA0, #C7372F, #8DB7E0). Le titre est écrit sur
l'étiquette de la couverture (« Matière, Nom, Classe »), en Schoolbell ; les intitulés sont soulignés à
la règle ; les boutons sont des étiquettes de cahier aux coins creusés, les icônes des cases ; la
consigne est écrite sur la page ; gomme, crayon et éponge remplacent les ronds d'outils ; les étoiles
sont des tampons rouges, suivis de la mention du maître (« Bien », « Très bien »). Le bouton principal
dit « Écrire », et la plume, au repos, écrit encore (le mouvement s'arrête quand le système demande
moins d'animations). L'habillage est dans `ui/cahier/` et se branche sur le gabarit commun par
`GameSkin` (`kit/ui/skin`) ; les contrastes sont vérifiés par `CahierPaletteTest` (moteur).

## Architecture

Kotlin Multiplatform et Compose Multiplatform : une seule base de code pour Android et iOS.

| Module | Rôle |
| --- | --- |
| `kit:core` | Socle réutilisable, Kotlin pur : hasard reproductible, sauvegarde versionnée, pile d'écrans |
| `kit:ui` | Socle réutilisable, Compose : vibrations, sons, stockage, retour, veille |
| `core` | Le jeu en Kotlin pur : rébus et dessins (en données), phonétique, règles, donne des tuiles, campagne, sauvegarde, géométrie et scène animée, déroulé d'une partie |
| `composeApp` | Le jeu à l'écran : ViewModels, navigation, interface Compose partagée |
| `androidApp` | Coquille Android |
| `iosApp` | Coquille iOS (projet Xcode généré par XcodeGen) |

Les règles ne connaissent ni l'écran ni l'horloge. La scène (`core/scene`) est une frise chronologique
en Kotlin pur que l'écran lit à chaque image : le plateau ne redessine que pendant une animation.
Tous les rébus sont vérifiés dans les tests : les dessins lus à voix haute donnent bien la réponse,
chaque piège n'est pas une réponse, chaque donne contient les tuiles de la réponse, et chaque plateau
tient sur un petit téléphone avec des cibles d'au moins 44 dp.

## Commandes

```bash
./gradlew ktlintCheck detekt                       # style et analyse
./gradlew :kit:core:jvmTest :core:jvmTest          # moteur (contenu, règles, campagne, sauvegarde, scène)
./gradlew :core:koverVerify                        # couverture du moteur (90 % au moins)
./gradlew :composeApp:desktopTest                  # présentation, palette, parcours d'interface complet
./gradlew :composeApp:run                          # le jeu dans une fenêtre de bureau
./gradlew :androidApp:assembleDebug                # APK de développement
python3 outils/sons.py                             # régénère la banque de sons (synthèse, déterministe)
python3 outils/icone.py                            # régénère icônes et écrans de démarrage
```

Sans SDK Android, seuls `kit:core` et `core` sont inclus : ils se compilent et se testent partout.

## Qualité

La CI bloque sur : ktlint, detekt, tests du moteur avec couverture, tests de présentation, parcours
d'interface complet sur bureau, APK signé et contrôlé (paquet, version, aucune permission réseau),
parcours instrumenté sur émulateur Android avec captures, puis compilation et démarrage sur simulateur
iPhone. Les contrôles d'ergonomie sont automatisés : un seul écran avant de jouer, premier geste en
moins de dix secondes, bouton principal sous le pouce, cibles d'au moins 44 dp, contraste des textes,
simulation des daltonismes.

Captures d'écran sans téléphone : `ScreenCapturesTest` (bureau) rend l'accueil, le carnet, les
réglages, un niveau, la pause, l'indice, l'échec et la victoire en téléphone debout (390 × 844 dp,
densité 2), couché et sur ordinateur, dans `composeApp/build/reports/captures`. Quand seuls les journaux
de la CI sont lisibles, lancer le travail « Captures dans le journal » (CI lancée à la main avec
`captures` = vrai ; les autres travaux ne partent pas), puis reconstruire les images :

```bash
gh api -X POST repos/yankamkevin/kevrebus/actions/workflows/ci.yml/dispatches -f ref=<branche> -F 'inputs[captures]=true'
gh api repos/yankamkevin/kevrebus/actions/jobs/<id>/logs > journal.txt
python3 outils/captures-du-journal.py journal.txt captures/
```

La version est dans le fichier `VERSION`. Pour signer l'APK avec la clé de Kevin, ajouter les secrets
`ANDROID_KEYSTORE_BASE64` et `ANDROID_KEYSTORE_PASSWORD` au dépôt ; sans eux, l'APK est signé avec une
clé de debug.

## Crédits

Police Schoolbell (Apache 2.0, `composeApp/licences/`) et Nunito (SIL Open Font License). Sons, musique, icône, hibou et pictogrammes créés
pour le jeu, par synthèse et dessin en code.
