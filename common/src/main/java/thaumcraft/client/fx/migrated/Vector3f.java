package thaumcraft.client.fx.migrated;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;

public class Vector3f {
   public float x;
   public float y;
   public float z;

   public Vector3f(double x, double y, double z) {
      this.x = (float)x;
      this.y = (float)y;
      this.z = (float)z;
   }

   public Vector3f(BlockEntity tile) {
      var tilePos = tile.getBlockPos();
      this.x = (float)tilePos.getX() + 0.5F;
      this.y = (float)tilePos.getY() + 0.5F;
      this.z = (float)tilePos.getZ() + 0.5F;
   }

   public Vector3f(Entity entity) {
      this(entity.getX(), entity.getY(), entity.getZ());
   }

   public Vector3f add(Vector3f vec) {
      this.x += vec.x;
      this.y += vec.y;
      this.z += vec.z;
      return this;
   }

   public Vector3f sub(Vector3f vec) {
      this.x -= vec.x;
      this.y -= vec.y;
      this.z -= vec.z;
      return this;
   }

   public Vector3f scale(float scale) {
      this.x *= scale;
      this.y *= scale;
      this.z *= scale;
      return this;
   }

   public Vector3f scale(float scalex, float scaley, float scalez) {
      this.x *= scalex;
      this.y *= scaley;
      this.z *= scalez;
      return this;
   }

   public Vector3f normalize() {
      float length = this.length();
      this.x /= length;
      this.y /= length;
      this.z /= length;
      return this;
   }

   public float length() {
      return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public float lengthPow2() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public Vector3f copy() {
      return new Vector3f(this.x, this.y, this.z);
   }

   public static Vector3f crossProduct(Vector3f vec1, Vector3f vec2) {
      return new Vector3f(vec1.y * vec2.z - vec1.z * vec2.y, vec1.z * vec2.x - vec1.x * vec2.z, vec1.x * vec2.y - vec1.y * vec2.x);
   }

   //cross 100
   public static Vector3f xCrossProduct(Vector3f vec) {
      return new Vector3f(0.0F, vec.z, -vec.y);
   }

   //cross 001
   public static Vector3f zCrossProduct(Vector3f vec) {
      return new Vector3f(-vec.y, vec.x, 0.0F);
   }

   public static float dotProduct(Vector3f vec1, Vector3f vec2) {
      return vec1.x * vec2.x + vec1.y * vec2.y + vec1.z * vec2.z;
   }

   public static float angle(Vector3f vec1, Vector3f vec2) {
      return anglePreNorm(vec1.copy().normalize(), vec2.copy().normalize());
   }

   public static float anglePreNorm(Vector3f vec1, Vector3f vec2) {
      return (float)Math.acos(dotProduct(vec1, vec2));
   }

   public Vector3f rotate(float angle, Vector3f axis) {
      return WRMat4.rotationMat(angle, axis).translate(this);
   }

   public String toString() {
      return "[" + this.x + "," + this.y + "," + this.z + "]";
   }

   public Vec3 toVec3D() {
      return new Vec3(this.x, this.y, this.z);
   }

   public static Vector3f getPerpendicular(Vector3f vec) {
      return vec.z == 0.0F ? zCrossProduct(vec) : xCrossProduct(vec);
   }

   public boolean isZero() {
      return this.x == 0.0F && this.y == 0.0F && this.z == 0.0F;
   }
}
