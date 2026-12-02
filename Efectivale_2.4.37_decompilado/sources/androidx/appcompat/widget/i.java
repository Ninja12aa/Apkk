package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class i {

    /* renamed from: a, reason: collision with root package name */
    private final CompoundButton f1515a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f1516b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1517c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1518d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1519e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1520f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(CompoundButton compoundButton) {
        this.f1515a = compoundButton;
    }

    void a() {
        Drawable a7 = androidx.core.widget.c.a(this.f1515a);
        if (a7 != null) {
            if (this.f1518d || this.f1519e) {
                Drawable mutate = androidx.core.graphics.drawable.a.r(a7).mutate();
                if (this.f1518d) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1516b);
                }
                if (this.f1519e) {
                    androidx.core.graphics.drawable.a.p(mutate, this.f1517c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1515a.getDrawableState());
                }
                this.f1515a.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        return this.f1516b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        return this.f1517c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005f A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:9:0x0057, B:11:0x005f, B:12:0x0068, B:14:0x0070, B:21:0x003c, B:23:0x0044, B:25:0x004a), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:9:0x0057, B:11:0x005f, B:12:0x0068, B:14:0x0070, B:21:0x003c, B:23:0x0044, B:25:0x004a), top: B:2:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(AttributeSet attributeSet, int i6) {
        int n6;
        int i7;
        int i8;
        int n7;
        Context context = this.f1515a.getContext();
        int[] iArr = c.j.U0;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        CompoundButton compoundButton = this.f1515a;
        ViewCompat.n0(compoundButton, compoundButton.getContext(), iArr, attributeSet, v6.r(), i6, 0);
        try {
            int i9 = c.j.W0;
            if (v6.s(i9) && (n7 = v6.n(i9, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1515a;
                    compoundButton2.setButtonDrawable(d.a.b(compoundButton2.getContext(), n7));
                } catch (Resources.NotFoundException unused) {
                }
                i7 = c.j.X0;
                if (v6.s(i7)) {
                    androidx.core.widget.c.d(this.f1515a, v6.c(i7));
                }
                i8 = c.j.Y0;
                if (v6.s(i8)) {
                    androidx.core.widget.c.e(this.f1515a, c0.d(v6.k(i8, -1), null));
                }
                v6.w();
            }
            int i10 = c.j.V0;
            if (v6.s(i10) && (n6 = v6.n(i10, 0)) != 0) {
                CompoundButton compoundButton3 = this.f1515a;
                compoundButton3.setButtonDrawable(d.a.b(compoundButton3.getContext(), n6));
            }
            i7 = c.j.X0;
            if (v6.s(i7)) {
            }
            i8 = c.j.Y0;
            if (v6.s(i8)) {
            }
            v6.w();
        } catch (Throwable th) {
            v6.w();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        if (this.f1520f) {
            this.f1520f = false;
        } else {
            this.f1520f = true;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(ColorStateList colorStateList) {
        this.f1516b = colorStateList;
        this.f1518d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(PorterDuff.Mode mode) {
        this.f1517c = mode;
        this.f1519e = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i6) {
        return i6;
    }
}
