Particle Limit (NeoForge 1.21.1)  [modId plimit]

ทำอะไร: จำกัดจำนวนอนุภาค (ช่อง count) ของ Particle Emitter ใน Particle Mimicry ไม่ให้เกิน 100
  - ผู้เล่นพิมพ์เกิน 100 แล้วกดบันทึก: ค่าจะถูกตัดเหลือ 100 (และถูกส่งกลับไปแสดงในหน้าตั้งค่า)
  - emitter ที่เคยตั้งเกินไว้แล้ว: ถูกตัดเป็น 100 ตอนที่มันสั่งคำสั่ง particle ครั้งถัดไป
  - ค่าที่ไม่ใช่ตัวเลข / ค่าติดลบ ไม่แตะต้อง
ปรับขีดจำกัด: แก้ PLIMIT_MAX_COUNT ใน mixin/ParticleEmitterLimitMixin.java
ต้องมี: Particle Mimicry 0.7.4+   (วางไว้ฝั่งเซิร์ฟเวอร์ หรือในโฟลเดอร์ mods ของเกมเดี่ยว)
Build: push ขึ้น GitHub แล้วดูแท็บ Actions -> Artifacts   ยังไม่ได้ compile/ทดสอบในเกม
