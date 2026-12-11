package w0;

import android.text.TextUtils;
import android.view.View;

/* renamed from: w0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1838x extends H4.f {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f12377W;

    public C1838x(int i5, Class cls, int i6, int i7, int i8) {
        this.f12377W = i8;
        this.f2032S = i5;
        this.f2035V = cls;
        this.f2034U = i6;
        this.f2033T = i7;
    }

    @Override // H4.f
    public final Object c(View view) {
        switch (this.f12377W) {
            case 0:
                return E.a(view);
            default:
                return G.b(view);
        }
    }

    @Override // H4.f
    public final void d(View view, CharSequence charSequence) {
        switch (this.f12377W) {
            case 0:
                E.d(view, charSequence);
                break;
            default:
                G.c(view, charSequence);
                break;
        }
    }

    @Override // H4.f
    public final boolean g(Object obj, CharSequence charSequence) {
        switch (this.f12377W) {
        }
        return !TextUtils.equals((CharSequence) obj, charSequence);
    }
}
