package s4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
import java.util.Iterator;
import p4.o;
import t4.h;

/* renamed from: s4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1240d extends t4.e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16028b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16029c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16030d;

    public C1240d(o oVar, IBinder iBinder) {
        this.f16029c = iBinder;
        this.f16030d = oVar;
    }

    @Override // t4.e
    public final void a() {
        HashMap hashMap;
        t4.d dVar = null;
        switch (this.f16028b) {
            case 0:
                try {
                    f fVar = (f) this.f16030d;
                    t4.d dVar2 = fVar.f16035a.m;
                    String str = fVar.f16036b;
                    Bundle bundle = new Bundle();
                    HashMap hashMap2 = g.f16037a;
                    synchronized (g.class) {
                        hashMap = g.f16037a;
                        hashMap.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) hashMap.get("java")).intValue());
                    if (hashMap.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) hashMap.get("native")).intValue());
                    }
                    if (hashMap.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) hashMap.get("unity")).intValue());
                    }
                    f fVar2 = (f) this.f16030d;
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16029c;
                    String str2 = fVar2.f16036b;
                    e eVar = new e(fVar2, taskCompletionSource);
                    t4.b bVar = (t4.b) dVar2;
                    bVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    obtain.writeString(str);
                    int i9 = t4.a.f16302a;
                    obtain.writeInt(1);
                    bundle.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(eVar);
                    try {
                        bVar.f16303a.transact(2, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e9) {
                    f fVar3 = (f) this.f16030d;
                    p5.e eVar2 = f.f16034c;
                    Object[] objArr = {fVar3.f16036b};
                    eVar2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", p5.e.f(eVar2.f14960a, "error requesting in-app review for %s", objArr), e9);
                    }
                    ((TaskCompletionSource) this.f16029c).trySetException(new RuntimeException(e9));
                    return;
                }
            default:
                int i10 = t4.c.f16304b;
                IBinder iBinder = (IBinder) this.f16029c;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    dVar = queryLocalInterface instanceof t4.d ? (t4.d) queryLocalInterface : new t4.b(iBinder);
                }
                h hVar = (h) ((o) this.f16030d).f14932b;
                hVar.m = dVar;
                p5.e eVar3 = hVar.f16313b;
                eVar3.d("linkToDeath", new Object[0]);
                try {
                    hVar.m.asBinder().linkToDeath(hVar.f16321j, 0);
                } catch (RemoteException e10) {
                    Object[] objArr2 = new Object[0];
                    eVar3.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", p5.e.f(eVar3.f14960a, "linkToDeath failed", objArr2), e10);
                    }
                }
                hVar.f16318g = false;
                Iterator it = hVar.f16315d.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                hVar.f16315d.clear();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1240d(f fVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f16029c = taskCompletionSource2;
        this.f16030d = fVar;
    }
}
