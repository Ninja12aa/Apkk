package z3;

import aa.k;
import android.graphics.Paint;
import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: a, reason: collision with root package name */
    private final Paint f36711a;

    public b(Paint paint) {
        k.f(paint, "view");
        this.f36711a = paint;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(Typeface typeface) {
        this.f36711a.setTypeface(typeface);
    }
}
