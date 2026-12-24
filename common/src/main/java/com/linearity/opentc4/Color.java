package com.linearity.opentc4;

import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.colorannotation.annotation.RGBColor;
import org.jetbrains.annotations.Range;

public record Color(int r, int g, int b, int a) {

    // ===== int ARGB 构造 =====
    public Color(@RGBColor int color) {
        this(getRedFromRGB(color), getGreenFromRGB(color), getBlueFromRGB(color), 255);
    }

    // ===== RGB 构造 =====
    public Color(int r, int g, int b) {
        this(r, g, b, 255);
    }

    public static @RGBColor int intoRGB(
            @Range(from = 0, to = 255) int r,
            @Range(from = 0, to = 255) int g,
            @Range(from = 0, to = 255) int b
    ) {
        return intoARGB(0, r, g, b);
    }

    public static @ARGBColor int intoARGB(
            @Range(from = 0, to = 255) int a,
            @Range(from = 0, to = 255) int r,
            @Range(from = 0, to = 255) int g,
            @Range(from = 0, to = 255) int b
    ) {
        return a << 24 + r << 16 + g << 8 + b;
    }

    public static int getRedFromRGB(@RGBColor int c) {
        return (c >> 16) & 0xFF;
    }

    public static int getGreenFromRGB(@RGBColor int c) {
        return (c >> 8) & 0xFF;
    }

    public static int getBlueFromRGB(@RGBColor int c) {
        return c & 0xFF;
    }

    // ===== getters =====
    public int getRed() {
        return r;
    }

    public int getGreen() {
        return g;
    }

    public int getBlue() {
        return b;
    }

    public int getAlpha() {
        return a;
    }

    // ===== 转回 int ARGB =====
    public @RGBColor int getRGB() {
        return (r << 16) | (g << 8) | b;
    }

    public @ARGBColor int getARGB() {
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }
}
