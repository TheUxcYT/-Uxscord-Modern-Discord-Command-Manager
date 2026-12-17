package ir.uxcyt.uxscord;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class Uxscord extends JavaPlugin implements Listener, CommandExecutor, TabCompleter {

    private final MiniMessage mm = MiniMessage.miniMessage();
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
        if (getCommand("discord") != null) {
            getCommand("discord").setExecutor(this);
            getCommand("discord").setTabCompleter(this);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Players only.");
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!player.hasPermission("uxscord.admin")) {
                player.sendMessage(mm.deserialize("<red>No permission."));
                return true;
            }
            reloadConfig();
            player.sendMessage(mm.deserialize("<green>Config reloaded."));
            return true;
        }

        FileConfiguration cfg = getConfig();
        String link = cfg.getString("discord-link", "https://discord.gg/yourinvite");
        String mode = cfg.getString("display-mode", "message").toLowerCase();

        if (cfg.getBoolean("title-cooldown", false) && !player.hasPermission("uxscord.bypass")) {
            long now = System.currentTimeMillis();
            long last = cooldowns.getOrDefault(player.getUniqueId(), 0L);
            if (now - last < 3000L) {
                return true;
            }
            cooldowns.put(player.getUniqueId(), now);
        }

        if (mode.equals("gui")) {
            openGui(player, cfg, link);
        } else {
            String titleRaw = cfg.getString("message-mode.title", "<shadow:#000000:1>&7Discord link send to chat!</shadow>");
            player.sendActionBar(mm.deserialize(titleRaw));

            String chatRaw = cfg.getString("message-mode.chat-message",
                    "<click:open_url:'%link%'><shadow:#5865F2:1>&9%link%</shadow></click>");
            chatRaw = chatRaw.replace("%link%", link);
            player.sendMessage(mm.deserialize(chatRaw));
        }

        return true;
    }

    private void openGui(Player player, FileConfiguration cfg, String link) {
        String titleRaw = cfg.getString("gui.title", "Discord");
        int size = cfg.getInt("gui.size", 27);
        if (size % 9 != 0 || size < 9 || size > 54) {
            size = 27;
        }

        Inventory gui = Bukkit.createInventory(new DiscordHolder(), size, mm.deserialize(titleRaw));

        String fillerNameRaw = cfg.getString("gui.filler.name", " ");
        Material fillerMat = Material.matchMaterial(cfg.getString("gui.filler.material", "GRAY_STAINED_GLASS_PANE"));
        if (fillerMat == null) {
            fillerMat = Material.GRAY_STAINED_GLASS_PANE;
        }

        ItemStack filler = createItem(fillerMat, fillerNameRaw, Collections.emptyList(), link);
        for (int i = 0; i < size; i++) {
            gui.setItem(i, filler);
        }

        int headSlot = cfg.getInt("gui.head.slot", 13);
        String headNameRaw = cfg.getString("gui.head.name", "&9Click To Join Discord");
        List<String> headLoreRaw = cfg.getStringList("gui.head.lore");
        Material headMat = Material.matchMaterial(cfg.getString("gui.head.material", "PLAYER_HEAD"));
        if (headMat == null) {
            headMat = Material.PLAYER_HEAD;
        }

        ItemStack head = createItem(headMat, headNameRaw, headLoreRaw, link);
        if (headSlot >= 0 && headSlot < size) {
            gui.setItem(headSlot, head);
        }

        player.openInventory(gui);
        String openTitle = cfg.getString("gui.open-title", "<shadow:#000000:1>&7Discord link send to chat!</shadow>");
        player.sendActionBar(mm.deserialize(openTitle));
    }

    private ItemStack createItem(Material mat, String nameRaw, List<String> loreRaw, String link) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(mm.deserialize(nameRaw.replace("%link%", link)));
            if (!loreRaw.isEmpty()) {
                List<Component> lore = new ArrayList<>();
                for (String l : loreRaw) {
                    lore.add(mm.deserialize(l.replace("%link%", link)));
                }
                meta.lore(lore);
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof DiscordHolder)) {
            return;
        }
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        FileConfiguration cfg = getConfig();
        int headSlot = cfg.getInt("gui.head.slot", 13);
        if (event.getRawSlot() != headSlot) {
            return;
        }

        String link = cfg.getString("discord-link", "https://discord.gg/yourinvite");
        player.closeInventory();
        Bukkit.getScheduler().runTask(this, () -> {
            player.sendMessage(mm.deserialize("<click:open_url:'" + link + "'><shadow:#5865F2:1>&9Click here to join Discord</shadow></click>"));
        });
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (event.getInventory().getHolder() instanceof DiscordHolder) {
            event.getPlayer().getUniqueId();
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1 && sender.hasPermission("uxscord.admin")) {
            List<String> list = new ArrayList<>();
            if ("reload".startsWith(args[0].toLowerCase())) {
                list.add("reload");
            }
            return list;
        }
        return Collections.emptyList();
    }

    private static class DiscordHolder implements InventoryHolder {
        @Override
        public Inventory getInventory() {
            return null;
        }
    }
}
