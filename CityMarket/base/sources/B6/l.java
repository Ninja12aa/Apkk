package B6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final j f415m = new j(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f427l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public d f428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public d f429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public d f430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public d f431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public c f432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        public c f433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NonNull
        public c f434g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NonNull
        public c f435h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NonNull
        public f f436i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        public final f f437j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NonNull
        public final f f438k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NonNull
        public final f f439l;

        public b() {
            this.f428a = new k();
            this.f429b = new k();
            this.f430c = new k();
            this.f431d = new k();
            this.f432e = new B6.a(0.0f);
            this.f433f = new B6.a(0.0f);
            this.f434g = new B6.a(0.0f);
            this.f435h = new B6.a(0.0f);
            this.f436i = new f();
            this.f437j = new f();
            this.f438k = new f();
            this.f439l = new f();
        }

        public b(@NonNull l lVar) {
            this.f428a = new k();
            this.f429b = new k();
            this.f430c = new k();
            this.f431d = new k();
            this.f432e = new B6.a(0.0f);
            this.f433f = new B6.a(0.0f);
            this.f434g = new B6.a(0.0f);
            this.f435h = new B6.a(0.0f);
            this.f436i = new f();
            this.f437j = new f();
            this.f438k = new f();
            this.f439l = new f();
            this.f428a = lVar.f416a;
            this.f429b = lVar.f417b;
            this.f430c = lVar.f418c;
            this.f431d = lVar.f419d;
            this.f432e = lVar.f420e;
            this.f433f = lVar.f421f;
            this.f434g = lVar.f422g;
            this.f435h = lVar.f423h;
            this.f436i = lVar.f424i;
            this.f437j = lVar.f425j;
            this.f438k = lVar.f426k;
            this.f439l = lVar.f427l;
        }

        public static float b(d dVar) {
            if (dVar instanceof k) {
                return ((k) dVar).f414a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f368a;
            }
            return -1.0f;
        }

        @NonNull
        public final l a() {
            return new l(this);
        }

        @NonNull
        public final void c(float f10) {
            this.f435h = new B6.a(f10);
        }

        @NonNull
        public final void d(float f10) {
            this.f434g = new B6.a(f10);
        }

        @NonNull
        public final void e(float f10) {
            this.f432e = new B6.a(f10);
        }

        @NonNull
        public final void f(float f10) {
            this.f433f = new B6.a(f10);
        }
    }

    public l() {
        this.f416a = new k();
        this.f417b = new k();
        this.f418c = new k();
        this.f419d = new k();
        this.f420e = new B6.a(0.0f);
        this.f421f = new B6.a(0.0f);
        this.f422g = new B6.a(0.0f);
        this.f423h = new B6.a(0.0f);
        this.f424i = new f();
        this.f425j = new f();
        this.f426k = new f();
        this.f427l = new f();
    }

    private l(@NonNull b bVar) {
        this.f416a = bVar.f428a;
        this.f417b = bVar.f429b;
        this.f418c = bVar.f430c;
        this.f419d = bVar.f431d;
        this.f420e = bVar.f432e;
        this.f421f = bVar.f433f;
        this.f422g = bVar.f434g;
        this.f423h = bVar.f435h;
        this.f424i = bVar.f436i;
        this.f425j = bVar.f437j;
        this.f426k = bVar.f438k;
        this.f427l = bVar.f439l;
    }

    @NonNull
    public static b a(Context context, int i10, int i11, @NonNull c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(p006a6.a.f10544H);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(3, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(4, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(2, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(1, i12);
            c cVarD = d(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarD2 = d(typedArrayObtainStyledAttributes, 8, cVarD);
            c cVarD3 = d(typedArrayObtainStyledAttributes, 9, cVarD);
            c cVarD4 = d(typedArrayObtainStyledAttributes, 7, cVarD);
            c cVarD5 = d(typedArrayObtainStyledAttributes, 6, cVarD);
            b bVar = new b();
            d dVarA = i.a(i13);
            bVar.f428a = dVarA;
            float fB = b.b(dVarA);
            if (fB != -1.0f) {
                bVar.e(fB);
            }
            bVar.f432e = cVarD2;
            d dVarA2 = i.a(i14);
            bVar.f429b = dVarA2;
            float fB2 = b.b(dVarA2);
            if (fB2 != -1.0f) {
                bVar.f(fB2);
            }
            bVar.f433f = cVarD3;
            d dVarA3 = i.a(i15);
            bVar.f430c = dVarA3;
            float fB3 = b.b(dVarA3);
            if (fB3 != -1.0f) {
                bVar.d(fB3);
            }
            bVar.f434g = cVarD4;
            d dVarA4 = i.a(i16);
            bVar.f431d = dVarA4;
            float fB4 = b.b(dVarA4);
            if (fB4 != -1.0f) {
                bVar.c(fB4);
            }
            bVar.f435h = cVarD5;
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static b b(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        return c(context, attributeSet, i10, i11, new B6.a(0));
    }

    @NonNull
    public static b c(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, @NonNull c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10576z, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    @NonNull
    public static c d(TypedArray typedArray, int i10, @NonNull c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i11 = typedValuePeekValue.type;
        if (i11 == 5) {
            return new B6.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i11 == 6 ? new j(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean e(@NonNull RectF rectF) {
        boolean z10 = this.f427l.getClass().equals(f.class) && this.f425j.getClass().equals(f.class) && this.f424i.getClass().equals(f.class) && this.f426k.getClass().equals(f.class);
        float fA = this.f420e.a(rectF);
        return z10 && ((this.f421f.a(rectF) > fA ? 1 : (this.f421f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f423h.a(rectF) > fA ? 1 : (this.f423h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f422g.a(rectF) > fA ? 1 : (this.f422g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f417b instanceof k) && (this.f416a instanceof k) && (this.f418c instanceof k) && (this.f419d instanceof k));
    }
}
