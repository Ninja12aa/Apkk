package O3;

import B.C0006d;
import B.E0;
import B0.Y;
import B0.a0;
import B0.f0;
import H.T;
import O2.J7;
import O2.M0;
import O2.O0;
import P5.C0592l;
import P5.O;
import android.accounts.Account;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.Log;
import android.view.ViewGroup;
import com.google.android.gms.internal.auth.AbstractC0792e;
import com.google.android.gms.internal.auth.C0810q;
import com.google.android.gms.internal.auth.N;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d2.InterfaceC0907b;
import f3.C0954f;
import f3.C0958j;
import g5.C1007a;
import g5.InterfaceC1008b;
import g5.InterfaceC1009c;
import g5.InterfaceC1012f;
import g5.InterfaceC1018l;
import i2.InterfaceC1049d;
import io.flutter.embedding.engine.FlutterJNI;
import io.sentry.C1174q;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.AbstractC1394c;
import n2.AbstractC1479b;
import n2.InterfaceC1482e;
import o4.C1501b;
import q2.C1567k;
import r5.InterfaceC1637a;
import s0.C1646d;
import s0.C1652j;
import s0.C1655m;
import s0.Q;
import s0.W;
import s3.C1668a;
import s5.C1686n;
import u.w0;
import w5.EnumC1877a;
import x0.C1882a;
import x5.AbstractC1903c;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y implements N4.d, InterfaceC0907b, InterfaceC1482e, w0 {

    /* renamed from: X, reason: collision with root package name */
    public static y f3283X;

    /* renamed from: H, reason: collision with root package name */
    public Object f3284H;

    /* renamed from: L, reason: collision with root package name */
    public Object f3285L;

    /* renamed from: M, reason: collision with root package name */
    public Object f3286M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f3287Q;

    public /* synthetic */ y(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3284H = obj;
        this.f3285L = obj2;
        this.f3286M = obj3;
        this.f3287Q = obj4;
    }

    public static synchronized y v() {
        y yVar;
        synchronized (y.class) {
            try {
                if (f3283X == null) {
                    f3283X = new y(0);
                }
                yVar = f3283X;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yVar;
    }

    public void A(f0 f0Var) {
        B0.C c6 = f0Var.f557c;
        String str = c6.f366X;
        HashMap hashMap = (HashMap) this.f3285L;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(c6.f366X, f0Var);
        if (c6.f388v0) {
            if (c6.f387u0) {
                ((a0) this.f3287Q).c(c6);
            } else {
                ((a0) this.f3287Q).g(c6);
            }
            c6.f388v0 = false;
        }
        if (Y.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + c6);
        }
    }

    public void B(f0 f0Var) {
        HashMap hashMap = (HashMap) this.f3285L;
        B0.C c6 = f0Var.f557c;
        if (c6.f387u0) {
            ((a0) this.f3287Q).g(c6);
        }
        if (hashMap.get(c6.f366X) == f0Var && ((f0) hashMap.put(c6.f366X, null)) != null && Y.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + c6);
        }
    }

    public void C(l3.a aVar) {
        aVar.getClass();
        l3.s sVar = new l3.s(l3.q.class, aVar.f11498a);
        HashMap hashMap = (HashMap) this.f3285L;
        if (hashMap.containsKey(sVar)) {
            l3.a aVar2 = (l3.a) hashMap.get(sVar);
            if (aVar2.equals(aVar) && aVar.equals(aVar2)) {
                return;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + sVar);
        }
        hashMap.put(sVar, aVar);
    }

    public void D(l3.c cVar) {
        l3.t tVar = new l3.t(cVar.f11500a, l3.q.class);
        HashMap hashMap = (HashMap) this.f3284H;
        if (hashMap.containsKey(tVar)) {
            l3.c cVar2 = (l3.c) hashMap.get(tVar);
            if (cVar2.equals(cVar) && cVar.equals(cVar2)) {
                return;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + tVar);
        }
        hashMap.put(tVar, cVar);
    }

    public void E(l3.l lVar) {
        lVar.getClass();
        l3.s sVar = new l3.s(l3.r.class, lVar.f11516a);
        HashMap hashMap = (HashMap) this.f3287Q;
        if (hashMap.containsKey(sVar)) {
            l3.l lVar2 = (l3.l) hashMap.get(sVar);
            if (lVar2.equals(lVar) && lVar.equals(lVar2)) {
                return;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + sVar);
        }
        hashMap.put(sVar, lVar);
    }

    public void F(l3.m mVar) {
        l3.t tVar = new l3.t(mVar.f11517a, l3.r.class);
        HashMap hashMap = (HashMap) this.f3286M;
        if (hashMap.containsKey(tVar)) {
            l3.m mVar2 = (l3.m) hashMap.get(tVar);
            if (mVar2.equals(mVar) && mVar.equals(mVar2)) {
                return;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + tVar);
        }
        hashMap.put(tVar, mVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0061, code lost:
    
        if (r9.c(r1) == r2) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[Catch: all -> 0x008c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008c, blocks: (B:25:0x0064, B:29:0x0077), top: B:24:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r3v5, types: [X5.a] */
    /* JADX WARN: Type inference failed for: r8v0, types: [O3.y] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object G(AbstractC1903c abstractC1903c) {
        Q q6;
        int i6;
        X5.c cVar;
        X5.a aVar;
        Throwable th;
        C0592l c0592l = (C0592l) this.f3285L;
        try {
            if (abstractC1903c instanceof Q) {
                q6 = (Q) abstractC1903c;
                int i7 = q6.f12647Z;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    q6.f12647Z = i7 - Integer.MIN_VALUE;
                    Object obj = q6.f12645X;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = q6.f12647Z;
                    C1686n c1686n = C1686n.f12852a;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                aVar = q6.f12644Q;
                                try {
                                    J7.b(obj);
                                    c0592l.G(c1686n);
                                    ((X5.c) aVar).e(null);
                                    return c1686n;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((X5.c) aVar).e(null);
                                    throw th;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r32 = q6.f12644Q;
                        J7.b(obj);
                        cVar = r32;
                    } else {
                        J7.b(obj);
                        c0592l.getClass();
                        if (!(P5.a0.f3780H.get(c0592l) instanceof O)) {
                            return c1686n;
                        }
                        cVar = (X5.c) this.f3284H;
                        q6.f12644Q = cVar;
                        q6.f12647Z = 1;
                    }
                    c0592l.getClass();
                    if (P5.a0.f3780H.get(c0592l) instanceof O) {
                        cVar.e(null);
                        return c1686n;
                    }
                    q6.f12644Q = cVar;
                    q6.f12647Z = 2;
                    if (p(q6) != enumC1877a) {
                        aVar = cVar;
                        c0592l.G(c1686n);
                        ((X5.c) aVar).e(null);
                        return c1686n;
                    }
                    return enumC1877a;
                }
            }
            c0592l.getClass();
            if (P5.a0.f3780H.get(c0592l) instanceof O) {
            }
        } catch (Throwable th3) {
            aVar = cVar;
            th = th3;
            ((X5.c) aVar).e(null);
            throw th;
        }
        q6 = new Q(this, abstractC1903c);
        Object obj2 = q6.f12645X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = q6.f12647Z;
        C1686n c1686n2 = C1686n.f12852a;
        if (i6 == 0) {
        }
    }

    public void H(Serializable serializable, InterfaceC1009c interfaceC1009c) {
        C1007a c1007a;
        InterfaceC1012f interfaceC1012f = (InterfaceC1012f) this.f3285L;
        String str = (String) this.f3284H;
        ByteBuffer a6 = ((InterfaceC1018l) this.f3286M).a(serializable);
        if (interfaceC1009c == null) {
            c1007a = null;
        } else {
            c1007a = new C1007a(this, interfaceC1009c);
        }
        interfaceC1012f.j(str, a6, c1007a);
    }

    public void I(Drawable drawable) {
        ViewGroup viewGroup = (ViewGroup) this.f3285L;
        viewGroup.setBackgroundDrawable(drawable);
        Rect rect = new Rect();
        drawable.getPadding(rect);
        viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void J(InterfaceC1008b interfaceC1008b) {
        String str = (String) this.f3284H;
        InterfaceC1012f interfaceC1012f = (InterfaceC1012f) this.f3285L;
        F3.f fVar = (F3.f) this.f3287Q;
        V0.a aVar = null;
        if (fVar != null) {
            if (interfaceC1008b != null) {
                aVar = new V0.a(this, interfaceC1008b, 17, false);
            }
            interfaceC1012f.h(str, aVar, fVar);
        } else {
            if (interfaceC1008b != null) {
                aVar = new V0.a(this, interfaceC1008b, 17, false);
            }
            interfaceC1012f.a(str, aVar);
        }
    }

    public Bundle K(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.f3286M;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    @Override // N4.d
    public void a(Object obj) {
        this.f3285L = obj;
    }

    @Override // u.w0
    public void b(TotalCaptureResult totalCaptureResult) {
        Rect rect;
        if (((a0.i) this.f3286M) != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request == null) {
                rect = null;
            } else {
                rect = (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            }
            Rect rect2 = (Rect) this.f3287Q;
            if (rect2 != null && rect2.equals(rect)) {
                ((a0.i) this.f3286M).a(null);
                this.f3286M = null;
                this.f3287Q = null;
            }
        }
    }

    @Override // N4.d
    public void c(String str, Object obj) {
        this.f3284H = "sqlite_error";
        this.f3286M = str;
        this.f3287Q = obj;
    }

    @Override // u.w0
    public void d(float f2, a0.i iVar) {
        ((Rect) ((v.i) this.f3284H).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)).getClass();
        float width = r0.width() / f2;
        float height = r0.height() / f2;
        float width2 = (r0.width() - width) / 2.0f;
        float height2 = (r0.height() - height) / 2.0f;
        this.f3285L = new Rect((int) width2, (int) height2, (int) (width2 + width), (int) (height2 + height));
        a0.i iVar2 = (a0.i) this.f3286M;
        if (iVar2 != null) {
            iVar2.b(new Exception("There is a new zoomRatio being set"));
        }
        this.f3287Q = (Rect) this.f3285L;
        this.f3286M = iVar;
    }

    @Override // u.w0
    public Rect e() {
        Rect rect = (Rect) this.f3285L;
        if (rect != null) {
            return rect;
        }
        Rect rect2 = (Rect) ((v.i) this.f3284H).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect2.getClass();
        return rect2;
    }

    @Override // u.w0
    public float f() {
        Float f2 = (Float) ((v.i) this.f3284H).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f2 == null || f2.floatValue() < 1.0f) {
            return 1.0f;
        }
        return f2.floatValue();
    }

    @Override // u.w0
    public float g() {
        return 1.0f;
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        return new y((Executor) ((InterfaceC1637a) this.f3284H).get(), (InterfaceC1049d) ((InterfaceC1637a) this.f3285L).get(), (e3.m) ((e3.m) this.f3286M).get(), (j2.c) ((InterfaceC1637a) this.f3287Q).get());
    }

    @Override // u.w0
    public void h(B.M m6) {
        Rect rect = (Rect) this.f3285L;
        if (rect != null) {
            m6.c(CaptureRequest.SCALER_CROP_REGION, rect, T.REQUIRED);
        }
    }

    @Override // u.w0
    public void i() {
        this.f3287Q = null;
        this.f3285L = null;
        a0.i iVar = (a0.i) this.f3286M;
        if (iVar != null) {
            iVar.b(new Exception("Camera is not active."));
            this.f3286M = null;
        }
    }

    public void j(B0.C c6) {
        if (!((ArrayList) this.f3284H).contains(c6)) {
            synchronized (((ArrayList) this.f3284H)) {
                ((ArrayList) this.f3284H).add(c6);
            }
            c6.f372d0 = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + c6);
    }

    @Override // n2.InterfaceC1482e
    public Object k(IBinder iBinder) {
        IInterface aVar;
        Account account = (Account) this.f3285L;
        String str = (String) this.f3284H;
        Bundle bundle = (Bundle) this.f3286M;
        Context context = (Context) this.f3287Q;
        int i6 = com.google.android.gms.internal.auth.F.f6560f;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
            if (queryLocalInterface instanceof N) {
                aVar = (N) queryLocalInterface;
            } else {
                aVar = new H2.a(iBinder, "com.google.android.auth.IAuthManagerService", 7);
            }
        }
        C0810q c0810q = (C0810q) aVar;
        c0810q.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(c0810q.f1416g);
        AbstractC0792e.b(obtain, account);
        obtain.writeString(str);
        AbstractC0792e.b(obtain, bundle);
        Parcel p6 = c0810q.p(obtain, 5);
        Bundle bundle2 = (Bundle) AbstractC0792e.a(p6, Bundle.CREATOR);
        p6.recycle();
        if (bundle2 != null) {
            return AbstractC1479b.c(context, bundle2);
        }
        throw new IOException("Service call returned null");
    }

    public SpannableString l() {
        if (((String) this.f3284H) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f3284H);
        List<io.flutter.view.n> list = (List) this.f3285L;
        if (list != null) {
            for (io.flutter.view.n nVar : list) {
                int ordinal = nVar.f8454c.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((io.flutter.view.l) nVar).f8451d)), nVar.f8452a, nVar.f8453b, 0);
                    }
                } else {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), nVar.f8452a, nVar.f8453b, 0);
                }
            }
        }
        String str = (String) this.f3287Q;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f3287Q), 0, ((String) this.f3284H).length(), 0);
        }
        String str2 = (String) this.f3286M;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f3286M)), 0, ((String) this.f3284H).length(), 0);
        }
        return spannableString;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, f3.f] */
    public C0954f m() {
        C1174q c1174q;
        f3.k kVar = (f3.k) this.f3284H;
        if (kVar != null) {
            C1174q c1174q2 = (C1174q) this.f3285L;
            if (c1174q2 != null && (c1174q = (C1174q) this.f3286M) != null) {
                if (kVar.f7453b == ((C1668a) c1174q2.f10241H).f12805a.length) {
                    if (kVar.f7454c == ((C1668a) c1174q.f10241H).f12805a.length) {
                        C0958j c0958j = kVar.f7456e;
                        C0958j c0958j2 = C0958j.j;
                        if (c0958j != c0958j2 && ((Integer) this.f3287Q) == null) {
                            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                        }
                        if (c0958j != c0958j2 || ((Integer) this.f3287Q) == null) {
                            if (c0958j == c0958j2) {
                                C1668a.a(new byte[0]);
                            } else if (c0958j == C0958j.f7435i) {
                                C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f3287Q).intValue()).array());
                            } else if (c0958j == C0958j.f7434h) {
                                C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f3287Q).intValue()).array());
                            } else {
                                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + ((f3.k) this.f3284H).f7456e);
                            }
                            return new Object();
                        }
                        throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    throw new GeneralSecurityException("HMAC key size mismatch");
                }
                throw new GeneralSecurityException("AES key size mismatch");
            }
            throw new GeneralSecurityException("Cannot build without key material");
        }
        throw new GeneralSecurityException("Cannot build without parameters");
    }

    public m3.l n() {
        Integer num = (Integer) this.f3284H;
        if (num != null) {
            if (((Integer) this.f3285L) != null) {
                if (((m3.c) this.f3286M) != null) {
                    if (((m3.c) this.f3287Q) != null) {
                        if (num.intValue() >= 16) {
                            Integer num2 = (Integer) this.f3285L;
                            int intValue = num2.intValue();
                            m3.c cVar = (m3.c) this.f3286M;
                            if (intValue >= 10) {
                                if (cVar == m3.c.f11717g) {
                                    if (intValue > 20) {
                                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
                                    }
                                } else if (cVar == m3.c.f11718h) {
                                    if (intValue > 28) {
                                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
                                    }
                                } else if (cVar == m3.c.f11719i) {
                                    if (intValue > 32) {
                                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
                                    }
                                } else if (cVar == m3.c.j) {
                                    if (intValue > 48) {
                                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
                                    }
                                } else if (cVar == m3.c.f11720k) {
                                    if (intValue > 64) {
                                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
                                    }
                                } else {
                                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                                }
                                return new m3.l(((Integer) this.f3284H).intValue(), ((Integer) this.f3285L).intValue(), (m3.c) this.f3287Q, (m3.c) this.f3286M);
                            }
                            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
                        }
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f3284H));
                    }
                    throw new GeneralSecurityException("variant is not set");
                }
                throw new GeneralSecurityException("hash type is not set");
            }
            throw new GeneralSecurityException("tag size is not set");
        }
        throw new GeneralSecurityException("key size is not set");
    }

    public void o() {
        E0 e02;
        M0.a();
        C1567k c1567k = (C1567k) this.f3285L;
        c1567k.getClass();
        M0.a();
        G.a aVar = (G.a) c1567k.f12440Q;
        Objects.requireNonNull(aVar);
        final B.w0 w0Var = (B.w0) c1567k.f12438L;
        Objects.requireNonNull(w0Var);
        final B.w0 w0Var2 = (B.w0) c1567k.f12439M;
        E0 e03 = aVar.f1016a;
        Objects.requireNonNull(e03);
        e03.a();
        E0 e04 = aVar.f1016a;
        Objects.requireNonNull(e04);
        final int i6 = 0;
        K.i.d(e04.f1260e).a(new Runnable() { // from class: G.d
            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        w0Var.f();
                        return;
                    case 1:
                        B.w0 w0Var3 = w0Var;
                        if (w0Var3 != null) {
                            w0Var3.f();
                            return;
                        }
                        return;
                    default:
                        B.w0 w0Var4 = w0Var;
                        if (w0Var4 != null) {
                            w0Var4.f();
                            return;
                        }
                        return;
                }
            }
        }, O0.d());
        E0 e05 = aVar.f1018c;
        if (e05 != null) {
            e05.a();
            final int i7 = 1;
            final B.w0 w0Var3 = null;
            K.i.d(aVar.f1018c.f1260e).a(new Runnable() { // from class: G.d
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            w0Var3.f();
                            return;
                        case 1:
                            B.w0 w0Var32 = w0Var3;
                            if (w0Var32 != null) {
                                w0Var32.f();
                                return;
                            }
                            return;
                        default:
                            B.w0 w0Var4 = w0Var3;
                            if (w0Var4 != null) {
                                w0Var4.f();
                                return;
                            }
                            return;
                    }
                }
            }, O0.d());
        }
        if (aVar.f1021f.size() > 1 && (e02 = aVar.f1017b) != null) {
            e02.a();
            final int i8 = 2;
            K.i.d(aVar.f1017b.f1260e).a(new Runnable() { // from class: G.d
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i8) {
                        case 0:
                            w0Var2.f();
                            return;
                        case 1:
                            B.w0 w0Var32 = w0Var2;
                            if (w0Var32 != null) {
                                w0Var32.f();
                                return;
                            }
                            return;
                        default:
                            B.w0 w0Var4 = w0Var2;
                            if (w0Var4 != null) {
                                w0Var4.f();
                                return;
                            }
                            return;
                    }
                }
            }, O0.d());
        }
        ((C0006d) this.f3286M).getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(AbstractC1903c abstractC1903c) {
        C1652j c1652j;
        int i6;
        C1646d c1646d;
        s0.D d6 = (s0.D) this.f3287Q;
        if (abstractC1903c instanceof C1652j) {
            c1652j = (C1652j) abstractC1903c;
            int i7 = c1652j.f12688Y;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1652j.f12688Y = i7 - Integer.MIN_VALUE;
                Object obj = c1652j.f12686Q;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1652j.f12688Y;
                if (i6 == 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            J7.b(obj);
                            c1646d = (C1646d) obj;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        J7.b(obj);
                        c1646d = (C1646d) obj;
                    }
                } else {
                    J7.b(obj);
                    List list = (List) this.f3286M;
                    if (list != null && !list.isEmpty()) {
                        W h6 = d6.h();
                        C1655m c1655m = new C1655m(d6, this, null);
                        c1652j.f12688Y = 2;
                        obj = h6.b(c1655m, c1652j);
                    } else {
                        c1652j.f12688Y = 1;
                        obj = s0.D.f(d6, false, c1652j);
                    }
                    return enumC1877a;
                }
                d6.f12607Z.Q(c1646d);
                return C1686n.f12852a;
            }
        }
        c1652j = new C1652j(this, abstractC1903c);
        Object obj2 = c1652j.f12686Q;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1652j.f12688Y;
        if (i6 == 0) {
        }
        d6.f12607Z.Q(c1646d);
        return C1686n.f12852a;
    }

    public B0.C q(String str) {
        f0 f0Var = (f0) ((HashMap) this.f3285L).get(str);
        if (f0Var != null) {
            return f0Var.f557c;
        }
        return null;
    }

    public B0.C r(String str) {
        for (f0 f0Var : ((HashMap) this.f3285L).values()) {
            if (f0Var != null) {
                B0.C c6 = f0Var.f557c;
                if (!str.equals(c6.f366X)) {
                    c6 = c6.f381n0.f457c.r(str);
                }
                if (c6 != null) {
                    return c6;
                }
            }
        }
        return null;
    }

    public ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : ((HashMap) this.f3285L).values()) {
            if (f0Var != null) {
                arrayList.add(f0Var);
            }
        }
        return arrayList;
    }

    public ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : ((HashMap) this.f3285L).values()) {
            if (f0Var != null) {
                arrayList.add(f0Var.f557c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List u() {
        ArrayList arrayList;
        if (((ArrayList) this.f3284H).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f3284H)) {
            arrayList = new ArrayList((ArrayList) this.f3284H);
        }
        return arrayList;
    }

    public File w(Context context) {
        ((C1501b) this.f3285L).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public boolean x(Context context) {
        boolean z3;
        if (((Boolean) this.f3286M) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f3286M = Boolean.valueOf(z3);
        }
        if (!((Boolean) this.f3285L).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f3286M).booleanValue();
    }

    public boolean y(Context context) {
        boolean z3;
        if (((Boolean) this.f3285L) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f3285L = Boolean.valueOf(z3);
        }
        if (!((Boolean) this.f3285L).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f3285L).booleanValue();
    }

    public void z(String str, Object... objArr) {
        String format = String.format(Locale.US, str, objArr);
        if (((B1.a) this.f3287Q) != null) {
            FlutterJNI.a(format);
        }
    }

    public /* synthetic */ y(Object obj, String str, Object obj2, Object obj3) {
        this.f3285L = obj;
        this.f3284H = str;
        this.f3286M = obj2;
        this.f3287Q = obj3;
    }

    public y(l3.u uVar) {
        this.f3284H = new HashMap(uVar.f11535a);
        this.f3285L = new HashMap(uVar.f11536b);
        this.f3286M = new HashMap(uVar.f11537c);
        this.f3287Q = new HashMap(uVar.f11538d);
    }

    public y(H.K k6, C1931a c1931a, u.I i6, io.sentry.internal.debugmeta.b bVar) {
        G5.i.f("cameraRepository", k6);
        G5.i.f("cameraCoordinator", c1931a);
        G5.i.f("useCaseConfigFactory", i6);
        G5.i.f("streamSpecsCalculator", bVar);
        this.f3284H = k6;
        this.f3285L = c1931a;
        this.f3286M = i6;
        this.f3287Q = bVar;
    }

    public y(Typeface typeface, x0.b bVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        this.f3287Q = typeface;
        this.f3284H = bVar;
        this.f3286M = new w0.p(RecognitionOptions.UPC_E);
        int a6 = bVar.a(6);
        if (a6 != 0) {
            int i10 = a6 + bVar.f12097H;
            i6 = ((ByteBuffer) bVar.f12100Q).getInt(((ByteBuffer) bVar.f12100Q).getInt(i10) + i10);
        } else {
            i6 = 0;
        }
        this.f3285L = new char[i6 * 2];
        int a7 = bVar.a(6);
        if (a7 != 0) {
            int i11 = a7 + bVar.f12097H;
            i7 = ((ByteBuffer) bVar.f12100Q).getInt(((ByteBuffer) bVar.f12100Q).getInt(i11) + i11);
        } else {
            i7 = 0;
        }
        for (int i12 = 0; i12 < i7; i12++) {
            w0.s sVar = new w0.s(this, i12);
            C1882a b6 = sVar.b();
            int a8 = b6.a(4);
            Character.toChars(a8 != 0 ? ((ByteBuffer) b6.f12100Q).getInt(a8 + b6.f12097H) : 0, (char[]) this.f3285L, i12 * 2);
            C1882a b7 = sVar.b();
            int a9 = b7.a(16);
            if (a9 != 0) {
                int i13 = a9 + b7.f12097H;
                i8 = ((ByteBuffer) b7.f12100Q).getInt(((ByteBuffer) b7.f12100Q).getInt(i13) + i13);
            } else {
                i8 = 0;
            }
            AbstractC1394c.a("invalid metadata codepoint length", i8 > 0);
            w0.p pVar = (w0.p) this.f3286M;
            C1882a b8 = sVar.b();
            int a10 = b8.a(16);
            if (a10 != 0) {
                int i14 = a10 + b8.f12097H;
                i9 = ((ByteBuffer) b8.f12100Q).getInt(((ByteBuffer) b8.f12100Q).getInt(i14) + i14);
            } else {
                i9 = 0;
            }
            pVar.a(sVar, 0, i9 - 1);
        }
    }

    public y(int i6) {
        switch (i6) {
            case 2:
                this.f3284H = new ArrayList();
                this.f3285L = new HashMap();
                this.f3286M = new HashMap();
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                Object obj = new Object();
                n1.h hVar = new n1.h(8);
                this.f3284H = new HashSet();
                this.f3285L = obj;
                this.f3286M = hVar;
                return;
            case 15:
                this.f3284H = new HashMap();
                this.f3285L = new HashMap();
                this.f3286M = new HashMap();
                this.f3287Q = new HashMap();
                return;
            default:
                this.f3284H = null;
                this.f3285L = null;
                this.f3286M = null;
                this.f3287Q = new ArrayDeque();
                return;
        }
    }
}
