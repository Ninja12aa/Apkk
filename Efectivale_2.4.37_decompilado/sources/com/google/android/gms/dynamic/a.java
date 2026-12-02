package com.google.android.gms.dynamic;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.LinkedList;
import t1.n;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private LifecycleDelegate f7599a;

    /* renamed from: b, reason: collision with root package name */
    private Bundle f7600b;

    /* renamed from: c, reason: collision with root package name */
    private LinkedList f7601c;

    /* renamed from: d, reason: collision with root package name */
    private final OnDelegateCreatedListener f7602d = new c(this);

    public static void g(FrameLayout frameLayout) {
        com.google.android.gms.common.a p6 = com.google.android.gms.common.a.p();
        Context context = frameLayout.getContext();
        int i6 = p6.i(context);
        String d6 = n.d(context, i6);
        String c7 = n.c(context, i6);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(d6);
        linearLayout.addView(textView);
        Intent d7 = p6.d(context, i6, null);
        if (d7 != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c7);
            linearLayout.addView(button);
            button.setOnClickListener(new e(context, d7));
        }
    }

    private final void l(int i6) {
        while (!this.f7601c.isEmpty() && ((zah) this.f7601c.getLast()).b() >= i6) {
            this.f7601c.removeLast();
        }
    }

    private final void m(Bundle bundle, zah zahVar) {
        LifecycleDelegate lifecycleDelegate = this.f7599a;
        if (lifecycleDelegate != null) {
            zahVar.c(lifecycleDelegate);
            return;
        }
        if (this.f7601c == null) {
            this.f7601c = new LinkedList();
        }
        this.f7601c.add(zahVar);
        if (bundle != null) {
            Bundle bundle2 = this.f7600b;
            if (bundle2 == null) {
                this.f7600b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f7602d);
    }

    protected abstract void a(OnDelegateCreatedListener onDelegateCreatedListener);

    public LifecycleDelegate b() {
        return this.f7599a;
    }

    public void c(Bundle bundle) {
        m(bundle, new d(this, bundle));
    }

    public void d() {
        LifecycleDelegate lifecycleDelegate = this.f7599a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onDestroy();
        } else {
            l(1);
        }
    }

    public void e() {
        LifecycleDelegate lifecycleDelegate = this.f7599a;
        if (lifecycleDelegate != null) {
            lifecycleDelegate.onLowMemory();
        }
    }

    public void f() {
        m(null, new f(this));
    }
}
