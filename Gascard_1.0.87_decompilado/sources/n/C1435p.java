package n;

import P2.AbstractC0510o;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import i.AbstractC1040a;
import io.sentry.C1174q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435p {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f11992a;

    /* renamed from: b, reason: collision with root package name */
    public final C1174q f11993b;

    public C1435p(TextView textView) {
        this.f11992a = textView;
        this.f11993b = new C1174q(textView);
    }

    public final void a(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f11992a.getContext().obtainStyledAttributes(attributeSet, AbstractC1040a.f7688g, i6, 0);
        try {
            boolean z3 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z3 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            ((AbstractC0510o) this.f11993b.f10241H).d(z3);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
