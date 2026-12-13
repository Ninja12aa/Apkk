package o4;

import V7.v;
import Y4.C0343v;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p4.p;

/* renamed from: o4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1037g extends p4.k {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14641b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f14642c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14644e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1037g(Object obj, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, Object obj2, int i9) {
        super(taskCompletionSource);
        this.f14641b = i9;
        this.f14644e = obj;
        this.f14642c = taskCompletionSource2;
        this.f14643d = obj2;
    }

    @Override // p4.k
    public final void a() {
        switch (this.f14641b) {
            case 0:
                TaskCompletionSource taskCompletionSource = this.f14642c;
                C1041k c1041k = (C1041k) this.f14644e;
                String str = (String) this.f14643d;
                try {
                    c1041k.f14652a.m.h(c1041k.f14653b, C1041k.a(c1041k, str), new BinderC1040j(c1041k, taskCompletionSource, str));
                    return;
                } catch (RemoteException e9) {
                    C1041k.f14650e.c(e9, "requestUpdateInfo(%s)", str);
                    taskCompletionSource.trySetException(new RuntimeException(e9));
                    return;
                }
            case 1:
                TaskCompletionSource taskCompletionSource2 = this.f14642c;
                C1041k c1041k2 = (C1041k) this.f14644e;
                try {
                    c1041k2.f14652a.m.c(c1041k2.f14653b, C1041k.b(), new BinderC1039i(c1041k2, new v("OnCompleteUpdateCallback"), taskCompletionSource2));
                    return;
                } catch (RemoteException e10) {
                    C1041k.f14650e.c(e10, "completeUpdate(%s)", (String) this.f14643d);
                    taskCompletionSource2.trySetException(new RuntimeException(e10));
                    return;
                }
            default:
                synchronized (((p) this.f14644e).f14939f) {
                    try {
                        p pVar = (p) this.f14644e;
                        TaskCompletionSource taskCompletionSource3 = this.f14642c;
                        pVar.f14938e.add(taskCompletionSource3);
                        taskCompletionSource3.getTask().addOnCompleteListener(new C0343v(pVar, taskCompletionSource3, 2));
                        if (((p) this.f14644e).f14944k.getAndIncrement() > 0) {
                            ((p) this.f14644e).f14935b.d("Already connected to the service.", new Object[0]);
                        }
                        p.b((p) this.f14644e, (p4.k) this.f14643d);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037g(C1041k c1041k, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f14641b = 0;
        this.f14644e = c1041k;
        this.f14643d = str;
        this.f14642c = taskCompletionSource2;
    }
}
