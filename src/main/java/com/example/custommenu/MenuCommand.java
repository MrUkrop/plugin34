package com.example.custommenu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class MenuCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Эту команду может использовать только игрок.");
            return true;
        }

        MenuHolder holder = new MenuHolder();
        Inventory menu = Bukkit.createInventory(holder, 27,
                Component.text("ГЛАВНОЕ МЕНЮ", NamedTextColor.DARK_GRAY, TextDecoration.BOLD));
        holder.setInventory(menu);

        // Крупные графические кнопки собраны из ваших скриншотов через item_model.
        menu.setItem(10, createItem(Material.PAPER, "АУКЦИОН", NamedTextColor.GOLD, "main_auction"));
        menu.setItem(13, createItem(Material.PAPER, "ДОНАТ УСЛУГИ", NamedTextColor.LIGHT_PURPLE, "main_donate"));
        menu.setItem(16, createItem(Material.PAPER, "ВАРПЫ", NamedTextColor.AQUA, "main_warps"));

        player.openInventory(menu);
        return true;
    }

    private ItemStack createItem(Material material, String name, NamedTextColor color, String model) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(name, color, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.setItemModel(new NamespacedKey("custommenu", model));
            item.setItemMeta(meta);
        }
        return item;
    }
}
