#!/usr/bin/env python3
"""Icône, écran de démarrage et visuels de Proverbes en images, dessinés en SVG puis rendus par Chromium.

    python3 outils/icone.py     # régénère les icônes Android et iOS (déterministe)

L'icône est Baba Hou, le hibou lettré mascotte (le même dessin que dans le jeu, voir
ui/components/Mascot.kt) : pas de texte, lisible à 48 px. `--saison` ajoute la variante de fin d'année.
"""
import json
import pathlib
import subprocess
import sys
import tempfile

from PIL import Image

ROOT = pathlib.Path(__file__).resolve().parent.parent
RES = ROOT / "androidApp/src/main/res"
IOS = ROOT / "iosApp/iosApp/Assets.xcassets"
VITRINE = ROOT / "vitrine"

INK = "#432818"
BODY = "#8A5A3B"
DARK = "#6B4129"
BELLY = "#E9CFA3"
FACE = "#F6E7C8"
GOLD = "#F6B92B"
GOLD_DEEP = "#C98207"
RED = "#C8372D"
GREEN = "#2E8B4A"
ACTION = "#0D7C74"
ACTION_LIGHT = "#39B3A8"


def baba_hou(saison: bool = False) -> str:
    """Baba Hou dans un repère de 100 x 100 (mêmes cotes que Mascot.kt, humeur joyeuse)."""
    eyes = "".join(
        f'<circle cx="{x}" cy="46" r="13" fill="{FACE}"/><circle cx="{x}" cy="46" r="5.500" fill="{INK}"/>'
        f'<circle cx="{x - 2}" cy="44" r="1.800" fill="#fff"/>'
        f'<circle cx="{x}" cy="46" r="10.500" fill="none" stroke="{INK}" stroke-width="2.400"/>'
        for x in (38, 62)
    )
    tassel = (
        f'<path d="M50 20L69 23L69 31" stroke="{GOLD}" stroke-width="1.800" fill="none" stroke-linecap="round"/>'
        f'<ellipse cx="69" cy="33" rx="2.200" ry="3" fill="{GOLD}"/>'
    )
    scarf = ""
    if saison:
        tassel = (
            f'<path d="M50 20L69 23L69 29" stroke="{GOLD}" stroke-width="1.800" fill="none" stroke-linecap="round"/>'
            f'<path d="M69 27l1.500 3.200 3.400.400-2.500 2.300.700 3.400-3.100-1.700-3.100 1.700.700-3.400-2.500-2.300 3.400-.400z" fill="{GOLD}"/>'
        )
        scarf = (
            f'<path d="M28 70Q50 82 72 70L72 77Q50 89 28 77Z" fill="{RED}"/>'
            f'<path d="M31 73.500Q50 84 69 73.500" stroke="{GOLD}" stroke-width="1.600" fill="none"/>'
            f'<rect x="58" y="76" width="8" height="15" rx="2" fill="{RED}"/>'
            f'<path d="M58 81H66M58 86H66" stroke="{GREEN}" stroke-width="1.600"/>'
        )
    return (
        '<ellipse cx="50" cy="94" rx="30" ry="4" fill="#301808" opacity=".2"/>'
        f'<ellipse cx="41" cy="91" rx="6" ry="3.500" fill="{GOLD}"/><ellipse cx="59" cy="91" rx="6" ry="3.500" fill="{GOLD}"/>'
        f'<ellipse cx="22" cy="64" rx="9" ry="20" fill="{DARK}" transform="rotate(15 22 64)"/>'
        f'<ellipse cx="78" cy="64" rx="9" ry="20" fill="{DARK}" transform="rotate(-15 78 64)"/>'
        f'<path d="M24 36L21 15L39 29Z" fill="{DARK}"/><path d="M76 36L79 15L61 29Z" fill="{DARK}"/>'
        f'<ellipse cx="50" cy="60" rx="30" ry="32" fill="{BODY}"/>'
        f'<ellipse cx="50" cy="73" rx="18" ry="18" fill="{BELLY}"/>'
        f'<path d="M43 68l3 3 3-3M51 68l3 3 3-3M47 76l3 3 3-3" stroke="{BODY}" stroke-width="1.600" fill="none" stroke-linecap="round"/>'
        + eyes
        + f'<path d="M48.500 45Q50 43 51.500 45" stroke="{INK}" stroke-width="2.400" fill="none"/>'
        f'<path d="M46 55L54 55L50 62Z" fill="{GOLD}" stroke="{GOLD_DEEP}" stroke-width="1" stroke-linejoin="round"/>'
        + scarf
        + f'<rect x="38" y="20" width="24" height="10" rx="2" fill="{INK}"/>'
        f'<path d="M26 20L50 11L74 20L50 29Z" fill="{INK}"/>'
        + tassel
    )


def fond(shape: str) -> str:
    """Fond bleu canard en dégradé, avec un halo clair derrière Baba Hou."""
    return (
        '<defs><radialGradient id="g" cx="50%" cy="42%" r="70%">'
        f'<stop offset="0" stop-color="{ACTION_LIGHT}"/><stop offset="1" stop-color="{ACTION}"/></radialGradient></defs>'
        + shape
    )


def svg(inner: str) -> str:
    return f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100">{inner}</svg>'


def pose(scale: float, saison: bool = False, dy: float = 0.0) -> str:
    """Baba Hou centré, à l'échelle [scale] du canevas."""
    off = 50 * (1 - scale)
    return f'<g transform="translate({off} {off + dy}) scale({scale})">{baba_hou(saison)}</g>'


def icone(saison: bool = False) -> str:
    return svg(fond('<rect width="100" height="100" rx="22" fill="url(#g)"/>') + pose(0.86, saison, 1.5))


def premier_plan() -> str:
    """Icône adaptative : Baba Hou dans la zone sûre (66 % du canevas), fond fourni par le système."""
    return svg(pose(0.56, dy=0.8))


def arriere_plan() -> str:
    return svg(fond('<rect width="100" height="100" fill="url(#g)"/>'))


def demarrage() -> str:
    """Écran de démarrage du système : Baba Hou seul, dans le disque central du canevas."""
    return svg(pose(0.5, dy=0.8))


def plein(inner_scale: float = 0.78) -> str:
    """Icône iOS : carré plein (le système arrondit les coins)."""
    return svg(fond('<rect width="100" height="100" fill="url(#g)"/>') + pose(inner_scale, dy=1.5))


def rendre(jobs: list[tuple[str, int, pathlib.Path]]) -> None:
    with tempfile.TemporaryDirectory() as tmp:
        plan = []
        for i, (markup, size, out) in enumerate(jobs):
            plan.append({"svg": markup, "taille": size, "sortie": f"{tmp}/{i}.png"})
        spec = pathlib.Path(tmp) / "travaux.json"
        spec.write_text(json.dumps(plan))
        subprocess.run(["node", str(ROOT / "outils/rendre.js"), str(spec)], check=True)
        for i, (_, _, out) in enumerate(jobs):
            out.parent.mkdir(parents=True, exist_ok=True)
            image = Image.open(f"{tmp}/{i}.png").convert("RGBA")
            if out.suffix == ".webp":
                image.save(out, "WEBP", quality=92, method=6)
            elif out.name.startswith("AppIcon"):
                flat = Image.new("RGB", image.size, ACTION)
                flat.paste(image, mask=image.split()[3])
                flat.save(out, "PNG", optimize=True)
            else:
                image.save(out, "PNG", optimize=True)


DENSITIES = {"mdpi": 1, "hdpi": 1.5, "xhdpi": 2, "xxhdpi": 3, "xxxhdpi": 4}

if __name__ == "__main__":
    jobs = []
    for name, k in DENSITIES.items():
        jobs.append((premier_plan(), round(108 * k), RES / f"mipmap-{name}/ic_launcher_foreground.webp"))
        jobs.append((demarrage(), round(288 * k), RES / f"drawable-{name}/splash_icon.webp"))
    jobs.append((plein(), 1024, IOS / "AppIcon.appiconset/AppIcon-512@2x.png"))
    for i, size in enumerate((200, 400, 600), start=1):
        jobs.append((svg(pose(0.9)), size, IOS / f"Splash.imageset/splash-{i}x.png"))
    jobs.append((icone(), 512, VITRINE / "icone-512.png"))
    jobs.append((icone(), 48, VITRINE / "icone-48.png"))
    jobs.append((icone(saison=True), 512, VITRINE / "icone-saison-512.png"))
    jobs.append((icone(saison=True), 48, VITRINE / "icone-saison-48.png"))
    rendre(jobs)
    print(f"{len(jobs)} images écrites")
