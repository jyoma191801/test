package com.jyoma.test;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class Test extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        // Plugin startup logic
        // 이벤트 리스너 등록
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // 플레이어가 처음 접속했을 때만 사과 1개 지급
        if (!event.getPlayer().hasPlayedBefore()) {
            event.getPlayer().getInventory().addItem(new ItemStack(Material.APPLE, 1));
            event.getPlayer().sendMessage("서버에 오신 것을 환영합니다! 사과를 1개 드렸습니다.");
        }
        if (event.getPlayer().hasPlayedBefore()) {
            event.getPlayer().getInventory().addItem(new ItemStack(Material.ENCHANTED_GOLDEN_APPLE, 1));
            event.getPlayer().sendMessage("서버에 다시 오신 것을 환영합니다! 인첸트된황금사과를 1개 드렸습니다.");
        }
    }
}
