package androidx.window.embedding;

import android.graphics.Rect;
import androidx.window.core.Bounds;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmbeddingBounds.kt */
/* loaded from: classes.dex */
public final class EmbeddingBounds {
    public static final EmbeddingBounds BOUNDS_EXPANDED;
    public static final EmbeddingBounds BOUNDS_HINGE_BOTTOM;
    public static final EmbeddingBounds BOUNDS_HINGE_LEFT;
    public static final EmbeddingBounds BOUNDS_HINGE_RIGHT;
    public static final EmbeddingBounds BOUNDS_HINGE_TOP;
    public static final Companion Companion = new Companion(null);
    private final Alignment alignment;
    private final Dimension height;
    private final Dimension width;

    public EmbeddingBounds(Alignment alignment, Dimension width, Dimension height) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.alignment = alignment;
        this.width = width;
        this.height = height;
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public String toString() {
        return "Bounds:{alignment=" + this.alignment + ", width=" + this.width + ", height=" + this.height + '}';
    }

    public int hashCode() {
        return (((this.alignment.hashCode() * 31) + this.width.hashCode()) * 31) + this.height.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingBounds)) {
            return false;
        }
        EmbeddingBounds embeddingBounds = (EmbeddingBounds) obj;
        return Intrinsics.areEqual(this.alignment, embeddingBounds.alignment) && Intrinsics.areEqual(this.width, embeddingBounds.width) && Intrinsics.areEqual(this.height, embeddingBounds.height);
    }

    public final boolean shouldUseFallbackDimensionForWidth$window_release(WindowLayoutInfo windowLayoutInfo) {
        Intrinsics.checkNotNullParameter(windowLayoutInfo, "windowLayoutInfo");
        if (Intrinsics.areEqual(this.width, Dimension.DIMENSION_HINGE)) {
            return !isVertical(windowLayoutInfo) || CollectionsKt.listOf((Object[]) new Alignment[]{Alignment.ALIGN_TOP, Alignment.ALIGN_BOTTOM}).contains(this.alignment);
        }
        return false;
    }

    public final boolean shouldUseFallbackDimensionForHeight$window_release(WindowLayoutInfo windowLayoutInfo) {
        Intrinsics.checkNotNullParameter(windowLayoutInfo, "windowLayoutInfo");
        if (Intrinsics.areEqual(this.height, Dimension.DIMENSION_HINGE)) {
            return !isHorizontal(windowLayoutInfo) || CollectionsKt.listOf((Object[]) new Alignment[]{Alignment.ALIGN_LEFT, Alignment.ALIGN_RIGHT}).contains(this.alignment);
        }
        return false;
    }

    private final boolean isHorizontal(WindowLayoutInfo windowLayoutInfo) {
        FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
        if (onlyFoldingFeatureOrNull == null) {
            return false;
        }
        return Intrinsics.areEqual(onlyFoldingFeatureOrNull.getOrientation(), FoldingFeature.Orientation.HORIZONTAL);
    }

    private final boolean isVertical(WindowLayoutInfo windowLayoutInfo) {
        FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
        if (onlyFoldingFeatureOrNull == null) {
            return false;
        }
        return Intrinsics.areEqual(onlyFoldingFeatureOrNull.getOrientation(), FoldingFeature.Orientation.VERTICAL);
    }

    private final FoldingFeature getOnlyFoldingFeatureOrNull(WindowLayoutInfo windowLayoutInfo) {
        List<DisplayFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        ArrayList arrayList = new ArrayList();
        for (Object obj : displayFeatures) {
            if (obj instanceof FoldingFeature) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (FoldingFeature) arrayList.get(0);
        }
        return null;
    }

    public final int getWidthInPixel$window_release(Bounds parentContainerBounds, WindowLayoutInfo windowLayoutInfo) {
        Dimension dimension;
        Intrinsics.checkNotNullParameter(parentContainerBounds, "parentContainerBounds");
        Intrinsics.checkNotNullParameter(windowLayoutInfo, "windowLayoutInfo");
        int width = parentContainerBounds.getWidth();
        if (shouldUseFallbackDimensionForWidth$window_release(windowLayoutInfo)) {
            dimension = Dimension.Companion.ratio(0.5f);
        } else {
            dimension = this.width;
        }
        if (dimension instanceof Dimension.Ratio) {
            return ((Dimension.Ratio) dimension).times$window_release(width);
        }
        if (dimension instanceof Dimension.Pixel) {
            return Math.min(width, ((Dimension.Pixel) dimension).getValue$window_release());
        }
        if (Intrinsics.areEqual(dimension, Dimension.DIMENSION_HINGE)) {
            FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
            Intrinsics.checkNotNull(onlyFoldingFeatureOrNull);
            Rect bounds = onlyFoldingFeatureOrNull.getBounds();
            Alignment alignment = this.alignment;
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_LEFT)) {
                return bounds.left - parentContainerBounds.getLeft();
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_RIGHT)) {
                return parentContainerBounds.getRight() - bounds.right;
            }
            throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + this + " taskBounds=" + parentContainerBounds + " windowLayoutInfo=" + windowLayoutInfo);
        }
        throw new IllegalArgumentException("Unhandled width dimension=" + this.width);
    }

    public final int getHeightInPixel$window_release(Bounds parentContainerBounds, WindowLayoutInfo windowLayoutInfo) {
        Dimension dimension;
        Intrinsics.checkNotNullParameter(parentContainerBounds, "parentContainerBounds");
        Intrinsics.checkNotNullParameter(windowLayoutInfo, "windowLayoutInfo");
        int height = parentContainerBounds.getHeight();
        if (shouldUseFallbackDimensionForHeight$window_release(windowLayoutInfo)) {
            dimension = Dimension.Companion.ratio(0.5f);
        } else {
            dimension = this.height;
        }
        if (dimension instanceof Dimension.Ratio) {
            return ((Dimension.Ratio) dimension).times$window_release(height);
        }
        if (dimension instanceof Dimension.Pixel) {
            return Math.min(height, ((Dimension.Pixel) dimension).getValue$window_release());
        }
        if (Intrinsics.areEqual(dimension, Dimension.DIMENSION_HINGE)) {
            FoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
            Intrinsics.checkNotNull(onlyFoldingFeatureOrNull);
            Rect bounds = onlyFoldingFeatureOrNull.getBounds();
            Alignment alignment = this.alignment;
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_TOP)) {
                return bounds.top - parentContainerBounds.getTop();
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_BOTTOM)) {
                return parentContainerBounds.getBottom() - bounds.bottom;
            }
            throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + this + " taskBounds=" + parentContainerBounds + " windowLayoutInfo=" + windowLayoutInfo);
        }
        throw new IllegalArgumentException("Unhandled width dimension=" + this.width);
    }

    /* compiled from: EmbeddingBounds.kt */
    /* loaded from: classes.dex */
    public static final class Alignment {
        private final int value;
        public static final Companion Companion = new Companion(null);
        public static final Alignment ALIGN_LEFT = new Alignment(0);
        public static final Alignment ALIGN_TOP = new Alignment(1);
        public static final Alignment ALIGN_RIGHT = new Alignment(2);
        public static final Alignment ALIGN_BOTTOM = new Alignment(3);

        public Alignment(int i) {
            this.value = i;
            if (i < 0 || i >= 4) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }

        public final int getValue$window_release() {
            return this.value;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Alignment) && this.value == ((Alignment) obj).value;
        }

        public int hashCode() {
            return this.value;
        }

        public String toString() {
            int i = this.value;
            if (i == 0) {
                return "left";
            }
            if (i == 1) {
                return "top";
            }
            if (i == 2) {
                return "right";
            }
            if (i == 3) {
                return "bottom";
            }
            return "unknown position:" + this.value;
        }

        /* compiled from: EmbeddingBounds.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: EmbeddingBounds.kt */
    /* loaded from: classes.dex */
    public static abstract class Dimension {
        public static final Companion Companion = new Companion(null);
        public static final Dimension DIMENSION_EXPANDED = new Ratio(1.0f);
        public static final Dimension DIMENSION_HINGE = new Dimension() { // from class: androidx.window.embedding.EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1
        };
        private final String description;

        public static final Dimension pixel(int i) {
            return Companion.pixel(i);
        }

        public static final Dimension ratio(float f) {
            return Companion.ratio(f);
        }

        public Dimension(String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            this.description = description;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Dimension) {
                return Intrinsics.areEqual(this.description, ((Dimension) obj).description);
            }
            return false;
        }

        public int hashCode() {
            return this.description.hashCode();
        }

        public String toString() {
            return this.description;
        }

        /* compiled from: EmbeddingBounds.kt */
        /* loaded from: classes.dex */
        public static final class Pixel extends Dimension {
            private final int value;

            public final int getValue$window_release() {
                return this.value;
            }

            public Pixel(int i) {
                super("dimension in pixel:" + i);
                this.value = i;
                if (i < 1) {
                    throw new IllegalArgumentException("Pixel value must be a positive integer.");
                }
            }
        }

        /* compiled from: EmbeddingBounds.kt */
        /* loaded from: classes.dex */
        public static final class Ratio extends Dimension {
            private final float value;

            public final float getValue$window_release() {
                return this.value;
            }

            public Ratio(float f) {
                super("dimension in ratio:" + f);
                this.value = f;
                if (f <= 0.0d || f > 1.0d) {
                    throw new IllegalArgumentException("Ratio must be in range (0.0, 1.0]");
                }
            }

            public final int times$window_release(int i) {
                return (int) (this.value * i);
            }
        }

        /* compiled from: EmbeddingBounds.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Dimension pixel(int i) {
                return new Pixel(i);
            }

            public final Dimension ratio(float f) {
                return new Ratio(f);
            }
        }
    }

    /* compiled from: EmbeddingBounds.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Bounds translateEmbeddingBounds$window_release(EmbeddingBounds embeddingBounds, Bounds parentContainerBounds, WindowLayoutInfo windowLayoutInfo) {
            Dimension width;
            Dimension height;
            Intrinsics.checkNotNullParameter(embeddingBounds, "embeddingBounds");
            Intrinsics.checkNotNullParameter(parentContainerBounds, "parentContainerBounds");
            Intrinsics.checkNotNullParameter(windowLayoutInfo, "windowLayoutInfo");
            Dimension width2 = embeddingBounds.getWidth();
            Dimension dimension = Dimension.DIMENSION_EXPANDED;
            if (Intrinsics.areEqual(width2, dimension) && Intrinsics.areEqual(embeddingBounds.getHeight(), dimension)) {
                return Bounds.Companion.getEMPTY_BOUNDS();
            }
            if (embeddingBounds.shouldUseFallbackDimensionForWidth$window_release(windowLayoutInfo)) {
                width = Dimension.Companion.ratio(0.5f);
            } else {
                width = embeddingBounds.getWidth();
            }
            if (embeddingBounds.shouldUseFallbackDimensionForHeight$window_release(windowLayoutInfo)) {
                height = Dimension.Companion.ratio(0.5f);
            } else {
                height = embeddingBounds.getHeight();
            }
            EmbeddingBounds embeddingBounds2 = new EmbeddingBounds(embeddingBounds.getAlignment(), width, height);
            int widthInPixel$window_release = embeddingBounds2.getWidthInPixel$window_release(parentContainerBounds, windowLayoutInfo);
            int heightInPixel$window_release = embeddingBounds2.getHeightInPixel$window_release(parentContainerBounds, windowLayoutInfo);
            int width3 = parentContainerBounds.getWidth();
            int height2 = parentContainerBounds.getHeight();
            if (widthInPixel$window_release == width3 && heightInPixel$window_release == height2) {
                return Bounds.Companion.getEMPTY_BOUNDS();
            }
            Bounds bounds = new Bounds(0, 0, widthInPixel$window_release, heightInPixel$window_release);
            Alignment alignment = embeddingBounds.getAlignment();
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_TOP)) {
                return EmbeddingBounds.Companion.offset(bounds, (width3 - widthInPixel$window_release) / 2, 0);
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_LEFT)) {
                return EmbeddingBounds.Companion.offset(bounds, 0, (height2 - heightInPixel$window_release) / 2);
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_BOTTOM)) {
                return EmbeddingBounds.Companion.offset(bounds, (width3 - widthInPixel$window_release) / 2, height2 - heightInPixel$window_release);
            }
            if (Intrinsics.areEqual(alignment, Alignment.ALIGN_RIGHT)) {
                return EmbeddingBounds.Companion.offset(bounds, width3 - widthInPixel$window_release, (height2 - heightInPixel$window_release) / 2);
            }
            throw new IllegalArgumentException("Unknown alignment: " + embeddingBounds.getAlignment());
        }

        private final Bounds offset(Bounds bounds, int i, int i2) {
            return new Bounds(bounds.getLeft() + i, bounds.getTop() + i2, bounds.getRight() + i, bounds.getBottom() + i2);
        }

        public final Bounds translateEmbeddingBounds$window_release(EmbeddingBounds embeddingBounds, ParentContainerInfo parentContainerInfo) {
            Intrinsics.checkNotNullParameter(embeddingBounds, "embeddingBounds");
            Intrinsics.checkNotNullParameter(parentContainerInfo, "parentContainerInfo");
            return translateEmbeddingBounds$window_release(embeddingBounds, parentContainerInfo.getWindowBounds(), parentContainerInfo.getWindowLayoutInfo());
        }
    }

    static {
        Alignment alignment = Alignment.ALIGN_TOP;
        Dimension dimension = Dimension.DIMENSION_EXPANDED;
        BOUNDS_EXPANDED = new EmbeddingBounds(alignment, dimension, dimension);
        Dimension dimension2 = Dimension.DIMENSION_HINGE;
        BOUNDS_HINGE_TOP = new EmbeddingBounds(alignment, dimension, dimension2);
        BOUNDS_HINGE_LEFT = new EmbeddingBounds(Alignment.ALIGN_LEFT, dimension2, dimension);
        BOUNDS_HINGE_BOTTOM = new EmbeddingBounds(Alignment.ALIGN_BOTTOM, dimension, dimension2);
        BOUNDS_HINGE_RIGHT = new EmbeddingBounds(Alignment.ALIGN_RIGHT, dimension2, dimension);
    }
}
