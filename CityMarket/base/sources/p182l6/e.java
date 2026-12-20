package p182l6;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CircularRevealWidget.java */
/* JADX INFO: loaded from: classes.dex */
public interface e extends l6.d.a {

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class b implements TypeEvaluator<C0415e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f33051b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0415e f33052a = new C0415e();

        @Override // android.animation.TypeEvaluator
        @NonNull
        public final C0415e evaluate(float f10, @NonNull C0415e c0415e, @NonNull C0415e c0415e2) {
            C0415e c0415e3 = c0415e;
            C0415e c0415e4 = c0415e2;
            float f11 = c0415e3.f33055a;
            float f12 = 1.0f - f10;
            float f13 = (c0415e4.f33055a * f10) + (f11 * f12);
            float f14 = c0415e3.f33056b;
            float f15 = (c0415e4.f33056b * f10) + (f14 * f12);
            float f16 = c0415e3.f33057c;
            float f17 = (f10 * c0415e4.f33057c) + (f12 * f16);
            C0415e c0415e5 = this.f33052a;
            c0415e5.f33055a = f13;
            c0415e5.f33056b = f15;
            c0415e5.f33057c = f17;
            return c0415e5;
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class c extends Property<e, C0415e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f33053a = new c("circularReveal");

        private c(String str) {
            super(C0415e.class, str);
        }

        @Override // android.util.Property
        public final C0415e get(@NonNull e eVar) {
            return eVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(@NonNull e eVar, C0415e c0415e) {
            eVar.setRevealInfo(c0415e);
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class d extends Property<e, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f33054a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @NonNull
        public final Integer get(@NonNull e eVar) {
            return Integer.valueOf(eVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(@NonNull e eVar, @NonNull Integer num) {
            eVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: l6.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class C0415e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f33055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f33056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f33057c;

        private C0415e() {
        }

        public C0415e(float f10, float f11, float f12) {
            this.f33055a = f10;
            this.f33056b = f11;
            this.f33057c = f12;
        }

        public C0415e(@NonNull C0415e c0415e) {
            this(c0415e.f33055a, c0415e.f33056b, c0415e.f33057c);
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    C0415e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(C0415e c0415e);
}
