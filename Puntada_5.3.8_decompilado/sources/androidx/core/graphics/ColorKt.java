package androidx.core.graphics;

import android.graphics.Color;
import android.graphics.ColorSpace;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class ColorKt {
    public static final int component1(@ColorInt int i) {
        return (i >> 24) & 255;
    }

    public static final int component2(@ColorInt int i) {
        return (i >> 16) & 255;
    }

    public static final int component3(@ColorInt int i) {
        return (i >> 8) & 255;
    }

    public static final int component4(@ColorInt int i) {
        return i & 255;
    }

    public static final int getAlpha(@ColorInt int i) {
        return (i >> 24) & 255;
    }

    public static final int getBlue(@ColorInt int i) {
        return i & 255;
    }

    public static final int getGreen(@ColorInt int i) {
        return (i >> 8) & 255;
    }

    public static final int getRed(@ColorInt int i) {
        return (i >> 16) & 255;
    }

    @RequiresApi
    public static final float component1(@NotNull Color color) {
        float component;
        component = color.getComponent(0);
        return component;
    }

    @RequiresApi
    public static final float component2(@NotNull Color color) {
        float component;
        component = color.getComponent(1);
        return component;
    }

    @RequiresApi
    public static final float component3(@NotNull Color color) {
        float component;
        component = color.getComponent(2);
        return component;
    }

    @RequiresApi
    public static final float component4(@NotNull Color color) {
        float component;
        component = color.getComponent(3);
        return component;
    }

    @RequiresApi
    @NotNull
    public static final Color plus(@NotNull Color color, @NotNull Color color2) {
        return ColorUtils.compositeColors(color2, color);
    }

    @RequiresApi
    public static final float getLuminance(@ColorInt int i) {
        float luminance;
        luminance = Color.luminance(i);
        return luminance;
    }

    @RequiresApi
    @NotNull
    public static final Color toColor(@ColorInt int i) {
        Color valueOf;
        valueOf = Color.valueOf(i);
        return valueOf;
    }

    @RequiresApi
    public static final long toColorLong(@ColorInt int i) {
        long pack;
        pack = Color.pack(i);
        return pack;
    }

    @RequiresApi
    public static final float component1(long j) {
        float red;
        red = Color.red(j);
        return red;
    }

    @RequiresApi
    public static final float component2(long j) {
        float green;
        green = Color.green(j);
        return green;
    }

    @RequiresApi
    public static final float component3(long j) {
        float blue;
        blue = Color.blue(j);
        return blue;
    }

    @RequiresApi
    public static final float component4(long j) {
        float alpha;
        alpha = Color.alpha(j);
        return alpha;
    }

    @RequiresApi
    public static final float getAlpha(long j) {
        float alpha;
        alpha = Color.alpha(j);
        return alpha;
    }

    @RequiresApi
    public static final float getRed(long j) {
        float red;
        red = Color.red(j);
        return red;
    }

    @RequiresApi
    public static final float getGreen(long j) {
        float green;
        green = Color.green(j);
        return green;
    }

    @RequiresApi
    public static final float getBlue(long j) {
        float blue;
        blue = Color.blue(j);
        return blue;
    }

    @RequiresApi
    public static final float getLuminance(long j) {
        float luminance;
        luminance = Color.luminance(j);
        return luminance;
    }

    @RequiresApi
    @NotNull
    public static final Color toColor(long j) {
        Color valueOf;
        valueOf = Color.valueOf(j);
        return valueOf;
    }

    @ColorInt
    @RequiresApi
    public static final int toColorInt(long j) {
        int argb;
        argb = Color.toArgb(j);
        return argb;
    }

    @RequiresApi
    public static final boolean isSrgb(long j) {
        boolean isSrgb;
        isSrgb = Color.isSrgb(j);
        return isSrgb;
    }

    @RequiresApi
    public static final boolean isWideGamut(long j) {
        boolean isWideGamut;
        isWideGamut = Color.isWideGamut(j);
        return isWideGamut;
    }

    @RequiresApi
    @NotNull
    public static final ColorSpace getColorSpace(long j) {
        ColorSpace colorSpace;
        colorSpace = Color.colorSpace(j);
        return colorSpace;
    }

    @RequiresApi
    public static final long convertTo(@ColorInt int i, @NotNull ColorSpace.Named named) {
        ColorSpace colorSpace;
        long convert;
        colorSpace = ColorSpace.get(named);
        convert = Color.convert(i, colorSpace);
        return convert;
    }

    @RequiresApi
    public static final long convertTo(@ColorInt int i, @NotNull ColorSpace colorSpace) {
        long convert;
        convert = Color.convert(i, colorSpace);
        return convert;
    }

    @RequiresApi
    public static final long convertTo(long j, @NotNull ColorSpace.Named named) {
        ColorSpace colorSpace;
        long convert;
        colorSpace = ColorSpace.get(named);
        convert = Color.convert(j, colorSpace);
        return convert;
    }

    @RequiresApi
    public static final long convertTo(long j, @NotNull ColorSpace colorSpace) {
        long convert;
        convert = Color.convert(j, colorSpace);
        return convert;
    }

    @RequiresApi
    @NotNull
    public static final Color convertTo(@NotNull Color color, @NotNull ColorSpace.Named named) {
        ColorSpace colorSpace;
        Color convert;
        colorSpace = ColorSpace.get(named);
        convert = color.convert(colorSpace);
        return convert;
    }

    @RequiresApi
    @NotNull
    public static final Color convertTo(@NotNull Color color, @NotNull ColorSpace colorSpace) {
        Color convert;
        convert = color.convert(colorSpace);
        return convert;
    }

    @ColorInt
    public static final int toColorInt(@NotNull String str) {
        return Color.parseColor(str);
    }
}
