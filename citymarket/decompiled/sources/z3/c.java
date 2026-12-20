package z3;

import aa.k;
import android.graphics.Typeface;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f36712a;

    public c(TextView textView) {
        k.f(textView, "view");
        this.f36712a = textView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y3.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(Typeface typeface) {
        this.f36712a.setTypeface(typeface);
    }
}
