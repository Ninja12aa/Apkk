package io.flutter.plugin.platform;

import android.view.View;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f7934c;

    public /* synthetic */ n(m mVar, int i6, int i7) {
        this.f7932a = i7;
        this.f7934c = mVar;
        this.f7933b = i6;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z3) {
        switch (this.f7932a) {
            case 0:
                u uVar = (u) this.f7934c;
                int i6 = this.f7933b;
                if (z3) {
                    MethodChannel methodChannel = (MethodChannel) uVar.f7970a0.f4558L;
                    if (methodChannel != null) {
                        methodChannel.a("viewFocused", Integer.valueOf(i6), null);
                        return;
                    }
                    return;
                }
                io.flutter.plugin.editing.l lVar = uVar.f7969Z;
                if (lVar != null) {
                    lVar.d(i6);
                    return;
                }
                return;
            default:
                t tVar = (t) this.f7934c;
                int i7 = this.f7933b;
                if (z3) {
                    MethodChannel methodChannel2 = (MethodChannel) tVar.f7952Z.f4558L;
                    if (methodChannel2 != null) {
                        methodChannel2.a("viewFocused", Integer.valueOf(i7), null);
                        return;
                    }
                    return;
                }
                io.flutter.plugin.editing.l lVar2 = tVar.f7951Y;
                if (lVar2 != null) {
                    lVar2.d(i7);
                    return;
                }
                return;
        }
    }
}
