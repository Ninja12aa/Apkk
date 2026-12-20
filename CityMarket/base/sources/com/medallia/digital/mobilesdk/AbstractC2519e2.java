package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.view.View;
import android.view.WindowInsets;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2519e2 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C2513d2 f24681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f24682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RelativeLayout f24683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    RelativeLayout f24684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f24686f;

    public AbstractC2519e2(C2513d2 c2513d2, Context context, String str) {
        super(context);
        this.f24681a = c2513d2;
        this.f24686f = str;
        a(context);
    }

    private void a(Context context) {
        View viewInflate = View.inflate(context, R.layout.medallia_view_base_banner, this);
        this.f24682b = viewInflate;
        this.f24684d = (RelativeLayout) viewInflate.findViewById(R.id.medallia_banner_base_view);
        RelativeLayout relativeLayout = (RelativeLayout) this.f24682b.findViewById(R.id.medallia_shadow_view);
        this.f24683c = relativeLayout;
        relativeLayout.addView(b(context));
    }

    public abstract void a();

    public abstract RelativeLayout b(Context context);

    public abstract boolean b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract View e();

    public abstract View f();

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return super.onApplyWindowInsets(windowInsets);
    }
}
