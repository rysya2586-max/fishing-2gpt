/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.passive.EntityWaterMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.world.World
 */
package com.example.chubfishingexp;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import java.util.Locale;
import javax.annotation.Nullable;

public class EntityChub
extends EntityWaterMob {
    private static final String[] SPECIES = {
        "asp", "barbel", "barracuda", "bleak", "bream", "burbot", "carp",
        "catfish", "catla", "chub", "chub_mackerel", "cod", "crucian_carp",
        "dace", "eel", "flounder", "grayling", "gudgeon", "halibut", "herring",
        "ide", "mahi_mahi", "marlin", "minnow", "perch", "pike", "pollock",
        "roach", "rudd", "ruff", "salmon", "sculpin", "sterlet", "sturgeon",
        "swordfish", "taimen", "tench", "tilapia", "trout", "tuna", "whale",
        "white_bream", "zander"
    };
    private static final String[] MARINE_SPECIES = {
        "barracuda", "chub_mackerel", "cod", "flounder", "halibut", "herring",
        "mahi_mahi", "marlin", "pollock", "swordfish", "tuna"
    };
    private static final float[] MIN_WEIGHT_KG = {
        0.5f, 0.3f, 1.0f, 0.005f, 0.1f, 0.2f, 0.2f, 1.0f, 1.0f, 0.1f, 0.1f,
        0.3f, 0.05f, 0.01f, 0.05f, 0.1f, 0.1f, 0.003f, 0.5f, 0.01f, 0.1f, 1.0f,
        20.0f, 0.001f, 0.01f, 0.1f, 0.3f, 0.01f, 0.02f, 0.005f, 0.3f, 0.005f,
        0.3f, 1.0f, 20.0f, 0.5f, 0.05f, 0.05f, 0.05f, 1.0f, 5000.0f, 0.02f, 0.1f
    };
    private static final float[] MAX_WEIGHT_KG = {
        6.0f, 8.0f, 45.0f, 0.08f, 8.0f, 20.0f, 35.0f, 100.0f, 40.0f, 8.0f, 2.0f,
        50.0f, 3.0f, 0.8f, 10.0f, 8.0f, 6.0f, 0.2f, 300.0f, 1.0f, 6.0f, 40.0f,
        700.0f, 0.02f, 5.0f, 35.0f, 20.0f, 2.0f, 2.0f, 0.4f, 45.0f, 0.4f,
        20.0f, 600.0f, 650.0f, 100.0f, 8.0f, 6.0f, 30.0f, 700.0f, 100000.0f, 2.0f, 20.0f
    };
    private static final int[] MIN_LENGTH_CM = {
        40, 30, 30, 8, 15, 25, 20, 50, 30, 15, 20, 30, 10, 10, 30, 15, 20, 5,
        30, 10, 20, 40, 100, 3, 5, 20, 30, 8, 10, 5, 30, 5, 30, 60, 100, 40,
        10, 10, 15, 50, 500, 10, 20
    };
    private static final int[] MAX_LENGTH_CM = {
        100, 120, 200, 20, 80, 120, 120, 300, 180, 80, 60, 150, 45, 35, 150, 70,
        60, 18, 300, 40, 80, 200, 500, 10, 60, 150, 130, 45, 50, 25, 150, 25,
        125, 600, 450, 200, 70, 60, 100, 400, 3000, 40, 130
    };
    private static final DataParameter<String> SPECIES_ID =
        EntityDataManager.createKey(EntityChub.class, DataSerializers.STRING);
    private static final DataParameter<Float> WEIGHT_KG =
        EntityDataManager.createKey(EntityChub.class, DataSerializers.FLOAT);
    private static final DataParameter<Integer> LENGTH_CM =
        EntityDataManager.createKey(EntityChub.class, DataSerializers.VARINT);

    public EntityChub(World world) {
        super(world);
        this.func_70105_a(0.8f, 0.5f);
        this.updateFishDimensions();
    }

    @Override
    public void func_184206_a(DataParameter<?> key) {
        super.func_184206_a(key);
        if (LENGTH_CM.equals(key)) {
            this.updateFishDimensions();
        }
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.setFish(this.field_70146_Z.nextInt(SPECIES.length), true);
    }

    private void setFish(int index, boolean register) {
        float sizePercentile = this.field_70146_Z.nextFloat();
        float weight = MIN_WEIGHT_KG[index] + sizePercentile * sizePercentile * sizePercentile
            * (MAX_WEIGHT_KG[index] - MIN_WEIGHT_KG[index]);
        int length = MIN_LENGTH_CM[index] + Math.round(sizePercentile
            * (MAX_LENGTH_CM[index] - MIN_LENGTH_CM[index]));
        if (register) {
            this.func_184212_Q().func_187214_a(SPECIES_ID, SPECIES[index]);
            this.func_184212_Q().func_187214_a(WEIGHT_KG, weight);
            this.func_184212_Q().func_187214_a(LENGTH_CM, length);
        } else {
            this.func_184212_Q().func_187227_b(SPECIES_ID, SPECIES[index]);
            this.func_184212_Q().func_187227_b(WEIGHT_KG, weight);
            this.func_184212_Q().func_187227_b(LENGTH_CM, length);
        }
    }

    @Override
    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        if (!this.field_70170_p.field_72995_K) {
            Biome biome = this.field_70170_p.func_180494_b(new BlockPos(this));
            String biomeName = biome.func_185359_l().toLowerCase(Locale.ROOT);
            int index;
            if ((biomeName.contains("deep ocean") || biomeName.contains("deep_ocean"))
                && this.field_70146_Z.nextFloat() < 0.005f) {
                index = this.speciesIndex("whale");
            } else if (biomeName.contains("ocean") || biomeName.contains("beach")) {
                index = this.speciesIndex(MARINE_SPECIES[this.field_70146_Z.nextInt(MARINE_SPECIES.length)]);
            } else {
                do {
                    index = this.field_70146_Z.nextInt(SPECIES.length);
                } while ("whale".equals(SPECIES[index]) || this.isMarineSpecies(SPECIES[index]));
            }
            this.setFish(index, false);
            this.updateFishDimensions();
        }
        return result;
    }

    private int speciesIndex(String species) {
        for (int i = 0; i < SPECIES.length; ++i) {
            if (SPECIES[i].equals(species)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Unknown fish species: " + species);
    }

    private boolean isMarineSpecies(String species) {
        for (String marineSpecies : MARINE_SPECIES) {
            if (marineSpecies.equals(species)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void func_70037_a(NBTTagCompound tag) {
        super.func_70037_a(tag);
        if (tag.func_74764_b("FishSpecies")) {
            this.func_184212_Q().func_187227_b(SPECIES_ID, tag.func_74779_i("FishSpecies"));
        }
        if (tag.func_74764_b("FishWeightKg")) {
            this.func_184212_Q().func_187227_b(WEIGHT_KG, tag.func_74760_g("FishWeightKg"));
        }
        if (tag.func_74764_b("FishLengthCm")) {
            this.func_184212_Q().func_187227_b(LENGTH_CM, tag.func_74762_e("FishLengthCm"));
        }
        this.updateFishDimensions();
    }

    @Override
    protected void func_70014_b(NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74778_a("FishSpecies", this.getFishSpecies());
        tag.func_74776_a("FishWeightKg", this.getWeightKg());
        tag.func_74768_a("FishLengthCm", this.getLengthCm());
    }

    public String getFishSpecies() {
        return this.func_184212_Q().func_187225_a(SPECIES_ID);
    }

    public float getWeightKg() {
        return this.func_184212_Q().func_187225_a(WEIGHT_KG);
    }

    public int getLengthCm() {
        return this.func_184212_Q().func_187225_a(LENGTH_CM);
    }

    public float getModelScale() {
        return Math.max(0.08f, Math.min(8.0f, this.getLengthCm() / 150.0f));
    }

    private void updateFishDimensions() {
        float scale = this.getModelScale();
        this.func_70105_a(Math.max(0.08f, scale * 0.75f), Math.max(0.06f, scale * 0.45f));
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(6.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.6);
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K && this.func_70090_H() && this.field_70173_aa % 14 == 0) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t - Math.sin(Math.toRadians(this.field_70177_z)) * 0.35, this.field_70163_u + 0.25, this.field_70161_v + Math.cos(Math.toRadians(this.field_70177_z)) * 0.35, 0.0, 0.025, 0.0, new int[0]);
        }
        if (!this.field_70170_p.field_72995_K && this.func_70090_H()
            && this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y < 0.01) {
            float angle = this.field_70146_Z.nextFloat() * 6.28318f;
            this.field_70159_w += Math.cos(angle) * 0.03;
            this.field_70179_y += Math.sin(angle) * 0.03;
        }
        if (!this.field_70170_p.field_72995_K && this.func_70090_H()
            && this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y > 0.001) {
            float swimYaw = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * 180.0 / Math.PI) - 90.0f;
            this.field_70177_z = swimYaw;
            this.field_70761_aq = swimYaw;
        }
    }
}
