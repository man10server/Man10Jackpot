package com.shojabon.mcutils.Utils;

import org.bukkit.Material;
import org.bukkit.block.banner.Pattern;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

/**
 * Created by sho on 2018/07/12.
 */
/** McUtils compatibility override for Minecraft 1.21.8; the bundled class is excluded by Shade. */
public class SBannerItemStack {
    ItemStack banner;

    public SBannerItemStack(Material banner){
        this.banner = new ItemStack(banner);
    }

    public SBannerItemStack pattern(Pattern pattern) {
        BannerMeta meta = (BannerMeta)banner.getItemMeta();
        meta.addPattern(pattern);
        banner.setItemMeta(meta);
        return this;
    }

    public SBannerItemStack patterns(List<Pattern> patterns){
        BannerMeta meta = (BannerMeta)banner.getItemMeta();
        for(Pattern pat : patterns){
            meta.addPattern(pat);
        }
        banner.setItemMeta(meta);
        return this;
    }

    public ItemStack build(){
        ItemMeta item = this.banner.getItemMeta();
        item.addItemFlags(ItemFlag.HIDE_ADDITIONAL_TOOLTIP);
        this.banner.setItemMeta(item);
        return this.banner;
    }


}