package com.adrikarde.tsb;

import io.github.manasmods.tensura.data.existence.EntityExistenceData;
import io.github.manasmods.tensura.registry.data.TensuraCustomData;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.registry.RegistryWrapper;           // Yarn: NICHT net.minecraft.core.HolderLookup

import java.util.concurrent.CompletableFuture;

/**
 * Schreibt alle EntityExistenceData-Einträge als JSON-Dateien in
 * src/generated/resources/ (via ./gradlew runDatagen).
 */
public class TensuraSaintBridgeDatagenProvider extends FabricDynamicRegistryProvider {

    public TensuraSaintBridgeDatagenProvider(FabricDataOutput output,
                                         CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries, Entries entries) {
        entries.addAll(registries.getOrThrow(TensuraCustomData.ENTITY_EXISTENCE));
    }

    @Override
    public String getName() {
        return "TensuraDragons EntityExistenceData";
    }
}
