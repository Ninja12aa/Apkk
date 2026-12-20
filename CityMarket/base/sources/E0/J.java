package E0;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class J extends L.b<CharSequence> {
    public J(int i10, Class cls, int i11, int i12) {
        super(i10, cls, i11, i12);
    }

    @Override // E0.L.b
    public final CharSequence a(View view) {
        return L.i.b(view);
    }

    @Override // E0.L.b
    public final void b(View view, CharSequence charSequence) {
        L.i.f(view, charSequence);
    }

    @Override // E0.L.b
    public final boolean e(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
