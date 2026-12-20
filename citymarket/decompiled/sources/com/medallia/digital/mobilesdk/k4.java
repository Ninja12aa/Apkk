package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.view.View;
import android.view.WindowInsets;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
abstract class k4 extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    final j4 f23761a;

    /* renamed from: b, reason: collision with root package name */
    View f23762b;

    /* renamed from: c, reason: collision with root package name */
    RelativeLayout f23763c;

    /* renamed from: d, reason: collision with root package name */
    RelativeLayout f23764d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f23765e;

    /* renamed from: f, reason: collision with root package name */
    String f23766f;

    k4(j4 j4Var, Context context, String str) {
        super(context);
        this.f23761a = j4Var;
        this.f23766f = str;
        a(context);
    }

    private void a(Context context) {
        View inflate = View.inflate(context, R.layout.medallia_view_base_banner, this);
        this.f23762b = inflate;
        this.f23764d = (RelativeLayout) inflate.findViewById(R.id.medallia_banner_base_view);
        RelativeLayout relativeLayout = (RelativeLayout) this.f23762b.findViewById(R.id.medallia_shadow_view);
        this.f23763c = relativeLayout;
        relativeLayout.addView(b(context));
    }

    abstract void a();

    abstract RelativeLayout b(Context context);

    abstract boolean b();

    abstract boolean c();

    abstract boolean d();

    abstract View e();

    abstract View f();

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return super.onApplyWindowInsets(windowInsets);
    }
}
