package red.man10.man10jackpot;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.*;

public class SkullMaker {

    private String owner;
    private String url;

    private int amount = 1;
    private String name;
    private List<String> lore = new ArrayList<>();

    public SkullMaker withAmount(int amount) {
        this.amount = amount;
        return this;
    }

    public SkullMaker withName(String name) {
        this.name = name;
        return this;
    }

    public SkullMaker withLore(String line) {
        lore.add(line);
        return this;
    }

    public SkullMaker withLore(String... lines) {
        lore.addAll(Arrays.asList(lines));
        return this;
    }

    public SkullMaker withLore(List<String> lines) {
        lore.addAll(lines);
        return this;
    }

    public SkullMaker withOwner(String ownerName) {
        this.owner = ownerName;
        return this;
    }

    public SkullMaker withSkinUrl(String url) {
        this.url = url;
        return this;
    }

    public ItemStack build() {
        ItemStack item = new ItemStack(Material.PLAYER_HEAD, amount);
        SkullMeta meta = (SkullMeta) item.getItemMeta();
        if (owner != null) {
            meta.setOwningPlayer(Bukkit.getOfflinePlayer(owner));
        } else if (url != null) {
            loadProfile(meta, url);
        }
        if (name != null) {
            meta.setDisplayName(name);
        }
        if (!lore.isEmpty()) {
            meta.setLore(lore);
        }
        item.setItemMeta(meta);
        return item;
    }

    private void loadProfile(SkullMeta meta, String url) {
        PlayerProfile profile = Bukkit.createPlayerProfile(UUID.randomUUID());
        PlayerTextures textures = profile.getTextures();
        try {
            textures.setSkin(URI.create(url).toURL());
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid skin URL: " + url, e);
        }
        profile.setTextures(textures);
        meta.setOwnerProfile(profile);
    }
}
