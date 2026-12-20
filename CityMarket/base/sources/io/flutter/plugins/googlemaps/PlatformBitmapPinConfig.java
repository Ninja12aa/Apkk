package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\n\u0010$\u001a\u00020\tHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapPinConfig;", "", "backgroundColor", "Lio/flutter/plugins/googlemaps/PlatformColor;", "borderColor", "glyphColor", "glyphBitmap", "Lio/flutter/plugins/googlemaps/PlatformBitmap;", "glyphText", "", "glyphTextColor", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformColor;Lio/flutter/plugins/googlemaps/PlatformColor;Lio/flutter/plugins/googlemaps/PlatformColor;Lio/flutter/plugins/googlemaps/PlatformBitmap;Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformColor;)V", "getBackgroundColor", "()Lio/flutter/plugins/googlemaps/PlatformColor;", "getBorderColor", "getGlyphColor", "getGlyphBitmap", "()Lio/flutter/plugins/googlemaps/PlatformBitmap;", "getGlyphText", "()Ljava/lang/String;", "getGlyphTextColor", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformBitmapPinConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final PlatformColor backgroundColor;

    @Nullable
    private final PlatformColor borderColor;

    @Nullable
    private final PlatformBitmap glyphBitmap;

    @Nullable
    private final PlatformColor glyphColor;

    @Nullable
    private final String glyphText;

    @Nullable
    private final PlatformColor glyphTextColor;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapPinConfig$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformBitmapPinConfig;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformBitmapPinConfig fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            return new PlatformBitmapPinConfig((PlatformColor) pigeonVar_list.get(0), (PlatformColor) pigeonVar_list.get(1), (PlatformColor) pigeonVar_list.get(2), (PlatformBitmap) pigeonVar_list.get(3), (String) pigeonVar_list.get(4), (PlatformColor) pigeonVar_list.get(5));
        }
    }

    public PlatformBitmapPinConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public PlatformBitmapPinConfig(@Nullable PlatformColor platformColor, @Nullable PlatformColor platformColor2, @Nullable PlatformColor platformColor3, @Nullable PlatformBitmap platformBitmap, @Nullable String str, @Nullable PlatformColor platformColor4) {
        this.backgroundColor = platformColor;
        this.borderColor = platformColor2;
        this.glyphColor = platformColor3;
        this.glyphBitmap = platformBitmap;
        this.glyphText = str;
        this.glyphTextColor = platformColor4;
    }

    public /* synthetic */ PlatformBitmapPinConfig(PlatformColor platformColor, PlatformColor platformColor2, PlatformColor platformColor3, PlatformBitmap platformBitmap, String str, PlatformColor platformColor4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : platformColor, (i10 & 2) != 0 ? null : platformColor2, (i10 & 4) != 0 ? null : platformColor3, (i10 & 8) != 0 ? null : platformBitmap, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : platformColor4);
    }

    public static /* synthetic */ PlatformBitmapPinConfig copy$default(PlatformBitmapPinConfig platformBitmapPinConfig, PlatformColor platformColor, PlatformColor platformColor2, PlatformColor platformColor3, PlatformBitmap platformBitmap, String str, PlatformColor platformColor4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformColor = platformBitmapPinConfig.backgroundColor;
        }
        if ((i10 & 2) != 0) {
            platformColor2 = platformBitmapPinConfig.borderColor;
        }
        PlatformColor platformColor5 = platformColor2;
        if ((i10 & 4) != 0) {
            platformColor3 = platformBitmapPinConfig.glyphColor;
        }
        PlatformColor platformColor6 = platformColor3;
        if ((i10 & 8) != 0) {
            platformBitmap = platformBitmapPinConfig.glyphBitmap;
        }
        PlatformBitmap platformBitmap2 = platformBitmap;
        if ((i10 & 16) != 0) {
            str = platformBitmapPinConfig.glyphText;
        }
        String str2 = str;
        if ((i10 & 32) != 0) {
            platformColor4 = platformBitmapPinConfig.glyphTextColor;
        }
        return platformBitmapPinConfig.copy(platformColor, platformColor5, platformColor6, platformBitmap2, str2, platformColor4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformColor getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformColor getBorderColor() {
        return this.borderColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformColor getGlyphColor() {
        return this.glyphColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlatformBitmap getGlyphBitmap() {
        return this.glyphBitmap;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGlyphText() {
        return this.glyphText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PlatformColor getGlyphTextColor() {
        return this.glyphTextColor;
    }

    @NotNull
    public final PlatformBitmapPinConfig copy(@Nullable PlatformColor backgroundColor, @Nullable PlatformColor borderColor, @Nullable PlatformColor glyphColor, @Nullable PlatformBitmap glyphBitmap, @Nullable String glyphText, @Nullable PlatformColor glyphTextColor) {
        return new PlatformBitmapPinConfig(backgroundColor, borderColor, glyphColor, glyphBitmap, glyphText, glyphTextColor);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformBitmapPinConfig.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformBitmapPinConfig platformBitmapPinConfig = (PlatformBitmapPinConfig) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.backgroundColor, platformBitmapPinConfig.backgroundColor) && messagesPigeonUtils.deepEquals(this.borderColor, platformBitmapPinConfig.borderColor) && messagesPigeonUtils.deepEquals(this.glyphColor, platformBitmapPinConfig.glyphColor) && messagesPigeonUtils.deepEquals(this.glyphBitmap, platformBitmapPinConfig.glyphBitmap) && messagesPigeonUtils.deepEquals(this.glyphText, platformBitmapPinConfig.glyphText) && messagesPigeonUtils.deepEquals(this.glyphTextColor, platformBitmapPinConfig.glyphTextColor);
    }

    @Nullable
    public final PlatformColor getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final PlatformColor getBorderColor() {
        return this.borderColor;
    }

    @Nullable
    public final PlatformBitmap getGlyphBitmap() {
        return this.glyphBitmap;
    }

    @Nullable
    public final PlatformColor getGlyphColor() {
        return this.glyphColor;
    }

    @Nullable
    public final String getGlyphText() {
        return this.glyphText;
    }

    @Nullable
    public final PlatformColor getGlyphTextColor() {
        return this.glyphTextColor;
    }

    public int hashCode() {
        int iHashCode = PlatformBitmapPinConfig.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((iHashCode + messagesPigeonUtils.deepHash(this.backgroundColor)) * 31) + messagesPigeonUtils.deepHash(this.borderColor)) * 31) + messagesPigeonUtils.deepHash(this.glyphColor)) * 31) + messagesPigeonUtils.deepHash(this.glyphBitmap)) * 31) + messagesPigeonUtils.deepHash(this.glyphText)) * 31) + messagesPigeonUtils.deepHash(this.glyphTextColor);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.backgroundColor, this.borderColor, this.glyphColor, this.glyphBitmap, this.glyphText, this.glyphTextColor);
    }

    @NotNull
    public String toString() {
        return "PlatformBitmapPinConfig(backgroundColor=" + this.backgroundColor + ", borderColor=" + this.borderColor + ", glyphColor=" + this.glyphColor + ", glyphBitmap=" + this.glyphBitmap + ", glyphText=" + this.glyphText + ", glyphTextColor=" + this.glyphTextColor + ")";
    }
}
