package androidx.window.embedding;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayAttributes.kt */
/* loaded from: classes.dex */
public final class OverlayAttributes {
    private final EmbeddingBounds bounds;

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayAttributes() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OverlayAttributes(EmbeddingBounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.bounds = bounds;
    }

    public /* synthetic */ OverlayAttributes(EmbeddingBounds embeddingBounds, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? EmbeddingBounds.BOUNDS_EXPANDED : embeddingBounds);
    }

    public final EmbeddingBounds getBounds() {
        return this.bounds;
    }

    public String toString() {
        return OverlayAttributes.class.getSimpleName() + ": {bounds=" + this.bounds + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OverlayAttributes) {
            return Intrinsics.areEqual(this.bounds, ((OverlayAttributes) obj).bounds);
        }
        return false;
    }

    public int hashCode() {
        return this.bounds.hashCode();
    }

    /* compiled from: OverlayAttributes.kt */
    /* loaded from: classes.dex */
    public static final class Builder {
        private EmbeddingBounds bounds = EmbeddingBounds.BOUNDS_EXPANDED;

        public final Builder setBounds(EmbeddingBounds bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.bounds = bounds;
            return this;
        }

        public final OverlayAttributes build() {
            return new OverlayAttributes(this.bounds);
        }
    }
}
