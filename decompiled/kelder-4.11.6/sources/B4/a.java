package B4;

import E2.C;
import E2.k;
import H1.E;
import T2.g;
import X2.AbstractC0322s4;
import X2.C0275k4;
import Y2.C0525r7;
import Y2.C5;
import Y2.L;
import Y2.M;
import Y2.Q;
import Y2.X7;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;
import g3.J1;
import h0.C1434e;
import i.AbstractC1449a;
import j4.f;
import j4.h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import n.C1611o;
import n.K;
import n3.AbstractC1650a;
import n3.C1645B;
import n3.C1653d;
import n3.i;
import n3.m;
import n3.y;
import u.o0;
import v.C1800i;
import w0.I;
import x1.P;

/* loaded from: classes.dex */
public final class a implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f387a;

    /* renamed from: b, reason: collision with root package name */
    public int f388b;

    /* renamed from: c, reason: collision with root package name */
    public Object f389c;

    /* renamed from: d, reason: collision with root package name */
    public Object f390d;

    public a(o0 o0Var, int i5) {
        this.f387a = 3;
        this.f390d = new C0275k4();
        this.f389c = o0Var;
        X7.a();
        this.f388b = i5;
    }

    @Override // j4.h
    public void b(f fVar) {
        ((Handler) this.f390d).post(fVar.f10305b);
    }

    @Override // j4.h
    public void c() {
        HandlerThread handlerThread = (HandlerThread) this.f389c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f389c = null;
            this.f390d = null;
        }
    }

    public void d() {
        E e6;
        ImageView imageView = (ImageView) this.f389c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            K.a(drawable);
        }
        if (drawable == null || (e6 = (E) this.f390d) == null) {
            return;
        }
        C1611o.c(drawable, e6, imageView.getDrawableState());
    }

    public C1645B e(boolean z2) {
        i iVar;
        i iVar2;
        if (z2 && (iVar2 = (i) this.f390d) != null) {
            throw iVar2.a();
        }
        C1645B b2 = C1645B.b(this.f388b, (Object[]) this.f389c, this);
        if (!z2 || (iVar = (i) this.f390d) == null) {
            return b2;
        }
        throw iVar.a();
    }

    public String f() {
        StringBuilder sb = new StringBuilder("$");
        int i5 = this.f388b + 1;
        for (int i6 = 0; i6 < i5; i6++) {
            Object obj = ((Object[]) this.f389c)[i6];
            if (obj instanceof o5.d) {
                o5.d dVar = (o5.d) obj;
                if (!l.a(dVar.c(), o5.f.f11450c)) {
                    int i7 = ((int[]) this.f390d)[i6];
                    if (i7 >= 0) {
                        sb.append(".");
                        sb.append(dVar.e(i7));
                    }
                } else if (((int[]) this.f390d)[i6] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f390d)[i6]);
                    sb.append("]");
                }
            } else if (obj != s5.i.f11762a) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String sb2 = sb.toString();
        l.e(sb2, "toString(...)");
        return sb2;
    }

    public int g() {
        int i5 = this.f388b;
        if (225 <= i5 && i5 < 315) {
            return 1;
        }
        if (135 > i5 || i5 >= 225) {
            return (45 > i5 || i5 >= 135) ? 0 : 3;
        }
        return 2;
    }

    public void h(AttributeSet attributeSet, int i5) {
        int resourceId;
        ImageView imageView = (ImageView) this.f389c;
        Context context = imageView.getContext();
        int[] iArr = AbstractC1449a.f9962e;
        J1 h6 = J1.h(context, attributeSet, iArr, i5);
        I.d(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) h6.f9191V, i5);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) h6.f9191V;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC0322s4.b(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                K.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(h6.d(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(K.c(typedArray.getInt(3, -1), null));
            }
            h6.j();
        } catch (Throwable th) {
            h6.j();
            throw th;
        }
    }

    public void i(Object obj, Object obj2) {
        int i5 = (this.f388b + 1) * 2;
        Object[] objArr = (Object[]) this.f389c;
        if (i5 > objArr.length) {
            this.f389c = Arrays.copyOf(objArr, AbstractC1650a.d(objArr.length, i5));
        }
        Q.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.f389c;
        int i6 = this.f388b;
        int i7 = i6 * 2;
        objArr2[i7] = obj;
        objArr2[i7 + 1] = obj2;
        this.f388b = i6 + 1;
    }

    public void j(C1645B c1645b) {
        m entrySet = c1645b.entrySet();
        int i5 = (((y) entrySet).f11386X + this.f388b) * 2;
        Object[] objArr = (Object[]) this.f389c;
        if (i5 > objArr.length) {
            this.f389c = Arrays.copyOf(objArr, AbstractC1650a.d(objArr.length, i5));
        }
        g it = ((y) entrySet).iterator();
        while (true) {
            C1653d c1653d = (C1653d) it;
            if (!c1653d.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) c1653d.next();
            i(entry.getKey(), entry.getValue());
        }
    }

    public void k(String str, C2.d dVar) {
        int i5 = this.f388b + 1;
        Object[] objArr = (Object[]) this.f389c;
        int length = objArr.length;
        int i6 = i5 + i5;
        if (i6 > length) {
            if (i6 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i7 = length + (length >> 1) + 1;
            if (i7 < i6) {
                int highestOneBit = Integer.highestOneBit(i6 - 1);
                i7 = highestOneBit + highestOneBit;
            }
            if (i7 < 0) {
                i7 = Integer.MAX_VALUE;
            }
            this.f389c = Arrays.copyOf(objArr, i7);
        }
        Object[] objArr2 = (Object[]) this.f389c;
        int i8 = this.f388b;
        int i9 = i8 + i8;
        objArr2[i9] = str;
        objArr2[i9 + 1] = dVar;
        this.f388b = i8 + 1;
    }

    public void l(k kVar) {
        Map map = (Map) this.f389c;
        if (map.containsKey("ConnectionlessLifecycleHelper")) {
            StringBuilder sb = new StringBuilder("ConnectionlessLifecycleHelper".length() + 59);
            sb.append("LifecycleCallback with tag ConnectionlessLifecycleHelper already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        map.put("ConnectionlessLifecycleHelper", kVar);
        if (this.f388b > 0) {
            new R2.f(Looper.getMainLooper(), 2).post(new H.k(this, kVar));
        }
    }

    public void m(Bundle bundle) {
        this.f388b = 1;
        this.f390d = bundle;
        for (Map.Entry entry : ((Map) this.f389c).entrySet()) {
            ((k) entry.getValue()).b(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public byte[] n() {
        ((C0275k4) this.f390d).f3953h = false;
        C0275k4 c0275k4 = (C0275k4) this.f390d;
        c0275k4.f3951f = Boolean.FALSE;
        C0525r7 c0525r7 = new C0525r7(c0275k4);
        o0 o0Var = (o0) this.f389c;
        o0Var.f12061a = c0525r7;
        try {
            X7.a();
            X7 x7 = X7.f4623U;
            C5 c52 = new C5(o0Var);
            M m6 = new M();
            m6.f4529S = new HashMap();
            m6.f4530T = new HashMap();
            m6.f4531U = M.f4528V;
            x7.configure(m6);
            HashMap hashMap = new HashMap((HashMap) m6.f4529S);
            HashMap hashMap2 = new HashMap((HashMap) m6.f4530T);
            Y2.K k6 = (Y2.K) m6.f4531U;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                new L(byteArrayOutputStream, hashMap, hashMap2, k6).f(c52);
            } catch (IOException unused) {
            }
            return byteArrayOutputStream.toByteArray();
        } catch (UnsupportedEncodingException e6) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x000c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void o(int r10, int r11, android.content.Intent r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f389c
            java.util.Map r0 = (java.util.Map) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L95
            java.lang.Object r1 = r0.next()
            E2.k r1 = (E2.k) r1
            java.util.concurrent.atomic.AtomicReference r2 = r1.f1356U
            java.lang.Object r2 = r2.get()
            E2.C r2 = (E2.C) r2
            r3 = 1
            r4 = 3
            r5 = 0
            E2.d r6 = r1.f1360Y
            java.util.concurrent.atomic.AtomicReference r7 = r1.f1356U
            if (r10 == r3) goto L55
            r3 = 2
            if (r10 == r3) goto L2d
            goto L87
        L2d:
            android.app.Activity r3 = r1.a()
            int r8 = C2.g.f821a
            C2.f r1 = r1.f1358W
            int r1 = r1.c(r3, r8)
            if (r1 != 0) goto L48
            r7.set(r5)
            R2.f r1 = r6.f1346n
            android.os.Message r2 = r1.obtainMessage(r4)
            r1.sendMessage(r2)
            goto Lc
        L48:
            if (r2 == 0) goto Lc
            C2.b r3 = r2.f1316b
            int r3 = r3.f807T
            r4 = 18
            if (r3 != r4) goto L87
            if (r1 != r4) goto L87
            goto Lc
        L55:
            r1 = -1
            if (r11 != r1) goto L65
            r7.set(r5)
            R2.f r1 = r6.f1346n
            android.os.Message r2 = r1.obtainMessage(r4)
            r1.sendMessage(r2)
            goto Lc
        L65:
            if (r11 != 0) goto L87
            if (r2 == 0) goto Lc
            r1 = 13
            if (r12 == 0) goto L73
            java.lang.String r3 = "<<ResolutionFailureErrorDetail>>"
            int r1 = r12.getIntExtra(r3, r1)
        L73:
            C2.b r3 = new C2.b
            C2.b r4 = r2.f1316b
            java.lang.String r4 = r4.toString()
            r3.<init>(r1, r5, r4)
            r7.set(r5)
            int r1 = r2.f1315a
            r6.h(r3, r1)
            goto Lc
        L87:
            if (r2 == 0) goto Lc
            r7.set(r5)
            C2.b r1 = r2.f1316b
            int r2 = r2.f1315a
            r6.h(r1, r2)
            goto Lc
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B4.a.o(int, int, android.content.Intent):void");
    }

    public void p(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.f389c).entrySet()) {
            Bundle bundle2 = new Bundle();
            C c6 = (C) ((k) entry.getValue()).f1356U.get();
            if (c6 != null) {
                bundle2.putBoolean("resolving_error", true);
                bundle2.putInt("failed_client_id", c6.f1315a);
                C2.b bVar = c6.f1316b;
                bundle2.putInt("failed_status", bVar.f807T);
                bundle2.putParcelable("failed_resolution", bVar.f808U);
            }
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // j4.h
    public void start() {
        HandlerThread handlerThread = new HandlerThread("Sqflite", this.f388b);
        this.f389c = handlerThread;
        handlerThread.start();
        this.f390d = new Handler(((HandlerThread) this.f389c).getLooper());
    }

    public String toString() {
        switch (this.f387a) {
            case 7:
                return f();
            default:
                return super.toString();
        }
    }

    public a(Activity activity, List list) {
        this.f387a = 9;
        l.f(activity, "activity");
        this.f389c = list;
        P p6 = new P(this, activity.getApplicationContext());
        this.f390d = p6;
        p6.enable();
    }

    public a(int i5, byte b2) {
        this.f387a = i5;
        switch (i5) {
            case 1:
                this.f389c = Collections.synchronizedMap(new C1434e(0));
                this.f388b = 0;
                break;
            case 2:
                this.f389c = new Object[8];
                this.f388b = 0;
                break;
            case 7:
                break;
            default:
                Object[] objArr = new Object[5];
                this.f389c = objArr;
                this.f390d = objArr;
                break;
        }
    }

    public a(C1800i c1800i) {
        this.f387a = 8;
        this.f389c = new Object();
        this.f390d = c1800i;
        this.f388b = 0;
    }

    public a(ImageView imageView) {
        this.f387a = 5;
        this.f388b = 0;
        this.f389c = imageView;
    }

    public a(int i5, int i6) {
        this.f387a = i6;
        switch (i6) {
            case 6:
                this.f389c = new Object[i5 * 2];
                this.f388b = 0;
                break;
            default:
                this.f388b = i5;
                break;
        }
    }
}
