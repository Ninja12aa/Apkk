package B;

import U2.C0184d;
import X2.AbstractC0329u;
import Y2.A5;
import Y2.C0373a7;
import Y2.EnumC0595z5;
import Y2.S7;
import android.hardware.camera2.CameraCaptureSession;
import android.location.Location;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import u.C1752D;
import u.C1770j;

/* renamed from: B.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0007b0 implements S7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f185a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f186b;

    /* renamed from: c, reason: collision with root package name */
    public Object f187c;

    public /* synthetic */ C0007b0(int i5) {
        this.f185a = i5;
    }

    public CameraCaptureSession.CaptureCallback a(CameraCaptureSession.CaptureCallback captureCallback) {
        if (!this.f186b) {
            return captureCallback;
        }
        C1770j c1770j = new C1770j(3);
        List list = (List) this.f187c;
        androidx.concurrent.futures.n nVar = (androidx.concurrent.futures.n) c1770j.f11994b;
        list.add(nVar);
        Log.d("RequestMonitor", "RequestListener " + c1770j + " monitoring " + this);
        nVar.addListener(new io.flutter.plugins.firebase.crashlytics.c(this, c1770j, nVar, 11), AbstractC0329u.a());
        return new C1752D(Arrays.asList(c1770j, captureCallback));
    }

    public ListenableFuture b() {
        List list = (List) this.f187c;
        if (list.isEmpty()) {
            return H.n.f1756U;
        }
        H.p i5 = H.l.i(new ArrayList(list));
        Z z2 = new Z(7);
        return H.l.f(H.l.j(i5, new J3.c(18, z2), AbstractC0329u.a()));
    }

    public void c() {
        this.f186b = false;
    }

    public void d(char c6) {
        c4.a aVar = (c4.a) this.f187c;
        aVar.b(aVar.f6550T, 1);
        char[] cArr = (char[]) aVar.f6551U;
        int i5 = aVar.f6550T;
        aVar.f6550T = i5 + 1;
        cArr[i5] = c6;
    }

    public void f() {
        LinkedList linkedList = new LinkedList((List) this.f187c);
        while (!linkedList.isEmpty()) {
            ListenableFuture listenableFuture = (ListenableFuture) linkedList.poll();
            Objects.requireNonNull(listenableFuture);
            listenableFuture.cancel(true);
        }
    }

    public void g(IllegalStateException illegalStateException) {
        if (this.f186b) {
            return;
        }
        this.f186b = true;
        C0007b0 c0007b0 = ((N0.f) this.f187c).f2554W;
        synchronized (c0007b0) {
            if (!c0007b0.f186b) {
                c0007b0.f186b = true;
                c0007b0.f187c = illegalStateException;
                c0007b0.notifyAll();
            }
        }
    }

    public String toString() {
        switch (this.f185a) {
            case 0:
                return "Metadata{mIsReversedHorizontal=" + this.f186b + ", mIsReversedVertical=false, mLocation=" + ((Location) this.f187c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // Y2.S7
    public B4.a zza() {
        u.o0 o0Var = new u.o0();
        o0Var.f12063c = this.f186b ? EnumC0595z5.TYPE_THICK : EnumC0595z5.TYPE_THIN;
        C0184d c0184d = new C0184d(8, false);
        c0184d.f3142T = (A5) this.f187c;
        o0Var.f12065e = new C0373a7(c0184d);
        return new B4.a(o0Var, 0);
    }

    public /* synthetic */ C0007b0(boolean z2, A5 a52) {
        this.f185a = 3;
        this.f186b = z2;
        this.f187c = a52;
    }

    public C0007b0(c4.a aVar) {
        this.f185a = 4;
        this.f187c = aVar;
        this.f186b = true;
    }

    public C0007b0(boolean z2) {
        this.f185a = 5;
        this.f187c = Collections.synchronizedList(new ArrayList());
        this.f186b = z2;
    }

    public C0007b0(N0.f fVar) {
        this.f185a = 1;
        this.f187c = fVar;
    }

    public void e() {
    }

    public void h() {
    }
}
