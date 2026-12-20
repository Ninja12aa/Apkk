package F0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f1940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1941c;

    public a(int i10, @NonNull h hVar, int i11) {
        this.f1939a = i10;
        this.f1940b = hVar;
        this.f1941c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(@NonNull View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f1939a);
        this.f1940b.f1943a.performAction(this.f1941c, bundle);
    }
}
