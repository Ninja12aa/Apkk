package M5;

import android.util.Log;
import com.google.android.gms.common.api.internal.AbstractC0552k;
import com.google.android.gms.common.api.internal.InterfaceC0553l;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b extends AbstractC0552k {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4384a;

    public b(InterfaceC0553l interfaceC0553l) {
        super(interfaceC0553l);
        this.f4384a = new ArrayList();
        this.mLifecycleFragment.c("StorageOnStopCallback", this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onStop() {
        ArrayList arrayList;
        synchronized (this.f4384a) {
            arrayList = new ArrayList(this.f4384a);
            this.f4384a.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                Log.d("StorageOnStopCallback", "removing subscription from activity.");
                aVar.f4382b.run();
                c.f4385c.a(aVar.f4383c);
            }
        }
    }
}
