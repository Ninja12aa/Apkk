package x0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: x0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1846a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f12384a;

    /* renamed from: b, reason: collision with root package name */
    public final C1850e f12385b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12386c;

    public C1846a(int i5, C1850e c1850e, int i6) {
        this.f12384a = i5;
        this.f12385b = c1850e;
        this.f12386c = i6;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f12384a);
        this.f12385b.f12394a.performAction(this.f12386c, bundle);
    }
}
