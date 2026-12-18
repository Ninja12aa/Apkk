package androidx.window.embedding;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DividerAttributes.kt */
/* loaded from: classes.dex */
public abstract class DividerAttributes {
    public static final Companion Companion = new Companion(null);
    public static final DividerAttributes NO_DIVIDER = new DividerAttributes() { // from class: androidx.window.embedding.DividerAttributes$Companion$NO_DIVIDER$1
        @Override // androidx.window.embedding.DividerAttributes
        public String toString() {
            return "NO_DIVIDER";
        }
    };
    private final int color;
    private final int widthDp;

    public /* synthetic */ DividerAttributes(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }

    private DividerAttributes(int i, int i2) {
        this.widthDp = i;
        this.color = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ DividerAttributes(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -16777216 : i2);
    }

    public final int getWidthDp() {
        return this.widthDp;
    }

    public final int getColor() {
        return this.color;
    }

    public String toString() {
        return DividerAttributes.class.getSimpleName() + "{width=" + this.widthDp + ", color=" + this.color + '}';
    }

    /* compiled from: DividerAttributes.kt */
    /* loaded from: classes.dex */
    public static final class FixedDividerAttributes extends DividerAttributes {
        public /* synthetic */ FixedDividerAttributes(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2);
        }

        private FixedDividerAttributes(int i, int i2) {
            super(i, i2, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FixedDividerAttributes)) {
                return false;
            }
            FixedDividerAttributes fixedDividerAttributes = (FixedDividerAttributes) obj;
            return getWidthDp() == fixedDividerAttributes.getWidthDp() && getColor() == fixedDividerAttributes.getColor();
        }

        public int hashCode() {
            return (getWidthDp() * 31) + getColor();
        }

        /* compiled from: DividerAttributes.kt */
        /* loaded from: classes.dex */
        public static final class Builder {
            private int color;
            private int widthDp;

            public Builder() {
                this.widthDp = -1;
                this.color = -16777216;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Builder(FixedDividerAttributes original) {
                this();
                Intrinsics.checkNotNullParameter(original, "original");
                this.widthDp = original.getWidthDp();
                this.color = original.getColor();
            }

            public final Builder setWidthDp(int i) {
                DividerAttributes.Companion.validateWidth(i);
                this.widthDp = i;
                return this;
            }

            public final Builder setColor(int i) {
                DividerAttributes.Companion.validateColor(i);
                this.color = i;
                return this;
            }

            public final FixedDividerAttributes build() {
                return new FixedDividerAttributes(this.widthDp, this.color, null);
            }
        }
    }

    /* compiled from: DividerAttributes.kt */
    /* loaded from: classes.dex */
    public static final class DraggableDividerAttributes extends DividerAttributes {
        private final DragRange dragRange;

        public /* synthetic */ DraggableDividerAttributes(int i, int i2, DragRange dragRange, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, dragRange);
        }

        public final DragRange getDragRange() {
            return this.dragRange;
        }

        private DraggableDividerAttributes(int i, int i2, DragRange dragRange) {
            super(i, i2, null);
            this.dragRange = dragRange;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DraggableDividerAttributes)) {
                return false;
            }
            DraggableDividerAttributes draggableDividerAttributes = (DraggableDividerAttributes) obj;
            return getWidthDp() == draggableDividerAttributes.getWidthDp() && getColor() == draggableDividerAttributes.getColor() && Intrinsics.areEqual(this.dragRange, draggableDividerAttributes.dragRange);
        }

        public int hashCode() {
            return (((getWidthDp() * 31) + getColor()) * 31) + this.dragRange.hashCode();
        }

        @Override // androidx.window.embedding.DividerAttributes
        public String toString() {
            return DividerAttributes.class.getSimpleName() + "{width=" + getWidthDp() + ", color=" + getColor() + ", primaryContainerDragRange=" + this.dragRange + '}';
        }

        /* compiled from: DividerAttributes.kt */
        /* loaded from: classes.dex */
        public static final class Builder {
            private int color;
            private DragRange dragRange;
            private int widthDp;

            public Builder() {
                this.widthDp = -1;
                this.color = -16777216;
                this.dragRange = DragRange.DRAG_RANGE_SYSTEM_DEFAULT;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Builder(DraggableDividerAttributes original) {
                this();
                Intrinsics.checkNotNullParameter(original, "original");
                this.widthDp = original.getWidthDp();
                this.dragRange = original.getDragRange();
                this.color = original.getColor();
            }

            public final Builder setWidthDp(int i) {
                DividerAttributes.Companion.validateWidth(i);
                this.widthDp = i;
                return this;
            }

            public final Builder setColor(int i) {
                DividerAttributes.Companion.validateColor(i);
                this.color = i;
                return this;
            }

            public final Builder setDragRange(DragRange dragRange) {
                Intrinsics.checkNotNullParameter(dragRange, "dragRange");
                this.dragRange = dragRange;
                return this;
            }

            public final DraggableDividerAttributes build() {
                return new DraggableDividerAttributes(this.widthDp, this.color, this.dragRange, null);
            }
        }
    }

    /* compiled from: DividerAttributes.kt */
    /* loaded from: classes.dex */
    public static abstract class DragRange {
        public static final Companion Companion = new Companion(null);
        public static final DragRange DRAG_RANGE_SYSTEM_DEFAULT = new DragRange() { // from class: androidx.window.embedding.DividerAttributes$DragRange$Companion$DRAG_RANGE_SYSTEM_DEFAULT$1
            public String toString() {
                return "DRAG_RANGE_SYSTEM_DEFAULT";
            }
        };

        public /* synthetic */ DragRange(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DragRange() {
        }

        /* compiled from: DividerAttributes.kt */
        /* loaded from: classes.dex */
        public static final class SplitRatioDragRange extends DragRange {
            private final float maxRatio;
            private final float minRatio;

            public final float getMinRatio() {
                return this.minRatio;
            }

            public final float getMaxRatio() {
                return this.maxRatio;
            }

            public SplitRatioDragRange(float f, float f2) {
                super(null);
                this.minRatio = f;
                this.maxRatio = f2;
                if (f <= 0.0d || f >= 1.0d) {
                    throw new IllegalArgumentException("minRatio must be in the interval (0.0, 1.0)");
                }
                if (f2 <= 0.0d || f2 >= 1.0d) {
                    throw new IllegalArgumentException("maxRatio must be in the interval (0.0, 1.0)");
                }
                if (f > f2) {
                    throw new IllegalArgumentException("minRatio must be less than or equal to maxRatio");
                }
            }

            public String toString() {
                return "SplitRatioDragRange[" + this.minRatio + ", " + this.maxRatio + ']';
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SplitRatioDragRange)) {
                    return false;
                }
                SplitRatioDragRange splitRatioDragRange = (SplitRatioDragRange) obj;
                return this.minRatio == splitRatioDragRange.minRatio && this.maxRatio == splitRatioDragRange.maxRatio;
            }

            public int hashCode() {
                return (Float.hashCode(this.minRatio) * 31) + Float.hashCode(this.maxRatio);
            }
        }

        /* compiled from: DividerAttributes.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: DividerAttributes.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int alpha(int i) {
            return i >>> 24;
        }

        private Companion() {
        }

        public final DividerAttributes createDividerAttributes$window_release(int i, int i2, int i3, float f, float f2) {
            if (i == 0) {
                return new FixedDividerAttributes.Builder().setWidthDp(i2).setColor(i3).build();
            }
            if (i == 1) {
                DraggableDividerAttributes.Builder color = new DraggableDividerAttributes.Builder().setWidthDp(i2).setColor(i3);
                if (f == -1.0f || f2 == -1.0f) {
                    color.setDragRange(DragRange.DRAG_RANGE_SYSTEM_DEFAULT);
                } else {
                    color.setDragRange(new DragRange.SplitRatioDragRange(f, f2));
                }
                return color.build();
            }
            throw new IllegalArgumentException("Got unknown divider type " + i + '!');
        }

        public final void validateXmlDividerAttributes$window_release(int i, boolean z, boolean z2) {
            if (i == 1) {
                return;
            }
            if (z) {
                throw new IllegalArgumentException("Fixed divider does not allow attribute dragRangeMinRatio!");
            }
            if (z2) {
                throw new IllegalArgumentException("Fixed divider does not allow attribute dragRangeMaxRatio!");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateWidth(int i) {
            if (i == -1 || i >= 0) {
                return;
            }
            throw new IllegalArgumentException(("widthDp must be greater than or equal to 0 or WIDTH_SYSTEM_DEFAULT. Got: " + i).toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateColor(int i) {
            if (alpha(i) == 255) {
                return;
            }
            throw new IllegalArgumentException(("Divider color must be opaque. Got: " + Integer.toHexString(i)).toString());
        }
    }
}
