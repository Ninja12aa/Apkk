package androidx.window.embedding;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmbeddedActivityWindowInfo.kt */
/* loaded from: classes.dex */
public final class EmbeddedActivityWindowInfo {
    private final Rect boundsInParentHost;
    private final boolean isEmbedded;
    private final Rect parentHostBounds;

    public EmbeddedActivityWindowInfo(boolean z, Rect parentHostBounds, Rect boundsInParentHost) {
        Intrinsics.checkNotNullParameter(parentHostBounds, "parentHostBounds");
        Intrinsics.checkNotNullParameter(boundsInParentHost, "boundsInParentHost");
        this.isEmbedded = z;
        this.parentHostBounds = parentHostBounds;
        this.boundsInParentHost = boundsInParentHost;
    }

    public final boolean isEmbedded() {
        return this.isEmbedded;
    }

    public final Rect getParentHostBounds() {
        return this.parentHostBounds;
    }

    public final Rect getBoundsInParentHost() {
        return this.boundsInParentHost;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddedActivityWindowInfo)) {
            return false;
        }
        EmbeddedActivityWindowInfo embeddedActivityWindowInfo = (EmbeddedActivityWindowInfo) obj;
        return this.isEmbedded == embeddedActivityWindowInfo.isEmbedded && Intrinsics.areEqual(this.parentHostBounds, embeddedActivityWindowInfo.parentHostBounds) && Intrinsics.areEqual(this.boundsInParentHost, embeddedActivityWindowInfo.boundsInParentHost);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isEmbedded) * 31) + this.parentHostBounds.hashCode()) * 31) + this.boundsInParentHost.hashCode();
    }

    public String toString() {
        return "EmbeddedActivityWindowInfo{isEmbedded=" + this.isEmbedded + ", parentHostBounds=" + this.parentHostBounds + ", boundsInParentHost=" + this.boundsInParentHost + '}';
    }
}
