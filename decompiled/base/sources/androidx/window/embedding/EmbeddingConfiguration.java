package androidx.window.embedding;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmbeddingConfiguration.kt */
/* loaded from: classes.dex */
public final class EmbeddingConfiguration {
    private final DimAreaBehavior dimAreaBehavior;

    public /* synthetic */ EmbeddingConfiguration(DimAreaBehavior dimAreaBehavior, DefaultConstructorMarker defaultConstructorMarker) {
        this(dimAreaBehavior);
    }

    private EmbeddingConfiguration(DimAreaBehavior dimAreaBehavior) {
        this.dimAreaBehavior = dimAreaBehavior;
    }

    public final DimAreaBehavior getDimAreaBehavior() {
        return this.dimAreaBehavior;
    }

    /* compiled from: EmbeddingConfiguration.kt */
    /* loaded from: classes.dex */
    public static final class DimAreaBehavior {
        private final int value;
        public static final Companion Companion = new Companion(null);
        public static final DimAreaBehavior UNDEFINED = new DimAreaBehavior(0);
        public static final DimAreaBehavior ON_ACTIVITY_STACK = new DimAreaBehavior(1);
        public static final DimAreaBehavior ON_TASK = new DimAreaBehavior(2);

        /* compiled from: EmbeddingConfiguration.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        private DimAreaBehavior(int i) {
            this.value = i;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("DimAreaBehavior=");
            int i = this.value;
            if (i == 0) {
                str = "UNDEFINED";
            } else if (i == 1) {
                str = "ON_ACTIVITY_STACK";
            } else if (i == 2) {
                str = "ON_TASK";
            } else {
                str = "UNKNOWN";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EmbeddingConfiguration) && Intrinsics.areEqual(this.dimAreaBehavior, ((EmbeddingConfiguration) obj).dimAreaBehavior);
    }

    public int hashCode() {
        return this.dimAreaBehavior.hashCode();
    }

    public String toString() {
        return "EmbeddingConfiguration{" + this.dimAreaBehavior + '}';
    }

    /* compiled from: EmbeddingConfiguration.kt */
    /* loaded from: classes.dex */
    public static final class Builder {
        private DimAreaBehavior mDimAreaBehavior = DimAreaBehavior.UNDEFINED;

        public final Builder setDimAreaBehavior(DimAreaBehavior area) {
            Intrinsics.checkNotNullParameter(area, "area");
            this.mDimAreaBehavior = area;
            return this;
        }

        public final EmbeddingConfiguration build() {
            return new EmbeddingConfiguration(this.mDimAreaBehavior, null);
        }
    }
}
