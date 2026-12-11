package x1;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class P extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B4.a f12465a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(B4.a aVar, Context context) {
        super(context);
        this.f12465a = aVar;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i5) {
        if (i5 == -1) {
            return;
        }
        int i6 = ((i5 + 45) / 90) * 90;
        B4.a aVar = this.f12465a;
        aVar.f388b = i6;
        if (i6 == 360) {
            aVar.f388b = 0;
        }
        Iterator it = ((List) aVar.f389c).iterator();
        while (it.hasNext()) {
            ((A1.a) it.next()).a(aVar.f388b);
        }
    }
}
