package de.mintware.barcode_scan;

import G6.a;
import G6.c;
import G6.f;
import G6.l;
import G6.m;
import I.AbstractC0053b;
import J.d;
import Z6.h;
import Z6.i;
import Z6.j;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.content.Intent;
import android.hardware.Camera;
import android.util.Log;
import androidx.annotation.Keep;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class ChannelHandler implements p, i {

    /* renamed from: a, reason: collision with root package name */
    public final a f11492a;

    /* renamed from: b, reason: collision with root package name */
    public r f11493b;

    /* renamed from: c, reason: collision with root package name */
    public j f11494c;

    /* renamed from: d, reason: collision with root package name */
    public h f11495d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f11496e = new HashMap();

    public ChannelHandler(a aVar) {
        this.f11492a = aVar;
    }

    @Override // Z6.i
    public final void a() {
        this.f11495d = null;
    }

    @Override // Z6.i
    public final void b(Object obj, h hVar) {
        this.f11495d = hVar;
    }

    public final void c() {
        r rVar = this.f11493b;
        if (rVar != null) {
            k.c(rVar);
            rVar.b(null);
            this.f11493b = null;
        }
        j jVar = this.f11494c;
        if (jVar != null) {
            k.c(jVar);
            jVar.a(null);
            this.f11494c = null;
        }
    }

    @Keep
    public final void numberOfCameras(o call, q result) {
        k.f(call, "call");
        k.f(result, "result");
        result.c(Integer.valueOf(Camera.getNumberOfCameras()));
    }

    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        k.f(call, "call");
        HashMap hashMap = this.f11496e;
        if (hashMap.isEmpty()) {
            Method[] array = ChannelHandler.class.getDeclaredMethods();
            k.f(array, "array");
            int i9 = 0;
            while (true) {
                if (!(i9 < array.length)) {
                    break;
                }
                int i10 = i9 + 1;
                try {
                    Method method = array[i9];
                    hashMap.put(method.getName(), method);
                    i9 = i10;
                } catch (ArrayIndexOutOfBoundsException e9) {
                    throw new NoSuchElementException(e9.getMessage());
                }
            }
        }
        String str = call.f8214a;
        Method method2 = (Method) hashMap.get(str);
        if (method2 == null) {
            ((Y6.i) qVar).b();
            return;
        }
        try {
            method2.invoke(this, Arrays.copyOf(new Object[]{call, qVar}, 2));
        } catch (Exception e10) {
            ((Y6.i) qVar).a(e10, str, e10.getMessage());
        }
    }

    @Keep
    public final void requestCameraPermission(o call, q result) {
        k.f(call, "call");
        k.f(result, "result");
        h hVar = this.f11495d;
        a aVar = this.f11492a;
        boolean z8 = false;
        if (aVar.f2446b == null) {
            Log.d("BarcodeScanPlugin", "Could not launch BarcodeScannerActivity because the plugin is not attached to any activity");
        } else {
            aVar.f2448d.put(200, new l(hVar));
            String[] strArr = {"android.permission.CAMERA"};
            AbstractActivityC0918A abstractActivityC0918A = aVar.f2446b;
            k.c(abstractActivityC0918A);
            if (d.a(abstractActivityC0918A, "android.permission.CAMERA") != 0) {
                AbstractActivityC0918A abstractActivityC0918A2 = aVar.f2446b;
                k.c(abstractActivityC0918A2);
                AbstractC0053b.e(abstractActivityC0918A2, strArr, 200);
                z8 = true;
            }
        }
        result.c(Boolean.valueOf(z8));
    }

    @Keep
    public final void scan(o call, q result) {
        k.f(call, "call");
        k.f(result, "result");
        f v9 = G6.h.v();
        Map F5 = s.F(new C1496e("cancel", "Cancel"), new C1496e("flash_on", "Flash on"), new C1496e("flash_off", "Flash off"));
        v9.c();
        G6.h.m((G6.h) v9.f11399b).putAll(F5);
        c s5 = G6.d.s();
        s5.c();
        G6.d.m((G6.d) s5.f11399b);
        s5.c();
        G6.d.n((G6.d) s5.f11399b);
        v9.c();
        G6.h.p((G6.h) v9.f11399b, (G6.d) s5.a());
        ArrayList arrayList = new ArrayList();
        v9.c();
        G6.h.n((G6.h) v9.f11399b, arrayList);
        v9.c();
        G6.h.o((G6.h) v9.f11399b);
        G6.h hVar = (G6.h) v9.a();
        Object obj = call.f8215b;
        if (obj instanceof byte[]) {
            k.d(obj, "null cannot be cast to non-null type kotlin.ByteArray");
            hVar = G6.h.w((byte[]) obj);
        }
        a aVar = this.f11492a;
        if (aVar.f2446b == null) {
            Log.d("BarcodeScanPlugin", "Could not launch BarcodeScannerActivity because the plugin is not attached to any activity");
            return;
        }
        aVar.f2447c.put(100, new m(result, 0));
        Intent intent = new Intent(aVar.f2445a, (Class<?>) BarcodeScannerActivity.class);
        intent.putExtra("config", hVar.b());
        AbstractActivityC0918A abstractActivityC0918A = aVar.f2446b;
        k.c(abstractActivityC0918A);
        abstractActivityC0918A.startActivityForResult(intent, 100);
    }
}
