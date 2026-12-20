package W7;

import B.q;
import B.r;
import O7.h;
import W.v;
import W5.InterfaceC1238c;
import W5.K;
import W5.m;
import X4.n;
import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import android.util.Log;
import android.util.Range;
import androidx.camera.core.CameraX;
import androidx.camera.core.RunnableC1438z;
import androidx.camera.core.impl.i;
import androidx.camera.core.y0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.messaging.C2476o;
import com.google.gson.InstanceCreator;
import com.google.gson.internal.ObjectConstructor;
import com.onesignal.common.threading.N;
import com.vinneren.lacomer.MainActivity;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p000a0.j;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p261q7.t;
import p316te.C3311w0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p261q7.d, OnCompleteListener, R.a, h0.b.c, InterfaceC1238c, ObjectConstructor, f5.b.a, p214n8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9163c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f9161a = i10;
        this.f9162b = obj;
        this.f9163c = obj2;
    }

    public /* synthetic */ e(AtomicReference atomicReference, String str) {
        this.f9161a = 4;
        this.f9163c = atomicReference;
        this.f9162b = str;
    }

    @Override // R.a, p301t.a
    public ListenableFuture apply(Object obj) {
        int i10 = j.f10493d;
        j jVar = (j) this.f9162b;
        jVar.getClass();
        List list = (List) this.f9163c;
        Integer num = (Integer) ((i) list.get(0)).f13736b.e(i.f13733i, 100);
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ((i) list.get(0)).f13736b.e(i.f13732h, 0);
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        v vVar = ((p000a0.d) ((r) jVar.f10494c).f286b).f10466w;
        if (vVar != null) {
            return vVar.f8711a.c(iIntValue, iIntValue2);
        }
        Exception exc = new Exception("Failed to take picture: pipeline is not ready.");
        R.g.a aVar = R.g.f6424a;
        return new R.j.a(exc);
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        return ((InstanceCreator) this.f9162b).createInstance((Type) this.f9163c);
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return new a((String) this.f9162b, ((f.a) this.f9163c).c((Context) ((t) bVar).get(Context.class)));
    }

    @Override // f5.b.a
    public Object execute() {
        return ((p053d5.d) this.f9162b).f26462c.z((n) this.f9163c);
    }

    @Override // h0.b.c
    public Object f(h0.b.a completer) {
        Object obj = this.f9163c;
        Object obj2 = this.f9162b;
        switch (this.f9161a) {
            case 3:
                Object obj3 = CameraX.f13435s;
                CameraX cameraX = (CameraX) obj2;
                cameraX.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Context context = (Context) obj;
                Executor executor = cameraX.f13440d;
                executor.execute(new RunnableC1438z(1, jElapsedRealtime, context, cameraX, completer, executor));
                return "CameraX initInternal";
            case 4:
                Range<Integer> range = y0.f13977o;
                ((AtomicReference) obj).set(completer);
                return p246p8.a.h((String) obj2, "-cancellation", new StringBuilder());
            default:
                Intrinsics.checkNotNullParameter(completer, "completer");
                ((C3311w0) obj2).L(new A3.g(completer, 13));
                return obj;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task it) {
        Object obj = this.f9162b;
        Object obj2 = this.f9163c;
        switch (this.f9161a) {
            case 1:
                int i10 = Z3.a.f10177s;
                Intrinsics.checkNotNullParameter(it, "it");
                Z3.a aVar = (Z3.a) obj;
                K kB = aVar.f10182e.b();
                p304t2.a aVar2 = (p304t2.a) obj2;
                if (kB != null) {
                    kB.e(new I9.a(new Ce.c(1, aVar, aVar2), 4));
                }
                if (kB != null) {
                    kB.c(new q(aVar2, 14));
                }
                break;
            default:
                int i11 = MainActivity.f26368x;
                Intrinsics.checkNotNullParameter(it, "task");
                MethodChannel.Result result = (MethodChannel.Result) obj2;
                if (!it.isSuccessful()) {
                    Log.e("EmarsysPush", "Fetching FCM registration token failed");
                    Exception exception = it.getException();
                    result.error("FCM_ERROR", exception != null ? exception.getMessage() : null, null);
                } else {
                    String str = (String) it.getResult();
                    ((MainActivity) obj).f26371w = str;
                    result.success(str);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, android.location.Location, java.lang.Object] */
    @Override // p214n8.d
    public void onSuccess(Object obj) {
        ?? r10 = (Location) obj;
        S9.a.i("Huawei LocationServices getLastLocation returned location: " + ((Object) r10), null);
        I i10 = (I) this.f9162b;
        if (r10 == 0) {
            ((N) i10.f31220a).b();
        } else {
            ((I) this.f9163c).f31220a = r10;
            ((N) i10.f31220a).b();
        }
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        C2476o c2476o = (C2476o) this.f9162b;
        c2476o.getClass();
        if (!task.isSuccessful()) {
            return m.d(C2476o.a(task));
        }
        String strA = ((h) task.getResult()).a();
        return c2476o.f22352c.getId().h((ExecutorService) this.f9163c, new D.e(8, c2476o, strA));
    }
}
