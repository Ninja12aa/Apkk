package L5;

import B2.v;
import B7.i;
import E0.C;
import E0.RunnableC0042g;
import F0.k;
import G0.j;
import I0.l;
import I0.r;
import I7.p;
import N1.C0140a;
import N1.I;
import N1.J;
import N1.O;
import N1.X;
import N1.h0;
import O4.h;
import S0.k0;
import S0.l0;
import S0.t0;
import T7.d;
import T7.e;
import U7.m;
import Y4.E;
import Z6.f;
import android.app.Activity;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzaij;
import com.google.android.gms.internal.p002firebaseauthapi.zzaip;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import j2.C0857a;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import l0.AbstractActivityC0918A;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import q.f1;
import q2.s;
import r2.C1196j;
import v0.AbstractC1363f;
import v0.C1353P;
import x7.C1502k;
import y0.AbstractC1506a;
import z5.C1563d;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public class c implements F6.a, k, k0, L1.c, h0, h, f, d, Continuation, Z6.b {

    /* renamed from: b, reason: collision with root package name */
    public static volatile c f4339b;

    /* renamed from: a, reason: collision with root package name */
    public Object f4340a;

    public /* synthetic */ c(Object obj) {
        this.f4340a = obj;
    }

    public static ArrayList I(NetworkCapabilities networkCapabilities) {
        ArrayList arrayList = new ArrayList();
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            arrayList.add("none");
            return arrayList;
        }
        if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(5)) {
            arrayList.add("wifi");
        }
        if (networkCapabilities.hasTransport(3)) {
            arrayList.add("ethernet");
        }
        if (networkCapabilities.hasTransport(4)) {
            arrayList.add("vpn");
        }
        if (networkCapabilities.hasTransport(0)) {
            arrayList.add("mobile");
        }
        if (networkCapabilities.hasTransport(2)) {
            arrayList.add("bluetooth");
        }
        if (arrayList.isEmpty() && networkCapabilities.hasCapability(12)) {
            arrayList.add("other");
        }
        if (arrayList.isEmpty()) {
            arrayList.add("none");
        }
        return arrayList;
    }

    public static c O(boolean z8, int i9, int i10, int i11, int i12) {
        return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i9, i10, i11, i12, false, z8));
    }

    @Override // F0.k
    public long A(long j9) {
        return 1L;
    }

    @Override // F6.a
    public void B(F6.h hVar) {
        ((f1) ((W6.b) this.f4340a)).a(hVar);
    }

    @Override // F0.k
    public long D(long j9, long j10) {
        return 1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r7v4, types: [B7.i, I7.p] */
    @Override // T7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object E(e eVar, InterfaceC1572f interfaceC1572f) {
        T7.a aVar;
        int i9;
        Throwable th;
        m mVar;
        if (interfaceC1572f instanceof T7.a) {
            aVar = (T7.a) interfaceC1572f;
            int i10 = aVar.f6546d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f6546d = i10 - Integer.MIN_VALUE;
                Object obj = aVar.f6544b;
                A7.a aVar2 = A7.a.f168a;
                i9 = aVar.f6546d;
                C1502k c1502k = C1502k.f17666a;
                if (i9 != 0) {
                    p8.a.B(obj);
                    m mVar2 = new m(eVar, aVar.getContext());
                    try {
                        aVar.f6543a = mVar2;
                        aVar.f6546d = 1;
                        Object invoke = ((i) this.f4340a).invoke(mVar2, aVar);
                        if (invoke != aVar2) {
                            invoke = c1502k;
                        }
                        if (invoke == aVar2) {
                            return aVar2;
                        }
                        mVar = mVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        mVar = mVar2;
                        mVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mVar = aVar.f6543a;
                    try {
                        p8.a.B(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        mVar.releaseIntercepted();
                        throw th;
                    }
                }
                mVar.releaseIntercepted();
                return c1502k;
            }
        }
        aVar = new T7.a(this, interfaceC1572f);
        Object obj2 = aVar.f6544b;
        A7.a aVar22 = A7.a.f168a;
        i9 = aVar.f6546d;
        C1502k c1502k2 = C1502k.f17666a;
        if (i9 != 0) {
        }
        mVar.releaseIntercepted();
        return c1502k2;
    }

    public void G(C0140a c0140a) {
        int i9 = c0140a.f4512a;
        RecyclerView recyclerView = (RecyclerView) this.f4340a;
        if (i9 == 1) {
            recyclerView.f9264y.U(c0140a.f4513b, c0140a.f4514c);
            return;
        }
        if (i9 == 2) {
            recyclerView.f9264y.X(c0140a.f4513b, c0140a.f4514c);
        } else if (i9 == 4) {
            recyclerView.f9264y.Y(c0140a.f4513b, c0140a.f4514c);
        } else {
            if (i9 != 8) {
                return;
            }
            recyclerView.f9264y.W(c0140a.f4513b, c0140a.f4514c);
        }
    }

    public X H(int i9) {
        RecyclerView recyclerView = (RecyclerView) this.f4340a;
        int H8 = recyclerView.f9237e.H();
        int i10 = 0;
        X x8 = null;
        while (true) {
            if (i10 >= H8) {
                break;
            }
            X I8 = RecyclerView.I(recyclerView.f9237e.G(i10));
            if (I8 != null && !I8.h() && I8.f4494c == i9) {
                if (!((ArrayList) recyclerView.f9237e.f16023d).contains(I8.f4492a)) {
                    x8 = I8;
                    break;
                }
                x8 = I8;
            }
            i10++;
        }
        if (x8 == null || ((ArrayList) recyclerView.f9237e.f16023d).contains(x8.f4492a)) {
            return null;
        }
        return x8;
    }

    public B0.b J() {
        return null;
    }

    public H0.d K() {
        return (H0.d) this.f4340a;
    }

    public UUID L() {
        return AbstractC1363f.f16879a;
    }

    public int M() {
        return 1;
    }

    public void N(int i9, int i10) {
        int i11;
        int i12;
        RecyclerView recyclerView = (RecyclerView) this.f4340a;
        int H8 = recyclerView.f9237e.H();
        int i13 = i10 + i9;
        for (int i14 = 0; i14 < H8; i14++) {
            View G8 = recyclerView.f9237e.G(i14);
            X I8 = RecyclerView.I(G8);
            if (I8 != null && !I8.o() && (i12 = I8.f4494c) >= i9 && i12 < i13) {
                I8.a(2);
                I8.a(1024);
                ((J) G8.getLayoutParams()).f4448c = true;
            }
        }
        O o8 = recyclerView.f9232b;
        ArrayList arrayList = o8.f4458c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            X x8 = (X) arrayList.get(size);
            if (x8 != null && (i11 = x8.f4494c) >= i9 && i11 < i13) {
                x8.a(2);
                o8.e(size);
            }
        }
        recyclerView.f9255t0 = true;
    }

    public void P(int i9, int i10) {
        RecyclerView recyclerView = (RecyclerView) this.f4340a;
        int H8 = recyclerView.f9237e.H();
        for (int i11 = 0; i11 < H8; i11++) {
            X I8 = RecyclerView.I(recyclerView.f9237e.G(i11));
            if (I8 != null && !I8.o() && I8.f4494c >= i9) {
                I8.l(i10, false);
                recyclerView.f9250p0.f4477f = true;
            }
        }
        ArrayList arrayList = recyclerView.f9232b.f4458c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            X x8 = (X) arrayList.get(i12);
            if (x8 != null && x8.f4494c >= i9) {
                x8.l(i10, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f9253s0 = true;
    }

    public void Q(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        RecyclerView recyclerView = (RecyclerView) this.f4340a;
        int H8 = recyclerView.f9237e.H();
        int i18 = -1;
        if (i9 < i10) {
            i12 = i9;
            i11 = i10;
            i13 = -1;
        } else {
            i11 = i9;
            i12 = i10;
            i13 = 1;
        }
        for (int i19 = 0; i19 < H8; i19++) {
            X I8 = RecyclerView.I(recyclerView.f9237e.G(i19));
            if (I8 != null && (i17 = I8.f4494c) >= i12 && i17 <= i11) {
                if (i17 == i9) {
                    I8.l(i10 - i9, false);
                } else {
                    I8.l(i13, false);
                }
                recyclerView.f9250p0.f4477f = true;
            }
        }
        O o8 = recyclerView.f9232b;
        o8.getClass();
        if (i9 < i10) {
            i15 = i9;
            i14 = i10;
        } else {
            i14 = i9;
            i15 = i10;
            i18 = 1;
        }
        ArrayList arrayList = o8.f4458c;
        int size = arrayList.size();
        for (int i20 = 0; i20 < size; i20++) {
            X x8 = (X) arrayList.get(i20);
            if (x8 != null && (i16 = x8.f4494c) >= i15 && i16 <= i14) {
                if (i16 == i9) {
                    x8.l(i10 - i9, false);
                } else {
                    x8.l(i18, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f9253s0 = true;
    }

    public void R(Exception exc) {
        AbstractC1506a.n("MediaCodecAudioRenderer", "Audio sink error", exc);
        E0.h hVar = ((C) this.f4340a).f1856S0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new RunnableC0042g(hVar, exc, 5));
        }
    }

    public void S(int i9) {
        if (O2.a.b(this)) {
            return;
        }
        C0857a c0857a = (C0857a) this.f4340a;
        try {
            if (i9 == 0) {
                try {
                    String string = c0857a.b().f9879a.getString("install_referrer");
                    if (string != null) {
                        if (!P7.h.E(string, "fb")) {
                            if (P7.h.E(string, "facebook")) {
                            }
                        }
                        String str = C1196j.f15690c;
                        s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("install_referrer", string).apply();
                    }
                    s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                } catch (RemoteException | Exception unused) {
                    return;
                }
            } else if (i9 == 2) {
                s.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
            }
            c0857a.a();
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public void T() {
        l lVar = (l) this.f4340a;
        int i9 = lVar.f3089E - 1;
        lVar.f3089E = i9;
        if (i9 > 0) {
            return;
        }
        int i10 = 0;
        for (r rVar : lVar.f3091G) {
            rVar.f();
            i10 += rVar.f3155V.f6166a;
        }
        C1353P[] c1353pArr = new C1353P[i10];
        int i11 = 0;
        for (r rVar2 : lVar.f3091G) {
            rVar2.f();
            int i12 = rVar2.f3155V.f6166a;
            int i13 = 0;
            while (i13 < i12) {
                rVar2.f();
                c1353pArr[i11] = rVar2.f3155V.a(i13);
                i13++;
                i11++;
            }
        }
        lVar.f3090F = new t0(c1353pArr);
        lVar.f3088D.f(lVar);
    }

    public boolean V(String str) {
        return false;
    }

    public void W(boolean z8) {
        ((WebSettingsBoundaryInterface) this.f4340a).setPaymentRequestEnabled(z8);
    }

    @Override // Z6.f
    public void a(String str, Z6.d dVar) {
        ((Q6.i) this.f4340a).y(str, dVar, null);
    }

    @Override // F0.k
    public long b(long j9) {
        return 0L;
    }

    @Override // F0.k
    public long c(long j9, long j10) {
        return 0L;
    }

    @Override // L1.c
    public void d(int i9, Serializable serializable) {
        String str;
        switch (i9) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            default:
                str = StringUtils.EMPTY;
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i9 == 6 || i9 == 7 || i9 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f4340a).setResultCode(i9);
    }

    @Override // N1.h0
    public int g() {
        I i9 = (I) this.f4340a;
        return i9.f4445o - i9.B();
    }

    @Override // S0.k0
    public void i(l0 l0Var) {
        l lVar = (l) this.f4340a;
        lVar.f3088D.i(lVar);
    }

    @Override // N1.h0
    public int j(View view) {
        J j9 = (J) view.getLayoutParams();
        ((I) this.f4340a).getClass();
        return (view.getTop() - ((J) view.getLayoutParams()).f4447b.top) - ((ViewGroup.MarginLayoutParams) j9).topMargin;
    }

    @Override // F0.k
    public long k(long j9, long j10) {
        return 0L;
    }

    @Override // Z6.f
    public void l(String str, ByteBuffer byteBuffer) {
        ((Q6.i) this.f4340a).s(str, byteBuffer, null);
    }

    @Override // F0.k
    public long m(long j9, long j10) {
        return -9223372036854775807L;
    }

    @Override // F0.k
    public j n(long j9) {
        return (j) this.f4340a;
    }

    @Override // O4.h
    public Object o(String str) {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < 2; i9++) {
            Provider provider = Security.getProvider(strArr[i9]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (true) {
            boolean hasNext = it.hasNext();
            O4.j jVar = (O4.j) this.f4340a;
            if (!hasNext) {
                return jVar.e(str, null);
            }
            try {
                return jVar.e(str, (Provider) it.next());
            } catch (Exception e9) {
                if (exc == null) {
                    exc = e9;
                }
            }
        }
    }

    @Override // Z6.f
    public C1563d p(Z6.m mVar) {
        return ((Q6.i) this.f4340a).p(mVar);
    }

    @Override // F0.k
    public boolean q() {
        return true;
    }

    @Override // L1.c
    public void r() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // Z6.f
    public void s(String str, ByteBuffer byteBuffer, Z6.e eVar) {
        ((Q6.i) this.f4340a).s(str, byteBuffer, eVar);
    }

    @Override // Z6.b
    public void t(Object obj, R2.C c3) {
        HashMap hashMap;
        HashMap hashMap2;
        s3.k kVar = (s3.k) this.f4340a;
        if (((io.flutter.view.b) kVar.f16023d) == null) {
            c3.h(null);
            return;
        }
        hashMap = (HashMap) obj;
        String str = (String) hashMap.get("type");
        hashMap2 = (HashMap) hashMap.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) hashMap2.get("message");
                if (str2 != null) {
                    io.flutter.view.b bVar = (io.flutter.view.b) kVar.f16023d;
                    if (Build.VERSION.SDK_INT < 28) {
                        io.flutter.view.h hVar = (io.flutter.view.h) bVar.f12880a;
                        AccessibilityEvent e9 = hVar.e(0, 32);
                        e9.getText().add(str2);
                        hVar.i(e9);
                        break;
                    } else {
                        bVar.getClass();
                        break;
                    }
                }
                break;
            case "announce":
                String str3 = (String) hashMap2.get("message");
                if (str3 != null) {
                    io.flutter.view.b bVar2 = (io.flutter.view.b) kVar.f16023d;
                    if (Build.VERSION.SDK_INT >= 36) {
                        bVar2.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((io.flutter.view.h) bVar2.f12880a).f12968a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) hashMap.get("nodeId");
                if (num != null) {
                    io.flutter.view.b bVar3 = (io.flutter.view.b) kVar.f16023d;
                    ((io.flutter.view.h) bVar3.f12880a).h(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) hashMap.get("nodeId");
                if (num2 != null) {
                    io.flutter.view.b bVar4 = (io.flutter.view.b) kVar.f16023d;
                    ((io.flutter.view.h) bVar4.f12880a).h(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) hashMap.get("nodeId");
                if (num3 != null) {
                    io.flutter.view.b bVar5 = (io.flutter.view.b) kVar.f16023d;
                    ((io.flutter.view.h) bVar5.f12880a).h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        c3.h(null);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            D.g(exception);
            return Tasks.forException(exception);
        }
        zzaij zzaijVar = (zzaij) task.getResult();
        if (!(zzaijVar instanceof zzaip)) {
            throw new IllegalArgumentException(v.k("Response should be an instance of StartTotpMfaEnrollmentResponse but was ", zzaijVar.getClass().getName(), "."));
        }
        zzaip zzaipVar = (zzaip) zzaijVar;
        String zzf = zzaipVar.zzf();
        D.d(zzf);
        String zze = zzaipVar.zze();
        D.d(zze);
        int zzc = zzaipVar.zzc();
        int zzb = zzaipVar.zzb();
        long zzd = zzaipVar.zzd();
        String zza = zzaipVar.zza();
        D.d(zza);
        return Tasks.forResult(new E(zzf, zze, zzc, zzb, zzd, zza, (FirebaseAuth) this.f4340a));
    }

    @Override // N1.h0
    public View u(int i9) {
        return ((I) this.f4340a).u(i9);
    }

    @Override // F0.k
    public long v() {
        return 0L;
    }

    @Override // F6.a
    public Activity w() {
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) ((W6.b) this.f4340a)).f15288a;
        kotlin.jvm.internal.k.e(abstractActivityC0918A, "getActivity(...)");
        return abstractActivityC0918A;
    }

    @Override // N1.h0
    public int x() {
        return ((I) this.f4340a).E();
    }

    @Override // Z6.f
    public void y(String str, Z6.d dVar, C1563d c1563d) {
        ((Q6.i) this.f4340a).y(str, dVar, c1563d);
    }

    @Override // N1.h0
    public int z(View view) {
        J j9 = (J) view.getLayoutParams();
        ((I) this.f4340a).getClass();
        return view.getBottom() + ((J) view.getLayoutParams()).f4447b.bottom + ((ViewGroup.MarginLayoutParams) j9).bottomMargin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(p pVar) {
        this.f4340a = (i) pVar;
    }

    public void F(H0.f fVar) {
    }

    public void U(H0.f fVar) {
    }

    @Override // F0.k
    public long e(long j9, long j10) {
        return j10;
    }
}
