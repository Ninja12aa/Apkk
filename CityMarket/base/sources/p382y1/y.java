package p382y1;

import E0.L;
import E0.V;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f37791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f37792b;

    /* JADX INFO: compiled from: ViewUtils.java */
    public class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(y.f37791a.b(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            float fFloatValue = f10.floatValue();
            y.f37791a.c(view, fFloatValue);
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f37791a = new D();
        } else {
            f37791a = new C();
        }
        f37792b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    private y() {
    }

    public static void a(@NonNull View view, int i10, int i11, int i12, int i13) {
        f37791a.f(view, i10, i11, i12, i13);
    }
}
