package n0;

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1468o extends AbstractC1470q {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12095X;

    public C1468o(int i6, Class cls, int i7, int i8, int i9) {
        this.f12095X = i9;
        this.f12097H = i6;
        this.f12100Q = cls;
        this.f12099M = i7;
        this.f12098L = i8;
    }

    @Override // n0.AbstractC1470q
    public final Object c(View view) {
        switch (this.f12095X) {
            case 0:
                return AbstractC1474v.a(view);
            default:
                return AbstractC1476x.b(view);
        }
    }

    @Override // n0.AbstractC1470q
    public final void d(View view, Object obj) {
        switch (this.f12095X) {
            case 0:
                AbstractC1474v.d(view, (CharSequence) obj);
                return;
            default:
                AbstractC1476x.c(view, (CharSequence) obj);
                return;
        }
    }

    @Override // n0.AbstractC1470q
    public final boolean g(Object obj, Object obj2) {
        boolean equals;
        switch (this.f12095X) {
            case 0:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
        }
        return !equals;
    }
}
