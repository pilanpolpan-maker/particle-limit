package com.example.plimit.mixin;

import java.math.BigInteger;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * จำกัดจำนวนอนุภาค (count) ของ Particle Emitter ใน Particle Mimicry ไม่ให้เกิน MAX_COUNT
 *  - setData (ผู้เล่นกดบันทึกในหน้าตั้งค่า): ตัดค่าก่อนที่มอดจะส่งข้อมูลกลับไปให้ไคลเอนต์
 *  - constructCommand (ถูกเรียกทุกครั้งก่อนสั่งคำสั่ง particle และตอนโหลดบล็อก):
 *    ครอบคลุม emitter เก่าที่ตั้งค่าเกินไว้แล้ว และค่าที่มาจากแหล่งอื่น
 */
@Mixin(targets = "com.mrbysco.particlemimicry.blocks.entity.ParticleEmitterBlockEntity", remap = false)
public abstract class ParticleEmitterLimitMixin {

    /** จำนวนอนุภาคสูงสุดที่ตั้งได้ ปรับตรงนี้ */
    @Unique
    private static final int PLIMIT_MAX_COUNT = 100;

    @Shadow
    private String count;

    @Inject(method = "constructCommand", at = @At("HEAD"), remap = false)
    private void plimit$clampBeforeCommand(CallbackInfo ci) {
        plimit$clamp();
    }

    @Inject(method = "setData", at = @At("RETURN"), remap = false)
    private void plimit$clampAfterSet(CallbackInfo ci) {
        plimit$clamp();
    }

    @Unique
    private void plimit$clamp() {
        String c = this.count;
        if (c == null) return;
        String[] parts = c.trim().split("\\s+", 2);
        // ตัวเลขล้วนที่เกินขีดจำกัด (รวมเลขใหญ่เกิน int) ให้ปรับเป็นขีดจำกัด ส่วนต่อท้าย (ถ้ามี) คงไว้
        if (parts[0].matches("\\d+")
                && new BigInteger(parts[0]).compareTo(BigInteger.valueOf(PLIMIT_MAX_COUNT)) > 0) {
            this.count = parts.length > 1
                    ? PLIMIT_MAX_COUNT + " " + parts[1]
                    : String.valueOf(PLIMIT_MAX_COUNT);
        }
    }
}
