# 🌈 GoldenPot — Rebirth

**Universal Resource Orchestrator & Compatibility Bridge**

*All colors. All resources. One GoldenPot.*

GoldenPot coordena o uso de recursos de plugins Minecraft Java e Bedrock, delegando seu gerenciamento visual e renderização aos provedores especializados. O objetivo é distribuir um único GoldenPot.jar com adaptadores opcionais, mantendo os packs Java e Bedrock separados.

**Estado:** 0.3.0 Rebirth em planejamento; última preview existente do plugin: 0.2.1-preview. Nenhuma funcionalidade nova é anunciada como implementada.

- [Arquitetura](ARCHITECTURE.md)
- [Roadmap](ROADMAP.md)
- [Changelog](CHANGELOG.md)
- [Investigação técnica](docs/REBIRTH_RESEARCH.md)

## Histórico e ferramentas existentes

# GoldenPotGen e Golden Pot

Repositório oficial do projeto EtherCraft. O **GoldenPotGen 0.2.1-preview** é o novo plugin Paper: um único JAR, dois packs separados (Java e Bedrock) e ponte com Geyser.

- [Documentação do GoldenPotGen](goldenpotgen/README.md)
- [Manual de instalação e comandos](goldenpotgen/docs/MANUAL.md)
- [Arquitetura e compilação](goldenpotgen/docs/ARQUITETURA.md)
- [Roadmap](goldenpotgen/docs/ROADMAP.md)
- [Download da preview](goldenpotgen/dist/GoldenPotGen-0.2.1-preview.jar?raw=true)

**Preview experimental:** contém um item/bloco de Ambrósio e recursos oficiais EtherTexture. Ainda precisa de testes no Paper e nos clientes Java/Bedrock; migração completa, móveis e crafting não estão implementados.

O código Python e sua ferramenta de mesclagem existentes foram preservados. A documentação original segue abaixo.

---

# Golden Pot

Golden Pot is a safe, generic folder comparison and merge tool. It was designed
to compare an accumulated Minecraft Bedrock resource pack with a new Rainbow
output, but it does not depend on Minecraft, Rainbow, Geyser, or any specific
folder structure.

The current version is **v0.3 (Semantic Geyser Merge)**. It creates a third,
updated folder while leaving the base and comparison folders untouched.

## What it does

Choose any two folders:

- **Base folder**: the existing or reference state.
- **Comparison folder**: the new state you want to inspect.

Golden Pot classifies every relative path as:

- `ADDED`: exists only in the comparison folder.
- `UNCHANGED`: exists in both folders with the same SHA-256 hash.
- `MODIFIED`: exists in both folders, but its contents differ.
- `PRESERVED`: exists only in the base folder.
- `PROTECTED`: differs, but matches a configured protected path.
- `ERROR`: could not be read safely.

It produces a detailed JSON report and a human-readable TXT report.

When creating an updated texture, Golden Pot copies the base into a new output,
adds new Rainbow files, semantically merges Geyser mappings and Bedrock texture
registries, updates the manifest version, validates mapping-to-texture paths,
and rebuilds `pack.zip`. The output must be new or empty.

## Interface and languages

The graphical interface includes the official Golden Pot logo in the window,
header, taskbar, and Windows executable. The language selector changes the
interface immediately and supports:

- Portuguese
- English
- Spanish
- Chinese
- Russian
- Japanese

## Download for Windows

Download `GoldenPot.exe` from the latest GitHub release. It is a portable
application: no installation or separate Python download is required.

1. Open `GoldenPot.exe`.
2. Select the base folder and the comparison folder.
3. Select where the reports and updated texture will be saved.
4. Click **Create updated texture**.

Windows may display a SmartScreen warning because this community build is not
digitally signed. Use **More info** and **Run anyway** only when the file was
downloaded from this official repository.

## Requirements for running from source

- Python 3.11 or newer.
- Tkinter for the graphical interface. It is included with the standard Windows
  Python installer.

No third-party Python packages are required to run Golden Pot.

## Installation

Download or clone the repository, open a terminal in its folder, and run:

```powershell
python -m pip install .
```

After that, the `golden-pot` and `golden-pot-gui` commands will be available.

## Graphical interface

After installation:

```powershell
golden-pot-gui
```

You can also run `python -m golden_pot` from an editable development installation.

Select the base folder, comparison folder, and report destination, then click
**Analyze folders**.

To create a merged texture, also select a new/empty destination and click
**Create updated texture**.

## Command line

```powershell
python -m golden_pot compare \`
  --base "E:\Packs\Main" \`
  --comparison "E:\Packs\New" \`
  --output "E:\Packs\Reports"
```

To use a custom configuration:

```powershell
python -m golden_pot compare \`
  --base "E:\Folder A" \`
  --comparison "E:\Folder B" \`
  --output "E:\Reports" \`
  --config "E:\golden-pot.json"
```

To create an updated folder from the base plus Rainbow changes:

```powershell
python -m golden_pot merge \
  --base "E:\Packs\EtherTexture Bedrock" \
  --comparison "C:\Users\You\AppData\Roaming\.minecraft\rainbow\T05" \
  --output "E:\Packs\EtherTexture Updated" \
  --reports "E:\Packs\Reports"
```

## Configuration

The default configuration is located at `config/golden-pot.json`.

```json
{
  "hash_algorithm": "sha256",
  "protected_paths": [
    "textures/block/crop/"
  ],
  "ignored_paths": [
    ".git/",
    "reports/",
    "output/",
    "__pycache__/"
  ]
}
```

Protected and ignored paths use forward slashes and are relative to each selected
folder. A path ending in `/` applies to the entire directory.

## Development

Run the automated tests from the repository root:

```powershell
python -m unittest discover -s tests -v
```

### Build the Windows executable

Install PyInstaller and build from the repository root on Windows:

```powershell
python -m pip install . pyinstaller
python -m PyInstaller --noconfirm --clean GoldenPot.spec
```

The executable will be created at `dist/GoldenPot.exe`. The GitHub Actions
workflow performs the same build, runs the tests, and attaches the executable
to every tagged release.

## Project roadmap

- **v0.1**: generic read-only folder comparison and reports.
- **v0.2**: optional safe merge into a new output folder.
- **v0.3**: semantic Geyser mapping merge, validation, and rebuilt `pack.zip`.

The original files will remain untouched by default in every future version.

Atualização 0.2.1: [integração dos mappings Geyser e recursos ausentes](goldenpotgen/docs/MAPPINGS.md) · [kit completo](goldenpotgen/dist/GoldenPotGen-0.2.1-preview-kit.zip?raw=true).

## Limite de responsabilidade — decisão de projeto
GoldenPot é um orquestrador e ponte de interoperabilidade, não um gerenciador proprietário de modelos nem motor de renderização. Decide o que, onde, quando, para quem e por que utilizar recursos; delega registro, compilação, gerenciamento visual e renderização ao plugin especializado (CraftEngine para equipamentos/modelos, BetterModel para modelos animados, Geyser para tradução Bedrock). Pode preparar dados de entrada, cache de skins por UUID e PNGs derivados necessários à integração, mas não substituir o pipeline do provedor. Publicação de packs deve utilizar o provedor responsável sempre que possível. Recursos faltantes são adaptados somente quando não houver funcionalidade equivalente. Para morfologia feminina, GoldenPot seleciona o modelo/estado e fornece dados da skin; CraftEngine valida e gerencia o recurso visual. Investigar APIs antes de implementar qualquer pipeline paralelo. O gerador legado permanece preservado, não é a arquitetura padrão de Rebirth.
