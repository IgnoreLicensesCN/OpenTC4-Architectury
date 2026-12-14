package com.linearity.opentc4.client;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;

import java.util.List;

public class MultiTextureAtlasSprite extends TextureAtlasSprite {
    public final List<TextureAtlasSprite> sprites;

    public MultiTextureAtlasSprite(List<TextureAtlasSprite> sprites) {
        super(sprites.getFirst().atlasLocation(), sprites.getFirst().contents(),
                (int) (sprites.getFirst().getX() / sprites.getFirst().getU0()),
                (int) (sprites.getFirst().getY() / sprites.getFirst().getV0()),
                sprites.getFirst().getX(),
                sprites.getFirst().getY()
        );
        this.sprites = sprites;
    }

    private TextureAtlasSprite first(){
        return sprites.getFirst();
    }


    public float getU(double d) {
        return first().getU(d);
    }

    public float getUOffset(float f) {
        return first().getUOffset(f);
    }

    public float getV0() {
        return first().getV0();
    }

    public float getV1() {
        return first().getV1();
    }

    public float getV(double d) {
        return first().getV(d);
    }

    public float getVOffset(float f) {
        return first().getVOffset(f);
    }

    public int getX() {
        return first().getX();
    }

    public int getY() {
        return first().getY();
    }

    public float getU0() {
        return first().getU0();
    }

    public float getU1() {
        return first().getU1();
    }
    public void uploadFirstFrame() {
        first().uploadFirstFrame();
    }

}
