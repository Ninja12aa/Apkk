package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmap {
    public static final Companion Companion = new Companion(null);
    private final Object bitmap;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmap fromList(List<? extends Object> list) {
            return new PlatformBitmap(android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Any"));
        }

        private Companion() {
        }
    }

    public PlatformBitmap(Object bitmap) {
        kotlin.jvm.internal.l.f(bitmap, "bitmap");
        this.bitmap = bitmap;
    }

    public static /* synthetic */ PlatformBitmap copy$default(PlatformBitmap platformBitmap, Object obj, int i5, Object obj2) {
        if ((i5 & 1) != 0) {
            obj = platformBitmap.bitmap;
        }
        return platformBitmap.copy(obj);
    }

    public final Object component1() {
        return this.bitmap;
    }

    public final PlatformBitmap copy(Object bitmap) {
        kotlin.jvm.internal.l.f(bitmap, "bitmap");
        return new PlatformBitmap(bitmap);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformBitmap.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.bitmap, ((PlatformBitmap) obj).bitmap);
    }

    public final Object getBitmap() {
        return this.bitmap;
    }

    public int hashCode() {
        return (PlatformBitmap.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.bitmap);
    }

    public final List<Object> toList() {
        return G4.l.e(this.bitmap);
    }

    public String toString() {
        return "PlatformBitmap(bitmap=" + this.bitmap + ")";
    }
}
