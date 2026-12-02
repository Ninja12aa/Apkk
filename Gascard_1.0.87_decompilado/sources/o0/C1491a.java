package o0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1491a extends ClickableSpan {

    /* renamed from: H, reason: collision with root package name */
    public final int f12168H;

    /* renamed from: L, reason: collision with root package name */
    public final d f12169L;

    /* renamed from: M, reason: collision with root package name */
    public final int f12170M;

    public C1491a(int i6, d dVar, int i7) {
        this.f12168H = i6;
        this.f12169L = dVar;
        this.f12170M = i7;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f12168H);
        this.f12169L.f12179a.performAction(this.f12170M, bundle);
    }
}
