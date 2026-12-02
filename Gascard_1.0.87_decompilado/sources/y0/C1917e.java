package y0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import v.u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1917e implements KeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final KeyListener f14105a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.util.g f14106b;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.g, java.lang.Object] */
    public C1917e(KeyListener keyListener) {
        ?? obj = new Object();
        this.f14105a = keyListener;
        this.f14106b = obj;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i6) {
        this.f14105a.clearMetaKeyState(view, editable, i6);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f14105a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i6, KeyEvent keyEvent) {
        boolean a6;
        boolean z3;
        this.f14106b.getClass();
        if (i6 != 67) {
            if (i6 != 112) {
                a6 = false;
            } else {
                a6 = u.a(editable, keyEvent, true);
            }
        } else {
            a6 = u.a(editable, keyEvent, false);
        }
        if (a6) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 || this.f14105a.onKeyDown(view, editable, i6, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f14105a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f14105a.onKeyUp(view, editable, i6, keyEvent);
    }
}
