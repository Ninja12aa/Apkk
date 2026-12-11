package io.flutter.plugins.googlemaps;

import B.AbstractC0020i;
import java.util.List;

/* loaded from: classes.dex */
public final class PlatformClusterManager {
    public static final Companion Companion = new Companion(null);
    private final String identifier;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformClusterManager fromList(List<? extends Object> list) {
            return new PlatformClusterManager((String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String"));
        }

        private Companion() {
        }
    }

    public PlatformClusterManager(String identifier) {
        kotlin.jvm.internal.l.f(identifier, "identifier");
        this.identifier = identifier;
    }

    public static /* synthetic */ PlatformClusterManager copy$default(PlatformClusterManager platformClusterManager, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformClusterManager.identifier;
        }
        return platformClusterManager.copy(str);
    }

    public final String component1() {
        return this.identifier;
    }

    public final PlatformClusterManager copy(String identifier) {
        kotlin.jvm.internal.l.f(identifier, "identifier");
        return new PlatformClusterManager(identifier);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformClusterManager.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.identifier, ((PlatformClusterManager) obj).identifier);
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        return (PlatformClusterManager.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.identifier);
    }

    public final List<Object> toList() {
        return G4.l.e(this.identifier);
    }

    public String toString() {
        return AbstractC0020i.j("PlatformClusterManager(identifier=", this.identifier, ")");
    }
}
