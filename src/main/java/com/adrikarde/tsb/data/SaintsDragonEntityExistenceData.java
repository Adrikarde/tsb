package com.adrikarde.tsb.data;

import io.github.manasmods.tensura.data.existence.EntityExistenceData;
import io.github.manasmods.tensura.registry.data.TensuraCustomData;
import io.github.manasmods.tensura.registry.skill.CommonSkills;
import io.github.manasmods.tensura.registry.skill.ExtraSkills;
import io.github.manasmods.tensura.registry.skill.IntrinsicSkills;
import io.github.manasmods.tensura.registry.skill.ResistanceSkills;
import net.minecraft.registry.BootstrapContext;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

/**
 * Registriert EntityExistenceData für alle Saint's Dragons Entities.
 * Exakt dasselbe Muster wie IafEntityExistenceData aus Tensura:Compat Ice & Fire.
 *
 * Korrekte Yarn-1.21.1-Klassen (statt Mojang-Mappings):
 *   net.minecraft.resources.ResourceLocation    → net.minecraft.util.Identifier
 *   net.minecraft.resources.ResourceKey         → net.minecraft.registry.RegistryKey
 *   net.minecraft.data.worldgen.BootstrapContext → net.minecraft.registry.BootstrapContext
 *   net.minecraft.core.HolderLookup             → net.minecraft.registry.RegistryWrapper
 */
public class SaintsDragonEntityExistenceData {

    public static void bootstrap(BootstrapContext<EntityExistenceData> context) {

        // ── Gemeinsame Drachen-Basis-Skills ──────────────────────────────────
        List<Identifier> dragonBase = new ArrayList<>();
        dragonBase.add(IntrinsicSkills.DRAGON_SKIN.getId());
        dragonBase.add(IntrinsicSkills.DRAGON_EYE.getId());
        dragonBase.add(IntrinsicSkills.DRAGON_EAR.getId());

        // ── IGNIVORUS (Feuerdrache) ──────────────────────────────────────────
        List<Identifier> ignivorus = new ArrayList<>(dragonBase);
        ignivorus.add(IntrinsicSkills.FLAME_BREATH.getId());
        ignivorus.add(ResistanceSkills.FLAME_ATTACK_RESISTANCE.getId());
        ignivorus.add(ResistanceSkills.HEAT_FLUCTUATION_RESISTANCE.getId());
        register(context, EntityExistenceData.getDefault(
                Identifier.of("saintsdragon", "ignivorus"),
                2000,    // Rüstung
                50000,   // min EP
                100000,  // max EP
                5000,    // min Magicules
                10000,   // max Magicules
                ignivorus
        ));

        // ── RAEVYX (Blitzdrache) ─────────────────────────────────────────────
        List<Identifier> raevyx = new ArrayList<>(dragonBase);
        raevyx.add(IntrinsicSkills.THUNDER_BREATH.getId());
        raevyx.add(ResistanceSkills.WIND_ATTACK_RESISTANCE.getId());
        raevyx.add(ResistanceSkills.ELECTRICITY_RESISTANCE.getId());
        register(context, EntityExistenceData.getDefault(
                Identifier.of("saintsdragon", "raevyx"),
                2000,
                80000,
                150000,
                8000,
                15000,
                raevyx
        ));

        // ── NULLJAW (Dunkeldrache) ───────────────────────────────────────────
        List<Identifier> nulljaw = new ArrayList<>(dragonBase);
        nulljaw.add(ResistanceSkills.SPIRITUAL_ATTACK_RESISTANCE.getId());
        nulljaw.add(ResistanceSkills.ABNORMAL_CONDITION_NULLIFICATION.getId());
        nulljaw.add(ExtraSkills.ULTRA_SPEED_REGENERATION.getId());
        nulljaw.add(CommonSkills.INTIMIDATION.getId());
        register(context, EntityExistenceData.getDefault(
                Identifier.of("saintsdragon", "nulljaw"),
                2500,
                65000,
                120000,
                6000,
                12000,
                nulljaw
        ));

        // ── STEGONAUT (Unterstützungsdrache) ────────────────────────────────
        List<Identifier> stegonaut = new ArrayList<>(dragonBase);
        stegonaut.add(ExtraSkills.STRENGTHEN_BODY.getId());
        stegonaut.add(ResistanceSkills.PHYSICAL_ATTACK_RESISTANCE.getId());
        stegonaut.add(CommonSkills.AUTO_RECOVER.getId());
        register(context, EntityExistenceData.getDefault(
                Identifier.of("saintsdragon", "stegonaut"),
                3500,
                30000,
                60000,
                3000,
                6000,
                stegonaut
        ));
    }

    public static void register(BootstrapContext<EntityExistenceData> context, EntityExistenceData data) {
        RegistryKey<EntityExistenceData> key = RegistryKey.of(
                TensuraCustomData.ENTITY_EXISTENCE,
                data.entity()
        );
        context.register(key, data);
    }
}
