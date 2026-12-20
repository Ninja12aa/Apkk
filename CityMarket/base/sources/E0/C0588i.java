package E0;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: E0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayCutoutCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0588i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f1591a;

    /* JADX INFO: renamed from: E0.i$a */
    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    public static class a {
        private a() {
        }

        public static DisplayCutout a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        public static List<Rect> b(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        public static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        public static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        public static int e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        public static int f(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    /* JADX INFO: renamed from: E0.i$b */
    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    public static class b {
        private b() {
        }

        public static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4);
        }
    }

    /* JADX INFO: renamed from: E0.i$c */
    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    public static class c {
        private c() {
        }

        public static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        public static Insets b(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    public C0588i(Rect rect, List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? a.a(rect, list) : null);
    }

    private C0588i(DisplayCutout displayCutout) {
        this.f1591a = displayCutout;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0588i(@NonNull p318u0.b bVar, Rect rect, Rect rect2, Rect rect3, Rect rect4, @NonNull p318u0.b bVar2) {
        DisplayCutout displayCutoutA;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            displayCutoutA = c.a(bVar.d(), rect, rect2, rect3, rect4, bVar2.d());
        } else if (i10 >= 29) {
            displayCutoutA = b.a(bVar.d(), rect, rect2, rect3, rect4);
        } else if (i10 >= 28) {
            Rect rect5 = new Rect(bVar.f36476a, bVar.f36477b, bVar.f36478c, bVar.f36479d);
            ArrayList arrayList = new ArrayList();
            if (rect != null) {
                arrayList.add(rect);
            }
            if (rect2 != null) {
                arrayList.add(rect2);
            }
            if (rect3 != null) {
                arrayList.add(rect3);
            }
            if (rect4 != null) {
                arrayList.add(rect4);
            }
            displayCutoutA = a.a(rect5, arrayList);
        } else {
            displayCutoutA = null;
        }
        this(displayCutoutA);
    }

    public static C0588i a(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C0588i(displayCutout);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0588i.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1591a, ((C0588i) obj).f1591a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f1591a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    @NonNull
    public final String toString() {
        return "DisplayCutoutCompat{" + this.f1591a + "}";
    }
}
