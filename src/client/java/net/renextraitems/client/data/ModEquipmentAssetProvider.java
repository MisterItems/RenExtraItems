package net.renextraitems.client.data;

import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.renextraitems.RenExtraItems;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModEquipmentAssetProvider extends EquipmentAssetProvider {
    public ModEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    private static void bootstrap(final BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> consumer) {

    }

    private static EquipmentClientInfo.Builder onlyHumanoid(final String name) {
        return EquipmentClientInfo.builder().addHumanoidLayers(RenExtraItems.id(name));
    }

    private static EquipmentClientInfo.Builder humanoidAndMountArmor(final String name) {
        return EquipmentClientInfo.builder()
                .addHumanoidLayers(RenExtraItems.id(name))
                .addLayers(EquipmentClientInfo.LayerType.HORSE_BODY, EquipmentClientInfo.Layer.leatherDyeable(RenExtraItems.id(name), false))
                .addLayers(EquipmentClientInfo.LayerType.NAUTILUS_BODY, EquipmentClientInfo.Layer.leatherDyeable(RenExtraItems.id(name), false));
    }

    @Override
    public @NonNull CompletableFuture<?> run(final @NonNull CachedOutput cache) {
        Map<ResourceKey<EquipmentAsset>, EquipmentClientInfo> equipmentAssets = new HashMap<>();
        bootstrap((id, asset) -> {
            if (equipmentAssets.putIfAbsent(id, asset) != null)
                throw new IllegalStateException("Tried to register equipment asset twice for id: " + id);
        });
        return DataProvider.saveAll(cache, EquipmentClientInfo.CODEC, pathProvider::json, equipmentAssets);
    }

    @Override
    public @NonNull String getName() {
        return "RenExtraItems Equipment Asset Definitions";
    }
}
