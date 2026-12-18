package androidx.core.view.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.DoNotInline;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class r {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static int a(AccessibilityRecord accessibilityRecord) {
            return accessibilityRecord.getMaxScrollX();
        }

        @DoNotInline
        static int b(AccessibilityRecord accessibilityRecord) {
            return accessibilityRecord.getMaxScrollY();
        }

        @DoNotInline
        static void c(AccessibilityRecord accessibilityRecord, int i6) {
            accessibilityRecord.setMaxScrollX(i6);
        }

        @DoNotInline
        static void d(AccessibilityRecord accessibilityRecord, int i6) {
            accessibilityRecord.setMaxScrollY(i6);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static class b {
        @DoNotInline
        static void a(AccessibilityRecord accessibilityRecord, View view, int i6) {
            accessibilityRecord.setSource(view, i6);
        }
    }

    public static void a(AccessibilityRecord accessibilityRecord, int i6) {
        a.c(accessibilityRecord, i6);
    }

    public static void b(AccessibilityRecord accessibilityRecord, int i6) {
        a.d(accessibilityRecord, i6);
    }

    public static void c(AccessibilityRecord accessibilityRecord, View view, int i6) {
        b.a(accessibilityRecord, view, i6);
    }
}
