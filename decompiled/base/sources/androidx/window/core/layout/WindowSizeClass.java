package androidx.window.core.layout;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: WindowSizeClass.kt */
/* loaded from: classes.dex */
public final class WindowSizeClass {
    public static final Set BREAKPOINTS_V1;
    public static final Companion Companion = new Companion(null);
    private static final List HEIGHT_DP_BREAKPOINTS_V1;
    private static final List WIDTH_DP_BREAKPOINTS_V1;
    private final int minHeightDp;
    private final int minWidthDp;

    public static final WindowSizeClass compute(float f, float f2) {
        return Companion.compute(f, f2);
    }

    public WindowSizeClass(int i, int i2) {
        this.minWidthDp = i;
        this.minHeightDp = i2;
        if (i < 0) {
            throw new IllegalArgumentException(("Expected minWidthDp to be at least 0, minWidthDp: " + i + '.').toString());
        }
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Expected minHeightDp to be at least 0, minHeightDp: " + i2 + '.').toString());
    }

    public final int getMinWidthDp() {
        return this.minWidthDp;
    }

    public final int getMinHeightDp() {
        return this.minHeightDp;
    }

    public WindowSizeClass(float f, float f2) {
        this((int) f, (int) f2);
    }

    public final WindowWidthSizeClass getWindowWidthSizeClass() {
        return WindowWidthSizeClass.Companion.compute$window_core(this.minWidthDp);
    }

    public final WindowHeightSizeClass getWindowHeightSizeClass() {
        return WindowHeightSizeClass.Companion.compute$window_core(this.minHeightDp);
    }

    public final boolean isWidthAtLeastBreakpoint(int i) {
        return this.minWidthDp >= i;
    }

    public final boolean isHeightAtLeastBreakpoint(int i) {
        return this.minHeightDp >= i;
    }

    public final boolean isAtLeastBreakpoint(int i, int i2) {
        return isWidthAtLeastBreakpoint(i) && isHeightAtLeastBreakpoint(i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WindowSizeClass.class != obj.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) obj;
        return this.minWidthDp == windowSizeClass.minWidthDp && this.minHeightDp == windowSizeClass.minHeightDp;
    }

    public int hashCode() {
        return (this.minWidthDp * 31) + this.minHeightDp;
    }

    public String toString() {
        return "WindowSizeClass(minWidthDp=" + this.minWidthDp + ", minHeightDp=" + this.minHeightDp + ')';
    }

    /* compiled from: WindowSizeClass.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WindowSizeClass compute(float f, float f2) {
            int i = 0;
            int i2 = f >= 840.0f ? 840 : f >= 600.0f ? 600 : 0;
            if (f2 >= 900.0f) {
                i = 900;
            } else if (f2 >= 480.0f) {
                i = 480;
            }
            return new WindowSizeClass(i2, i);
        }
    }

    static {
        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 600, 840});
        WIDTH_DP_BREAKPOINTS_V1 = listOf;
        HEIGHT_DP_BREAKPOINTS_V1 = CollectionsKt.listOf((Object[]) new Integer[]{0, 480, 900});
        ArrayList arrayList = new ArrayList();
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            List list = HEIGHT_DP_BREAKPOINTS_V1;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new WindowSizeClass(intValue, ((Number) it2.next()).intValue()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        BREAKPOINTS_V1 = CollectionsKt.toSet(arrayList);
    }
}
