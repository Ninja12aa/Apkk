package l4;

import android.text.Editable;
import c4.AbstractC0529j;

/* loaded from: classes.dex */
public final class k extends AbstractC0529j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f14069a;

    public k(n nVar) {
        this.f14069a = nVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f14069a.b().a();
    }

    @Override // c4.AbstractC0529j, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        this.f14069a.b().b();
    }
}
