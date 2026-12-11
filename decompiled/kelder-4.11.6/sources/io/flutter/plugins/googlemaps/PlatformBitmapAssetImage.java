package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmapAssetImage {
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final double scale;
    private final PlatformDoublePair size;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapAssetImage fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformBitmapAssetImage(str, ((Double) obj).doubleValue(), (PlatformDoublePair) list.get(2));
        }

        private Companion() {
        }
    }

    public PlatformBitmapAssetImage(String name, double d4, PlatformDoublePair platformDoublePair) {
        kotlin.jvm.internal.l.f(name, "name");
        this.name = name;
        this.scale = d4;
        this.size = platformDoublePair;
    }

    public static /* synthetic */ PlatformBitmapAssetImage copy$default(PlatformBitmapAssetImage platformBitmapAssetImage, String str, double d4, PlatformDoublePair platformDoublePair, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformBitmapAssetImage.name;
        }
        if ((i5 & 2) != 0) {
            d4 = platformBitmapAssetImage.scale;
        }
        if ((i5 & 4) != 0) {
            platformDoublePair = platformBitmapAssetImage.size;
        }
        return platformBitmapAssetImage.copy(str, d4, platformDoublePair);
    }

    public final String component1() {
        return this.name;
    }

    public final double component2() {
        return this.scale;
    }

    public final PlatformDoublePair component3() {
        return this.size;
    }

    public final PlatformBitmapAssetImage copy(String name, double d4, PlatformDoublePair platformDoublePair) {
        kotlin.jvm.internal.l.f(name, "name");
        return new PlatformBitmapAssetImage(name, d4, platformDoublePair);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformBitmapAssetImage.class)) {
            if (this == obj) {
                return true;
            }
            PlatformBitmapAssetImage platformBitmapAssetImage = (PlatformBitmapAssetImage) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.name, platformBitmapAssetImage.name) && messagesPigeonUtils.deepEquals(Double.valueOf(this.scale), Double.valueOf(platformBitmapAssetImage.scale)) && messagesPigeonUtils.deepEquals(this.size, platformBitmapAssetImage.size)) {
                return true;
            }
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public final double getScale() {
        return this.scale;
    }

    public final PlatformDoublePair getSize() {
        return this.size;
    }

    public int hashCode() {
        int hashCode = PlatformBitmapAssetImage.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(this.name)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.scale))) * 31) + messagesPigeonUtils.deepHash(this.size);
    }

    public final List<Object> toList() {
        return G4.l.f(this.name, Double.valueOf(this.scale), this.size);
    }

    public String toString() {
        return "PlatformBitmapAssetImage(name=" + this.name + ", scale=" + this.scale + ", size=" + this.size + ")";
    }

    public /* synthetic */ PlatformBitmapAssetImage(String str, double d4, PlatformDoublePair platformDoublePair, int i5, kotlin.jvm.internal.f fVar) {
        this(str, d4, (i5 & 4) != 0 ? null : platformDoublePair);
    }
}
