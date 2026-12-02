package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: b, reason: collision with root package name */
    private final int f2983b;

    /* renamed from: e, reason: collision with root package name */
    private final p f2984e;

    /* renamed from: f, reason: collision with root package name */
    private final int f2985f;

    public a(int i6, p pVar, int i7) {
        this.f2983b = i6;
        this.f2984e = pVar;
        this.f2985f = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f2983b);
        this.f2984e.R(this.f2985f, bundle);
    }
}
