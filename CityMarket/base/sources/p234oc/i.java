package p234oc;

import C6.h;
import android.app.Activity;
import android.os.Handler;
import android.view.OrientationEventListener;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: DeviceOrientationListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"dev/steenbakker/mobile_scanner/DeviceOrientationListener$createOrientationEventListener$1", "Landroid/view/OrientationEventListener;", "onOrientationChanged", "", "orientation", "", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class i extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f34020a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h hVar, Activity activity) {
        super(activity);
        this.f34020a = hVar;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int orientation) {
        if (orientation == -1) {
            return;
        }
        int i10 = ((orientation + 45) / 90) % 4;
        h hVar = this.f34020a;
        if (i10 != hVar.f34016g) {
            hVar.f34016g = i10;
            hVar.a();
            Handler handler = hVar.f34014e;
            h hVar2 = hVar.f34015f;
            handler.postDelayed(hVar2, 150L);
            handler.postDelayed(hVar2, 500L);
        }
    }
}
