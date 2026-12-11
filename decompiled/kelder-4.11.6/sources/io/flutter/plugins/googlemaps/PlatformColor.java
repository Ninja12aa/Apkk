package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformColor {
    public static final Companion Companion = new Companion(null);
    private final long argbValue;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformColor fromList(List<? extends Object> list) {
            return new PlatformColor(((Long) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Long")).longValue());
        }

        private Companion() {
        }
    }

    public PlatformColor(long j) {
        this.argbValue = j;
    }

    public static /* synthetic */ PlatformColor copy$default(PlatformColor platformColor, long j, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j = platformColor.argbValue;
        }
        return platformColor.copy(j);
    }

    public final long component1() {
        return this.argbValue;
    }

    public final PlatformColor copy(long j) {
        return new PlatformColor(j);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformColor.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Long.valueOf(this.argbValue), Long.valueOf(((PlatformColor) obj).argbValue));
    }

    public final long getArgbValue() {
        return this.argbValue;
    }

    public int hashCode() {
        return (PlatformColor.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Long.valueOf(this.argbValue));
    }

    public final List<Object> toList() {
        return G4.l.e(Long.valueOf(this.argbValue));
    }

    public String toString() {
        return "PlatformColor(argbValue=" + this.argbValue + ")";
    }
}
