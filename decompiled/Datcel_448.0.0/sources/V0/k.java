package V0;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import x4.h0;

/* loaded from: classes.dex */
public final class k implements Spatializer$OnSpatializerStateChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f6974a;

    public k(p pVar) {
        this.f6974a = pVar;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z8) {
        p pVar = this.f6974a;
        h0 h0Var = p.f7006k;
        pVar.f();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z8) {
        p pVar = this.f6974a;
        h0 h0Var = p.f7006k;
        pVar.f();
    }
}
