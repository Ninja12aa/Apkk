package q;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p.C1049a;

/* loaded from: classes.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final C1049a f15242a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f15243b;

    public a1(b1 b1Var) {
        this.f15243b = b1Var;
        Context context = b1Var.f15245a.getContext();
        CharSequence charSequence = b1Var.f15252h;
        C1049a c1049a = new C1049a();
        c1049a.f14758e = 4096;
        c1049a.f14760t = 4096;
        c1049a.f14765y = null;
        c1049a.f14766z = null;
        c1049a.f14751A = false;
        c1049a.f14752B = false;
        c1049a.f14753C = 16;
        c1049a.f14762v = context;
        c1049a.f14754a = charSequence;
        this.f15242a = c1049a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b1 b1Var = this.f15243b;
        Window.Callback callback = b1Var.f15255k;
        if (callback == null || !b1Var.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f15242a);
    }
}
