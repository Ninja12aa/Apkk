package U;

import android.text.TextUtils;
import android.view.View;

/* renamed from: U.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0299y extends A {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6723e;

    public C0299y(int i9, Class cls, int i10, int i11, int i12) {
        this.f6723e = i12;
        this.f6613a = i9;
        this.f6616d = cls;
        this.f6615c = i10;
        this.f6614b = i11;
    }

    @Override // U.A
    public final Object b(View view) {
        switch (this.f6723e) {
            case 0:
                return Boolean.valueOf(G.c(view));
            case 1:
                return G.a(view);
            case 2:
                return I.b(view);
            default:
                return Boolean.valueOf(G.b(view));
        }
    }

    @Override // U.A
    public final void c(View view, Object obj) {
        switch (this.f6723e) {
            case 0:
                G.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                G.e(view, (CharSequence) obj);
                break;
            case 2:
                I.c(view, (CharSequence) obj);
                break;
            default:
                G.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // U.A
    public final boolean e(Object obj, Object obj2) {
        switch (this.f6723e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 2:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
    }
}
