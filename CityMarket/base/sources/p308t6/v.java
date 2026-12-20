package p308t6;

import E0.InterfaceC0600v;
import E0.L;
import E0.V;
import E0.a0;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: compiled from: ViewUtils.java */
    public class a implements InterfaceC0600v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f36176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f36177b;

        public a(b bVar, c cVar) {
            this.f36176a = bVar;
            this.f36177b = cVar;
        }

        @Override // E0.InterfaceC0600v
        public final a0 onApplyWindowInsets(View view, a0 a0Var) {
            return this.f36176a.e(view, a0Var, new c(this.f36177b));
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public interface b {
        a0 e(View view, a0 a0Var, c cVar);
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36181d;

        public c(int i10, int i11, int i12, int i13) {
            this.f36178a = i10;
            this.f36179b = i11;
            this.f36180c = i12;
            this.f36181d = i13;
        }

        public c(@NonNull c cVar) {
            this.f36178a = cVar.f36178a;
            this.f36179b = cVar.f36179b;
            this.f36180c = cVar.f36180c;
            this.f36181d = cVar.f36181d;
        }
    }

    private v() {
    }

    @NonNull
    public static Rect a(@NonNull View view, @NonNull View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i12 = i10 - iArr2[0];
        int i13 = i11 - iArr2[1];
        return new Rect(i12, i13, view2.getWidth() + i12, view2.getHeight() + i13);
    }

    public static void b(@NonNull View view, @NonNull b bVar) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        L.d.u(view, new a(bVar, new c(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        if (view.isAttachedToWindow()) {
            L.c.c(view);
        } else {
            view.addOnAttachStateChangeListener(new w());
        }
    }

    public static boolean c(View view) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode d(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
