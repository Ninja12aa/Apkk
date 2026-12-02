package M4;

import O2.AbstractC0192d7;
import O2.C0271l6;
import O2.C0354u0;
import O2.C0364v0;
import O2.C0374w0;
import O2.G8;
import O2.RunnableC0225h0;
import O2.Y7;
import O2.Z7;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;
import i.AbstractC1040a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import n.C1434o;
import n.H0;
import n.K;
import n.t0;
import n0.z;
import u2.C1799I;
import u2.C1807f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: a, reason: collision with root package name */
    public int f2151a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2152b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2153c;

    /* JADX WARN: Type inference failed for: r1v1, types: [Y.k, java.util.Map] */
    public j(int i6, boolean z3) {
        switch (i6) {
            case 5:
                this.f2152b = Collections.synchronizedMap(new Y.k(0));
                this.f2151a = 0;
                return;
            default:
                this.f2152b = new Object[8];
                this.f2151a = 0;
                return;
        }
    }

    @Override // M4.h
    public void a(f fVar) {
        ((Handler) this.f2153c).post(fVar.f2137b);
    }

    @Override // M4.h
    public void b() {
        HandlerThread handlerThread = (HandlerThread) this.f2152b;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f2152b = null;
            this.f2153c = null;
        }
    }

    public void d() {
        t0 t0Var;
        ImageView imageView = (ImageView) this.f2152b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            K.a(drawable);
        }
        if (drawable != null && (t0Var = (t0) this.f2153c) != null) {
            C1434o.c(drawable, t0Var, imageView.getDrawableState());
        }
    }

    public void e(AttributeSet attributeSet, int i6) {
        int resourceId;
        ImageView imageView = (ImageView) this.f2152b;
        Context context = imageView.getContext();
        int[] iArr = AbstractC1040a.f7686e;
        e3.m O6 = e3.m.O(context, attributeSet, iArr, i6);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        z.d(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) O6.f7338Q, i6);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC0192d7.b(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                K.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(O6.I(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(K.c(typedArray.getInt(3, -1), null));
            }
            O6.R();
        } catch (Throwable th) {
            O6.R();
            throw th;
        }
    }

    public void f(String str, s2.d dVar) {
        int i6 = this.f2151a + 1;
        Object[] objArr = (Object[]) this.f2152b;
        int length = objArr.length;
        int i7 = i6 + i6;
        if (i7 > length) {
            if (i7 >= 0) {
                int i8 = length + (length >> 1) + 1;
                if (i8 < i7) {
                    int highestOneBit = Integer.highestOneBit(i7 - 1);
                    i8 = highestOneBit + highestOneBit;
                }
                if (i8 < 0) {
                    i8 = Integer.MAX_VALUE;
                }
                this.f2152b = Arrays.copyOf(objArr, i8);
            } else {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
        }
        Object[] objArr2 = (Object[]) this.f2152b;
        int i9 = this.f2151a;
        int i10 = i9 + i9;
        objArr2[i10] = str;
        objArr2[i10 + 1] = dVar;
        this.f2151a = i9 + 1;
    }

    public void g(u2.r rVar) {
        Map map = (Map) this.f2152b;
        if (!map.containsKey("ConnectionlessLifecycleHelper")) {
            map.put("ConnectionlessLifecycleHelper", rVar);
            if (this.f2151a > 0) {
                new I2.e(Looper.getMainLooper(), 2).post(new RunnableC0225h0(this, rVar, 12, false));
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("ConnectionlessLifecycleHelper".length() + 59);
        sb.append("LifecycleCallback with tag ConnectionlessLifecycleHelper already added to this fragment.");
        throw new IllegalArgumentException(sb.toString());
    }

    public void h(Bundle bundle) {
        Bundle bundle2;
        this.f2151a = 1;
        this.f2153c = bundle;
        for (Map.Entry entry : ((Map) this.f2152b).entrySet()) {
            u2.r rVar = (u2.r) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            rVar.b(bundle2);
        }
    }

    public byte[] i(int i6) {
        boolean z3;
        C0364v0 c0364v0;
        A3.d dVar;
        H0 h0 = (H0) this.f2152b;
        int i7 = i6 ^ 1;
        Y7 y7 = (Y7) this.f2153c;
        if (1 != i7) {
            z3 = false;
        } else {
            z3 = true;
        }
        y7.f2704h = Boolean.valueOf(z3);
        Y7 y72 = (Y7) this.f2153c;
        y72.f2702f = Boolean.FALSE;
        h0.f11847H = new Z7(y72);
        try {
            G8.b();
            G8 g8 = G8.f2396M;
            if (i6 == 0) {
                C0271l6 c0271l6 = new C0271l6(h0);
                C3.d dVar2 = new C3.d();
                g8.a(dVar2);
                dVar2.f708Q = true;
                StringWriter stringWriter = new StringWriter();
                try {
                    C3.e eVar = new C3.e(stringWriter, dVar2.f705H, dVar2.f706L, dVar2.f707M, dVar2.f708Q);
                    eVar.f(c0271l6);
                    eVar.h();
                    eVar.f710b.flush();
                } catch (IOException unused) {
                }
                return stringWriter.toString().getBytes("utf-8");
            }
            C0271l6 c0271l62 = new C0271l6(h0);
            C0374w0 c0374w0 = new C0374w0(0);
            g8.a(c0374w0);
            HashMap hashMap = new HashMap((HashMap) c0374w0.f3112L);
            HashMap hashMap2 = new HashMap((HashMap) c0374w0.f3113M);
            C0354u0 c0354u0 = (C0354u0) c0374w0.f3114Q;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                c0364v0 = new C0364v0(byteArrayOutputStream, hashMap, hashMap2, c0354u0);
                dVar = (A3.d) hashMap.get(C0271l6.class);
            } catch (IOException unused2) {
            }
            if (dVar != null) {
                dVar.a(c0271l62, c0364v0);
                return byteArrayOutputStream.toByteArray();
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(C0271l6.class)));
        } catch (UnsupportedEncodingException e5) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x000c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(int i6, int i7, Intent intent) {
        for (u2.r rVar : ((Map) this.f2152b).values()) {
            AtomicReference atomicReference = rVar.f13549M;
            C1807f c1807f = rVar.f13553Z;
            AtomicReference atomicReference2 = rVar.f13549M;
            C1799I c1799i = (C1799I) atomicReference.get();
            if (i6 != 1) {
                if (i6 == 2) {
                    int c6 = rVar.f13551X.c(rVar.a(), s2.f.f12778a);
                    if (c6 == 0) {
                        atomicReference2.set(null);
                        I2.e eVar = c1807f.f13532n;
                        eVar.sendMessage(eVar.obtainMessage(3));
                    } else if (c1799i != null) {
                        if (c1799i.f13502b.f12765L == 18 && c6 == 18) {
                        }
                    }
                }
                if (c1799i == null) {
                    s2.b bVar = c1799i.f13502b;
                    int i8 = c1799i.f13501a;
                    atomicReference2.set(null);
                    c1807f.h(bVar, i8);
                }
            } else if (i7 == -1) {
                atomicReference2.set(null);
                I2.e eVar2 = c1807f.f13532n;
                eVar2.sendMessage(eVar2.obtainMessage(3));
            } else if (i7 == 0) {
                if (c1799i != null) {
                    int i9 = 13;
                    if (intent != null) {
                        i9 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                    }
                    s2.b bVar2 = new s2.b(i9, null, c1799i.f13502b.toString());
                    int i10 = c1799i.f13501a;
                    atomicReference2.set(null);
                    c1807f.h(bVar2, i10);
                }
            } else if (c1799i == null) {
            }
        }
    }

    public void k(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.f2152b).entrySet()) {
                Bundle bundle2 = new Bundle();
                C1799I c1799i = (C1799I) ((u2.r) entry.getValue()).f13549M.get();
                if (c1799i != null) {
                    s2.b bVar = c1799i.f13502b;
                    bundle2.putBoolean("resolving_error", true);
                    bundle2.putInt("failed_client_id", c1799i.f13501a);
                    bundle2.putInt("failed_status", bVar.f12765L);
                    bundle2.putParcelable("failed_resolution", bVar.f12766M);
                }
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    @Override // M4.h
    public void start() {
        HandlerThread handlerThread = new HandlerThread("Sqflite", this.f2151a);
        this.f2152b = handlerThread;
        handlerThread.start();
        this.f2153c = new Handler(((HandlerThread) this.f2152b).getLooper());
    }

    public j(H0 h0, int i6) {
        this.f2153c = new Object();
        this.f2152b = h0;
        G8.b();
        this.f2151a = i6;
    }

    public j(int[] iArr, float[] fArr, int i6) {
        this.f2152b = iArr;
        this.f2153c = fArr;
        this.f2151a = i6;
        if (iArr.length == fArr.length) {
            if (iArr.length != 0) {
                int length = fArr.length;
                for (int i7 = 1; i7 < length; i7++) {
                    float[] fArr2 = (float[]) this.f2153c;
                    if (fArr2[i7] <= fArr2[i7 - 1]) {
                        throw new IllegalArgumentException("startPoints should be in increasing order");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("No colors have been defined");
        }
        throw new IllegalArgumentException("colors and startPoints should be same length");
    }

    public j(ImageView imageView) {
        this.f2151a = 0;
        this.f2152b = imageView;
    }
}
