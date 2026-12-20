package k8;

import aa.k;
import android.content.Context;
import android.view.OrientationEventListener;
import z9.l;

/* loaded from: classes3.dex */
public class g extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public l f30189a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context);
        k.g(context, "context");
    }

    public final void a(l lVar) {
        k.g(lVar, "<set-?>");
        this.f30189a = lVar;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i10) {
        if (canDetectOrientation()) {
            l lVar = this.f30189a;
            if (lVar == null) {
                k.s("orientationChanged");
            }
            lVar.j(Integer.valueOf(i10));
        }
    }
}
