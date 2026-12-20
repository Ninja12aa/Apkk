package D;

import W.h;
import W.j;
import W.k;
import W.l;
import W5.C1246k;
import W5.InterfaceC1238c;
import W5.m;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import android.util.Range;
import androidx.camera.core.C1425l;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.y0;
import com.appsflyer.internal.AFa1uSDK;
import com.appsflyer.internal.AFi1gSDK;
import com.appsflyer.internal.AFi1nSDK;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.A;
import com.google.firebase.messaging.AbstractServiceC2467f;
import com.google.firebase.messaging.C2475n;
import com.google.firebase.messaging.C2476o;
import com.google.firebase.messaging.s;
import com.google.gson.InstanceCreator;
import com.google.gson.internal.ObjectConstructor;
import com.medallia.digital.medallia_digital.MedalliaDigitalPlugin;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.MDFailureCallback;
import com.onesignal.common.threading.O;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p055d7.D;
import p055d7.E;
import p069e5.n;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p211n5.C3116d;
import p211n5.t;
import p227o5.C3127d;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements h0.b.c, AFi1gSDK, OnCompleteListener, InterfaceC1238c, ObjectConstructor, MDFailureCallback, f5.b.a, n.b, p214n8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1123c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f1121a = i10;
        this.f1122b = obj;
        this.f1123c = obj2;
    }

    public Object a(com.google.crypto.tink.a.c cVar) {
        return ((D) this.f1122b).a(cVar.a(), ((E) this.f1123c).b());
    }

    @Override // e5.n.b
    public Object apply(Object obj) {
        U4.c cVar = n.f26713f;
        n nVar = (n) this.f1122b;
        nVar.getClass();
        Long lK = n.k((SQLiteDatabase) obj, (X4.n) this.f1123c);
        if (lK == null) {
            return Boolean.FALSE;
        }
        Cursor cursorRawQuery = nVar.j().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lK.toString()});
        try {
            return Boolean.valueOf(cursorRawQuery.moveToNext());
        } finally {
            cursorRawQuery.close();
        }
    }

    public void b(C1425l c1425l) {
        h hVar = (h) this.f1122b;
        hVar.getClass();
        GLUtils.InputFormat inputFormat = GLUtils.InputFormat.DEFAULT;
        if (((y0) this.f1123c).f13980c.a() && c1425l.f13875d) {
            inputFormat = GLUtils.InputFormat.YUV;
        }
        l lVar = hVar.f8639a;
        GLUtils.d(lVar.f8655a, true);
        GLUtils.c(lVar.f8657c);
        if (lVar.f8666l != inputFormat) {
            lVar.f8666l = inputFormat;
            lVar.l(lVar.f8667m);
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        return ((InstanceCreator) this.f1122b).createInstance((Type) this.f1123c);
    }

    @Override // f5.b.a
    public Object execute() {
        switch (this.f1121a) {
            case 12:
                return Boolean.valueOf(((p053d5.d) this.f1122b).f26462c.z0((X4.n) this.f1123c));
            default:
                ((p053d5.d) this.f1122b).f26462c.W0((ArrayList) this.f1123c);
                return null;
        }
    }

    @Override // h0.b.c
    public Object f(h0.b.a aVar) {
        Object obj = this.f1123c;
        Object obj2 = this.f1122b;
        switch (this.f1121a) {
            case 2:
                k kVar = (k) obj2;
                kVar.getClass();
                j jVar = (j) obj;
                kVar.f8652a.execute(new A3.f(kVar, jVar, aVar));
                return "InternalImageProcessor#process " + jVar.hashCode();
            case 3:
                Range<Integer> range = y0.f13977o;
                ((AtomicReference) obj2).set(aVar);
                return p246p8.a.h((String) obj, "-Surface", new StringBuilder());
            default:
                Range<Integer> range2 = y0.f13977o;
                y0 y0Var = (y0) obj2;
                y0Var.getClass();
                ((AtomicReference) obj).set(aVar);
                return "SurfaceRequest-surface-recreation(" + y0Var.hashCode() + ")";
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((AbstractServiceC2467f) this.f1122b).lambda$onStartCommand$1((Intent) this.f1123c, task);
    }

    @Override // com.medallia.digital.mobilesdk.MDFailureCallback
    public void onError(MDExternalError mDExternalError) {
        MedalliaDigitalPlugin.customInterceptTrigger$lambda$0((Function1) this.f1122b, (MedalliaDigitalPlugin) this.f1123c, mDExternalError);
    }

    @Override // com.appsflyer.internal.AFi1gSDK
    public void onRequestFinished() {
        ((AFa1uSDK) this.f1122b).AFAdRevenueData((AFi1nSDK) this.f1123c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p214n8.d
    public void onSuccess(Object obj) {
        Location location = (Location) obj;
        S9.a.i("Huawei LocationServices getLastLocation returned location: " + location, null);
        I i10 = (I) this.f1122b;
        if (location == null) {
            ((O) i10.f31220a).b(Boolean.FALSE);
        } else {
            ((p391ya.f) this.f1123c).f37965f = location;
            ((O) i10.f31220a).b(Boolean.TRUE);
        }
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        switch (this.f1121a) {
            case 7:
                C2476o c2476o = (C2476o) this.f1122b;
                c2476o.getClass();
                if (!task.isSuccessful()) {
                    return m.d(C2476o.a(task));
                }
                String str = (String) ((Pair) task.getResult()).first;
                String str2 = (String) ((Pair) task.getResult()).second;
                p183l7.f fVar = c2476o.f22351b;
                fVar.a();
                p183l7.k kVar = fVar.f33071c;
                String str3 = kVar.f33084a;
                fVar.a();
                final C3116d c3116d = new C3116d(s.b(fVar), kVar.f33085b, str3, str, str2, "fcm-26.0.1");
                final G5.j jVar = (G5.j) c2476o.f22350a;
                jVar.getClass();
                AbstractC3218t.a aVarA = AbstractC3218t.a();
                aVarA.f35177c = new C3127d[]{t.f33656a};
                aVarA.f35175a = new InterfaceC3213q() { // from class: G5.i
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p259q5.InterfaceC3213q
                    public final void b(p5.a.b bVar, C1246k c1246k) {
                        int i10;
                        d dVar = (d) bVar;
                        j jVar2 = jVar;
                        h hVar = new h(jVar2, c1246k);
                        try {
                            i10 = p402z5.d.a(jVar2.f34421a).b(0, jVar2.f34421a.getPackageName()).versionCode;
                        } catch (PackageManager.NameNotFoundException unused) {
                            i10 = 0;
                        }
                        C3116d c3116d2 = c3116d;
                        c3116d2.f33624f = i10;
                        e eVar = (e) dVar.y();
                        int i11 = k.f2418a;
                        Parcelable.Creator<p243p5.f> creator = p243p5.f.CREATOR;
                        new p5.f.a();
                        p243p5.f fVar2 = new p243p5.f(-1, -1, 0, true);
                        Parcelable.Creator<p243p5.c> creator2 = p243p5.c.CREATOR;
                        p5.c.a aVar = new p5.c.a();
                        aVar.f34413a = fVar2;
                        p243p5.c cVarA = aVar.a();
                        p5.c.a aVar2 = new p5.c.a();
                        aVar2.f34413a = cVarA.f34410a;
                        aVar2.f34415c = cVarA.f34412c;
                        aVar2.f34414b = true;
                        p243p5.c cVarA2 = aVar2.a();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                        int i12 = c.f2413a;
                        parcelObtain.writeStrongBinder(hVar);
                        parcelObtain.writeInt(1);
                        c3116d2.writeToParcel(parcelObtain, 0);
                        parcelObtain.writeInt(1);
                        cVarA2.writeToParcel(parcelObtain, 0);
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            eVar.f2412e.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain.recycle();
                            parcelObtain2.recycle();
                        }
                    }
                };
                aVarA.f35178d = 39001;
                return jVar.h(0, aVarA.a()).g((ExecutorService) this.f1123c, new C2475n(str, 0));
            case 8:
                ((C2476o) this.f1122b).getClass();
                return !task.isSuccessful() ? m.d(C2476o.a(task)) : m.e(new Pair((String) task.getResult(), (String) this.f1123c));
            default:
                A a10 = (A) this.f1122b;
                String str4 = (String) this.f1123c;
                synchronized (a10) {
                    a10.f22209b.remove(str4);
                    break;
                }
                return task;
        }
    }
}
