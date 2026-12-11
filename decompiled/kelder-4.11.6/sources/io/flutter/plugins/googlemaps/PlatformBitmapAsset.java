package io.flutter.plugins.googlemaps;

import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class PlatformBitmapAsset {
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final String pkg;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapAsset fromList(List<? extends Object> list) {
            return new PlatformBitmapAsset((String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String"), (String) list.get(1));
        }

        private Companion() {
        }
    }

    public PlatformBitmapAsset(String name, String str) {
        kotlin.jvm.internal.l.f(name, "name");
        this.name = name;
        this.pkg = str;
    }

    public static /* synthetic */ PlatformBitmapAsset copy$default(PlatformBitmapAsset platformBitmapAsset, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformBitmapAsset.name;
        }
        if ((i5 & 2) != 0) {
            str2 = platformBitmapAsset.pkg;
        }
        return platformBitmapAsset.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.pkg;
    }

    public final PlatformBitmapAsset copy(String name, String str) {
        kotlin.jvm.internal.l.f(name, "name");
        return new PlatformBitmapAsset(name, str);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformBitmapAsset.class)) {
            if (this == obj) {
                return true;
            }
            PlatformBitmapAsset platformBitmapAsset = (PlatformBitmapAsset) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.name, platformBitmapAsset.name) && messagesPigeonUtils.deepEquals(this.pkg, platformBitmapAsset.pkg)) {
                return true;
            }
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public int hashCode() {
        int hashCode = PlatformBitmapAsset.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.name)) * 31) + messagesPigeonUtils.deepHash(this.pkg);
    }

    public final List<Object> toList() {
        return G4.l.f(this.name, this.pkg);
    }

    public String toString() {
        return AbstractC1781v.e("PlatformBitmapAsset(name=", this.name, ", pkg=", this.pkg, ")");
    }

    public /* synthetic */ PlatformBitmapAsset(String str, String str2, int i5, kotlin.jvm.internal.f fVar) {
        this(str, (i5 & 2) != 0 ? null : str2);
    }
}
