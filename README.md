مشکل از اینه که توی GitHub یه اشتباه تایپی کوچیک داری و اون خط `[/Version]` یا خط مربوط به بج‌ها توی خط اول شکسته شده.

الان توی اسکرین‌شاتت این خط اینجوریه:
```markdown
[![Version](https://img.shields.io/badge/version-1.0.0-5865F2?style=for-the-badge)](https://github.com/
```
وسط لینک `github.com/` شکسته شده (چون موقع کپی پیست یا ادیت، یه Enter وسطش خورده).

### راه حل سریع

کل محتوای فایل `README.md` توی گیت‌هاب رو پاک کن و این نسخه **کاملاً تمیز و بدون شکستگی خط** رو کپی/پیست کن:

```markdown
# 🎨 Uxscord

> **Modern and clean plugin for manage slash discord command.**

[![Version](https://img.shields.io/badge/version-1.0.0-5865F2?style=for-the-badge)](https://github.com/TheUxcYT/Uxscord-Modern-Discord-Command-Manager)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.9-3AB34A?style=for-the-badge)](https://papermc.io)
[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net)

---

## ✨ Features

- 🟣 **Message Mode** — Send a clickable Discord link in chat with ActionBar title
- 🖼️ **GUI Mode** — Open a fully configurable inventory with Discord head
- ⚡ **Fully Configurable** — Change every message, slot, material, and title
- 🌈 **MiniMessage Support** — Full support for `<shadow>`, `<sprite>`, `<gradient>`, `<click>`, `<hover>`
- 🎯 **Click To Join** — Click the chat message or GUI head to open your Discord link
- 🔄 **Reload Command** — `/discord reload` for instant config updates
- 🛡️ **Cooldown Support** — Optional anti-spam cooldown
- 🎮 **1.21.9 Support** — Built for the latest Paper/Spigot versions
- 🧩 **Lightweight** — No dependencies, no bloat, no comments

---

## 📸 Preview

### 🖥️ GUI Mode

```text
╔══════════════════════════════════════╗
║   Discord                            ║
║                                      ║
║   ┌───┬───┬───┬───┬───┬───┬───┐      ║
║   │ ░ │ ░ │ ░ │ ░ │ ░ │ ░ │ ░ │      ║
║   ├───┼───┼───┼───┼───┼───┼───┤      ║
║   │ ░ │ ░ │ ░ │ 🎯│ ░ │ ░ │ ░ │      ║
║   ├───┼───┼───┼───┼───┼───┼───┤      ║
║   │ ░ │ ░ │ ░ │ ░ │ ░ │ ░ │ ░ │      ║
║   └───┴───┴───┴───┴───┴───┴───┘      ║
╚══════════════════════════════════════╝
```

### 💬 Message Mode

```text
  ➤ ActionBar: Discord link send to chat!
  ➤ Chat:      Discord: Click To Join
```

---

## ⚙️ Configuration

```yaml
discord-link: "https://discord.gg/yourinvite"
display-mode: "message"
title-cooldown: false
gui:
  title: "<shadow:#000000:1><gradient:#5865F2:#FFFFFF>Discord</gradient></shadow>"
  size: 27
  open-title: "<shadow:#000000:1>&7Discord link send to chat!</shadow>"
  filler:
    material: "GRAY_STAINED_GLASS_PANE"
    name: "<shadow:#111111:1>&8 </shadow>"
  head:
    slot: 13
    material: "PLAYER_HEAD"
    name: "<sprite:minecraft:items/compass_00><shadow:#5865F2:1> <gradient:#5865F2:#FFFFFF>Click To Join Discord</gradient></shadow>"
    lore:
      - "<shadow:#222222:1>&7Click to open the Discord link</shadow>"
      - "<shadow:#5865F2:1>&9%link%</shadow>"
message-mode:
  title: "<shadow:#000000:1>&7Discord link send to chat!</shadow>"
  chat-message: "<click:open_url:'%link%'><hover:show_text:'<sprite:minecraft:items/compass_00><shadow:#00FFAA:1>&bClick To Join</shadow>'><shadow:#222222:1>&7Discord: </shadow><shadow:#5865F2:1>&9%link%</shadow></hover></click>"
```

---

## 🕹️ Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/discord` | Send Discord link in chat or open GUI | `uxscord.use` |
| `/discord reload` | Reload configuration | `uxscord.admin` |

---

## 🔐 Permissions

| Permission | Description |
|------------|-------------|
| `uxscord.use` | Use `/discord` command |
| `uxscord.admin` | Reload configuration |
| `uxscord.bypass` | Bypass cooldown |

---

## 📦 Installation

1. Download `Uxscord-1.0.0.jar`
2. Drop it into your `plugins/` folder
3. Start your server
4. Edit `plugins/Uxscord/config.yml`
5. Run `/discord reload`

---

## 🛠️ Build from Source

```bash
git clone https://github.com/TheUxcYT/Uxscord-Modern-Discord-Command-Manager.git
cd Uxscord-Modern-Discord-Command-Manager
mvn clean package
```

The compiled JAR will be located at `target/Uxscord-1.0.0.jar`.

Or use the generator:

```bash
node file-gen.js
mvn clean package
```

---

## 🌈 MiniMessage Tags

Uxscord supports all MiniMessage tags:

| Tag | Description |
|-----|-------------|
| `<shadow:#000000:1>text</shadow>` | Drop shadow |
| `<sprite:minecraft:items/compass_00>` | Sprite icons |
| `<gradient:#5865F2:#FFFFFF>text</gradient>` | Gradient colors |
| `<click:open_url:'link'>text</click>` | Clickable actions |
| `<hover:show_text:'text'>text</hover>` | Hover tooltips |

---

## 🧑‍💻 Author

**UxcYT**
