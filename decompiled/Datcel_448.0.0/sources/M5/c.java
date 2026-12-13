package M5;

import android.app.Activity;
import com.google.android.gms.common.api.internal.AbstractC0552k;
import com.google.android.gms.common.api.internal.C0551j;
import com.google.android.gms.common.api.internal.InterfaceC0553l;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final c f4385c = new c();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f4386a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Object f4387b = new Object();

    public final void a(Object obj) {
        synchronized (this.f4387b) {
            a aVar = (a) this.f4386a.get(obj);
            if (aVar != null) {
                InterfaceC0553l fragment = AbstractC0552k.getFragment(new C0551j(aVar.f4381a));
                b bVar = (b) fragment.d(b.class, "StorageOnStopCallback");
                if (bVar == null) {
                    bVar = new b(fragment);
                }
                synchronized (bVar.f4384a) {
                    bVar.f4384a.remove(aVar);
                }
            }
        }
    }

    public final void b(Z4.d dVar, Activity activity, Object obj) {
        synchronized (this.f4387b) {
            a aVar = new a(dVar, activity, obj);
            InterfaceC0553l fragment = AbstractC0552k.getFragment(new C0551j(activity));
            b bVar = (b) fragment.d(b.class, "StorageOnStopCallback");
            if (bVar == null) {
                bVar = new b(fragment);
            }
            synchronized (bVar.f4384a) {
                bVar.f4384a.add(aVar);
            }
            this.f4386a.put(obj, aVar);
        }
    }
}
