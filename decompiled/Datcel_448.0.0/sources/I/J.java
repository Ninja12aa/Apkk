package I;

import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public C0068q f2891a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f2892b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f2893c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2894d = false;

    public void a(Bundle bundle) {
        if (this.f2894d) {
            bundle.putCharSequence("android.summaryText", this.f2893c);
        }
        CharSequence charSequence = this.f2892b;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String c3 = c();
        if (c3 != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c3);
        }
    }

    public abstract void b(H1.E e9);

    public String c() {
        return null;
    }

    public void d(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.f2893c = bundle.getCharSequence("android.summaryText");
            this.f2894d = true;
        }
        this.f2892b = bundle.getCharSequence("android.title.big");
    }
}
