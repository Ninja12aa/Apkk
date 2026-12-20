package com.medallia.digital.mobilesdk;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G4 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f23789b;

    public /* synthetic */ G4(KeyEvent.Callback callback, int i10) {
        this.f23788a = i10;
        this.f23789b = callback;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        switch (this.f23788a) {
            case 0:
                C2507c2.a((TextView) this.f23789b, view, i10, i11, i12, i13, i14, i15, i16, i17);
                break;
            default:
                ((AbstractActivityC2525f2) this.f23789b).a(view, i10, i11, i12, i13, i14, i15, i16, i17);
                break;
        }
    }
}
