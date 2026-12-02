package io.flutter.plugin.platform;

import V4.C0638l;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugin.platform.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1058d extends C0638l {

    /* renamed from: d0, reason: collision with root package name */
    public C1055a f7910d0;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean f2;
        C1055a c1055a = this.f7910d0;
        if (c1055a != null) {
            io.flutter.view.k kVar = c1055a.f7902a;
            if (kVar == null) {
                f2 = false;
            } else {
                f2 = kVar.f(motionEvent, true);
            }
            if (f2) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
