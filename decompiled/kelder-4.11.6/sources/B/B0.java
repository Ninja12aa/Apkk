package B;

import C0.C0058o;
import D.C0077e;
import D.C0079f;
import D.InterfaceC0070a0;
import D.InterfaceC0072b0;
import D.RunnableC0092l0;
import F2.C0138n;
import F2.C0141q;
import U2.C0184d;
import V.C0193i;
import V.RunnableC0201q;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import X2.C0240f;
import X2.G4;
import Y2.U7;
import a1.AbstractC0602a;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMuxer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC0691p;
import androidx.recyclerview.widget.RecyclerView;
import c0.C0711D;
import c0.C0719h;
import c0.C0736y;
import c0.InterfaceC0720i;
import c0.InterfaceC0724m;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.internal.measurement.AbstractC0800c7;
import com.google.android.gms.internal.measurement.BinderC0798c5;
import com.google.android.gms.internal.measurement.C0782b;
import com.google.android.gms.internal.measurement.C0818e5;
import com.google.android.gms.internal.measurement.C0828f5;
import com.google.android.gms.internal.measurement.C0838g5;
import com.google.android.gms.internal.measurement.C0952s5;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.L2;
import com.google.android.gms.internal.measurement.Q6;
import com.google.android.gms.internal.measurement.T5;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.C1396q0;
import g3.V0;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import k3.AbstractC1497j;
import k3.InterfaceC1491d;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class B0 implements H.c, InterfaceC1491d, androidx.concurrent.futures.l, InterfaceC0724m, N1.J, InterfaceC0070a0, EncoderConfig, E2.i, V0 {

    /* renamed from: W, reason: collision with root package name */
    public static Boolean f60W;

    /* renamed from: X, reason: collision with root package name */
    public static B0 f61X;

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f62S;

    /* renamed from: T, reason: collision with root package name */
    public Object f63T;

    /* renamed from: U, reason: collision with root package name */
    public Object f64U;

    /* renamed from: V, reason: collision with root package name */
    public Object f65V;

    public /* synthetic */ B0(int i5, boolean z2) {
        this.f62S = i5;
    }

    public static void E(List list, Size size, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z2) {
            list.addAll(arrayList);
        }
    }

    public static void F(List list, Size size, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            Size size2 = (Size) list.get(i5);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z2) {
            list.addAll(arrayList);
        }
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z2) {
        H0.w[] wVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wVarArr = (H0.w[]) editable.getSpans(selectionStart, selectionEnd, H0.w.class)) != null && wVarArr.length > 0) {
                for (H0.w wVar : wVarArr) {
                    int spanStart = editable.getSpanStart(wVar);
                    int spanEnd = editable.getSpanEnd(wVar);
                    if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ArrayList t(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(F.b.f1422a);
        arrayList2.add(F.b.f1424c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                    if (F.b.a(size, (Rational) it2.next(), L.b.f2324c)) {
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static Rational w(int i5, boolean z2) {
        if (i5 == -1) {
            return null;
        }
        if (i5 == 0) {
            return z2 ? F.b.f1422a : F.b.f1423b;
        }
        if (i5 == 1) {
            return z2 ? F.b.f1424c : F.b.f1425d;
        }
        B5.a.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i5);
        return null;
    }

    public static HashMap z(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = t(arrayList).iterator();
        while (it.hasNext()) {
            hashMap.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : hashMap.keySet()) {
                if (F.b.a(size, rational, L.b.f2324c)) {
                    ((List) hashMap.get(rational)).add(size);
                }
            }
        }
        return hashMap;
    }

    public boolean A(CharSequence charSequence, int i5, int i6, H0.v vVar) {
        if ((vVar.f1820c & 3) == 0) {
            H0.d dVar = (H0.d) this.f65V;
            I0.a b2 = vVar.b();
            int a3 = b2.a(8);
            if (a3 != 0) {
                ((ByteBuffer) b2.f2035V).getShort(a3 + b2.f2032S);
            }
            dVar.getClass();
            ThreadLocal threadLocal = H0.d.f1770b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i5 < i6) {
                sb.append(charSequence.charAt(i5));
                i5++;
            }
            boolean hasGlyph = dVar.f1771a.hasGlyph(sb.toString());
            int i7 = vVar.f1820c & 4;
            vVar.f1820c = hasGlyph ? i7 | 2 : i7 | 1;
        }
        return (vVar.f1820c & 3) == 2;
    }

    public Object B(CharSequence charSequence, int i5, int i6, int i7, boolean z2, H0.n nVar) {
        int i8;
        char c6;
        H0.p pVar = new H0.p((H0.s) ((C0058o) this.f64U).f702U);
        int codePointAt = Character.codePointAt(charSequence, i5);
        boolean z6 = true;
        int i9 = 0;
        int i10 = i5;
        loop0: while (true) {
            i8 = i10;
            while (i10 < i6 && i9 < i7 && z6) {
                SparseArray sparseArray = ((H0.s) pVar.f1797f).f1811a;
                H0.s sVar = sparseArray == null ? null : (H0.s) sparseArray.get(codePointAt);
                if (pVar.f1793b == 2) {
                    if (sVar != null) {
                        pVar.f1797f = sVar;
                        pVar.f1795d++;
                    } else {
                        if (codePointAt == 65038) {
                            pVar.a();
                        } else if (codePointAt != 65039) {
                            H0.s sVar2 = (H0.s) pVar.f1797f;
                            if (sVar2.f1812b != null) {
                                if (pVar.f1795d != 1) {
                                    pVar.f1798g = sVar2;
                                    pVar.a();
                                } else if (pVar.b()) {
                                    pVar.f1798g = (H0.s) pVar.f1797f;
                                    pVar.a();
                                } else {
                                    pVar.a();
                                }
                                c6 = 3;
                            } else {
                                pVar.a();
                            }
                        }
                        c6 = 1;
                    }
                    c6 = 2;
                } else if (sVar == null) {
                    pVar.a();
                    c6 = 1;
                } else {
                    pVar.f1793b = 2;
                    pVar.f1797f = sVar;
                    pVar.f1795d = 1;
                    c6 = 2;
                }
                pVar.f1794c = codePointAt;
                if (c6 == 1) {
                    i10 = Character.charCount(Character.codePointAt(charSequence, i8)) + i8;
                    if (i10 < i6) {
                        codePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (c6 == 2) {
                    int charCount = Character.charCount(codePointAt) + i10;
                    if (charCount < i6) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i10 = charCount;
                } else if (c6 == 3) {
                    if (z2 || !A(charSequence, i8, i10, ((H0.s) pVar.f1798g).f1812b)) {
                        z6 = nVar.f(charSequence, i8, i10, ((H0.s) pVar.f1798g).f1812b);
                        i9++;
                    }
                }
            }
        }
        if (pVar.f1793b == 2 && ((H0.s) pVar.f1797f).f1812b != null && ((pVar.f1795d > 1 || pVar.b()) && i9 < i7 && z6 && (z2 || !A(charSequence, i8, i10, ((H0.s) pVar.f1797f).f1812b)))) {
            nVar.f(charSequence, i8, i10, ((H0.s) pVar.f1797f).f1812b);
        }
        return nVar.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        r4 = r3.f6550T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r4 >= r6.length) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        r6[r4] = r2;
        r3.f6550T = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void C(java.util.ArrayList r8) {
        /*
            r7 = this;
            int r0 = r8.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L42
            java.lang.Object r2 = r8.get(r1)
            a1.a r2 = (a1.AbstractC0602a) r2
            r2.getClass()
            java.lang.Object r3 = r7.f63T
            c4.a r3 = (c4.a) r3
            r3.getClass()
            java.lang.String r4 = "instance"
            kotlin.jvm.internal.l.f(r2, r4)
            int r4 = r3.f6550T
            r5 = 0
        L1f:
            java.lang.Object r6 = r3.f6551U
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            if (r5 >= r4) goto L34
            r6 = r6[r5]
            if (r6 == r2) goto L2c
            int r5 = r5 + 1
            goto L1f
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Already in the pool!"
            r8.<init>(r0)
            throw r8
        L34:
            int r4 = r3.f6550T
            int r5 = r6.length
            if (r4 >= r5) goto L3f
            r6[r4] = r2
            int r4 = r4 + 1
            r3.f6550T = r4
        L3f:
            int r1 = r1 + 1
            goto L5
        L42:
            r8.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.C(java.util.ArrayList):void");
    }

    public void D() {
        ((M.f) this.f63T).e();
        AbstractC0294o.c(new A.b(15, this));
    }

    public M.q G(M.c cVar) {
        M.n nVar;
        int i5 = 0;
        AbstractC0294o.a();
        this.f65V = new M.q();
        Iterator it = cVar.f2379b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            nVar = cVar.f2378a;
            if (!hasNext) {
                break;
            }
            O.b bVar = (O.b) it.next();
            M.q qVar = (M.q) this.f65V;
            Rect rect = bVar.f2774d;
            Matrix matrix = new Matrix(nVar.f2430b);
            RectF rectF = new RectF(rect);
            RectF rectF2 = F.s.f1472a;
            float f6 = 0;
            Size size = bVar.f2775e;
            RectF rectF3 = new RectF(f6, f6, size.getWidth(), size.getHeight());
            int i6 = bVar.f2776f;
            boolean z2 = bVar.f2777g;
            matrix.postConcat(F.s.a(rectF, rectF3, i6, z2));
            v0.e.a(F.s.d(F.s.g(F.s.e(rect), i6), size));
            Rect rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
            C.l a3 = nVar.f2435g.a();
            a3.f430T = size;
            qVar.put(bVar, new M.n(bVar.f2772b, bVar.f2773c, a3.c(), matrix, false, rect2, nVar.f2437i - i6, -1, nVar.f2433e != z2));
        }
        E0 d4 = nVar.d((D.F) this.f64U, true);
        M.f fVar = (M.f) this.f63T;
        if (fVar.f2391W.get()) {
            d4.d();
        } else {
            fVar.b(new RunnableC0008c(22, fVar, d4), new y0(d4, 1));
        }
        for (Map.Entry entry : ((M.q) this.f65V).entrySet()) {
            f(nVar, entry);
            ((M.n) entry.getValue()).a(new RunnableC0092l0(this, nVar, entry, 4));
        }
        nVar.f2442o.add(new M.p(i5, (M.q) this.f65V));
        return (M.q) this.f65V;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0247  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.gms.internal.measurement.L6 H() {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.H():com.google.android.gms.internal.measurement.L6");
    }

    public File I() {
        String str = (String) ((m3.j) this.f64U).get();
        String str2 = (String) ((m3.j) this.f65V).get();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(".pb");
        return new File(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J(com.google.android.gms.internal.measurement.U r10, n3.C1646C r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.J(com.google.android.gms.internal.measurement.U, n3.C, java.lang.String):void");
    }

    public synchronized void K(int i5, int i6, long j, long j6) {
        ((C1396q0) this.f63T).f9718c0.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.f65V;
        if (atomicLong.get() != -1 && elapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        ((H2.e) this.f64U).e(new C0141q(Arrays.asList(new C0138n(36301, i5, 0, j, j6, null, null, 0, i6)), 0)).n(new U7(this, elapsedRealtime, 2));
    }

    public boolean L() {
        Q6 q6 = ((C0952s5) this.f63T).f7556g;
        com.google.android.gms.internal.measurement.K k6 = com.google.android.gms.internal.measurement.K.FILE;
        T5 c6 = q6.c();
        return c6.v() && ((AbstractCollection) c6.A()).contains(k6);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    @Override // g3.V0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r9, java.io.IOException r10, byte[] r11) {
        /*
            r8 = this;
            java.lang.Object r11 = r8.f63T
            g3.T0 r11 = (g3.T0) r11
            r11.C()
            java.lang.Object r0 = r8.f65V
            g3.D1 r0 = (g3.D1) r0
            r1 = 200(0xc8, float:2.8E-43)
            if (r9 == r1) goto L18
            r1 = 204(0xcc, float:2.86E-43)
            if (r9 == r1) goto L18
            r1 = 304(0x130, float:4.26E-43)
            if (r9 != r1) goto L33
            r9 = r1
        L18:
            if (r10 != 0) goto L33
            java.lang.Object r9 = r11.f2277S
            g3.q0 r9 = (g3.C1396q0) r9
            g3.X r9 = r9.f9713X
            g3.C1396q0.i(r9)
            g3.V r9 = r9.f9403f0
            long r1 = r0.f9045S
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = "[sgtm] Upload succeeded for row_id"
            r9.b(r10, r1)
            g3.Z0 r9 = g3.Z0.SUCCESS
            goto L6f
        L33:
            java.lang.Object r1 = r11.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            g3.X r1 = r1.f9713X
            g3.C1396q0.i(r1)
            g3.V r1 = r1.f9398a0
            long r2 = r0.f9045S
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            java.lang.String r4 = "[sgtm] Upload failed for row_id. response, exception"
            r1.d(r4, r2, r3, r10)
            g3.F r10 = g3.G.f9156u
            r1 = 0
            java.lang.Object r10 = r10.a(r1)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r1 = ","
            java.lang.String[] r10 = r10.split(r1)
            java.util.List r10 = java.util.Arrays.asList(r10)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            boolean r9 = r10.contains(r9)
            if (r9 == 0) goto L6d
            g3.Z0 r9 = g3.Z0.BACKOFF
            goto L6f
        L6d:
            g3.Z0 r9 = g3.Z0.FAILURE
        L6f:
            java.lang.Object r10 = r8.f64U
            java.util.concurrent.atomic.AtomicReference r10 = (java.util.concurrent.atomic.AtomicReference) r10
            java.lang.Object r1 = r11.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            g3.o1 r1 = r1.m()
            g3.d r2 = new g3.d
            long r4 = r0.f9045S
            int r3 = r9.f9415S
            long r6 = r0.f9050X
            r2.<init>(r3, r4, r6)
            r1.C()
            r1.D()
            r0 = 1
            g3.V1 r0 = r1.S(r0)
            B2.k r3 = new B2.k
            r6 = 11
            r3.<init>(r1, r0, r2, r6)
            r1.Q(r3)
            java.lang.Object r11 = r11.f2277S
            g3.q0 r11 = (g3.C1396q0) r11
            g3.X r11 = r11.f9713X
            g3.C1396q0.i(r11)
            g3.V r11 = r11.f9403f0
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.String r1 = "[sgtm] Updated status for row_id"
            r11.c(r0, r1, r9)
            monitor-enter(r10)
            r10.set(r9)     // Catch: java.lang.Throwable -> Lb8
            r10.notifyAll()     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb8
            return
        Lb8:
            r0 = move-exception
            r9 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb8
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.a(int, java.io.IOException, byte[]):void");
    }

    @Override // D.InterfaceC0070a0
    public InterfaceC0072b0 b(int i5) {
        switch (this.f62S) {
            case 12:
                return o(i5);
            case 13:
                return p(i5);
            default:
                return r(i5);
        }
    }

    @Override // N1.J
    public void c(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.f63T;
        V1.k kVar = (V1.k) this.f64U;
        if (jSONObject != null) {
            try {
                string = jSONObject.getString(ViewHierarchyConstants.ID_KEY);
            } catch (JSONException e6) {
                V1.p d4 = kVar.d();
                V1.n nVar = kVar.d().f3500Y;
                String message = e6.getMessage();
                ArrayList arrayList = new ArrayList();
                arrayList.add("Caught exception");
                if (message != null) {
                    arrayList.add(message);
                }
                d4.c(new V1.o(nVar, 3, null, TextUtils.join(": ", arrayList), null));
                return;
            }
        } else {
            string = null;
        }
        bundle.putString("com.facebook.platform.extra.USER_ID", string);
        kVar.l((V1.n) this.f65V, bundle);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.f62S) {
            case 20:
                B0 b02 = new B0(((C0782b) this.f63T).clone());
                Iterator it = ((ArrayList) this.f65V).iterator();
                while (it.hasNext()) {
                    ((ArrayList) b02.f65V).add(((C0782b) it.next()).clone());
                }
                return b02;
            default:
                return super.clone();
        }
    }

    @Override // N1.J
    public void d(H1.q qVar) {
        V1.k kVar = (V1.k) this.f64U;
        V1.p d4 = kVar.d();
        V1.n nVar = kVar.d().f3500Y;
        String message = qVar != null ? qVar.getMessage() : null;
        ArrayList arrayList = new ArrayList();
        arrayList.add("Caught exception");
        if (message != null) {
            arrayList.add(message);
        }
        d4.c(new V1.o(nVar, 3, null, TextUtils.join(": ", arrayList), null));
    }

    @Override // D.InterfaceC0070a0
    public boolean e(int i5) {
        switch (this.f62S) {
            case 12:
                if (((B0) this.f63T).e(i5) && o(i5) != null) {
                }
                break;
            case 13:
                if (((InterfaceC0070a0) this.f63T).e(i5) && p(i5) != null) {
                }
                break;
            default:
                if (((InterfaceC0070a0) this.f63T).e(i5) && r(i5) != null) {
                }
                break;
        }
        return false;
    }

    public void f(M.n nVar, Map.Entry entry) {
        M.n nVar2 = (M.n) entry.getValue();
        C0023k c0023k = null;
        C0023k c0023k2 = new C0023k(nVar.f2435g.f1131a, ((O.b) entry.getKey()).f2774d, nVar.f2431c ? (D.F) this.f64U : null, ((O.b) entry.getKey()).f2776f, ((O.b) entry.getKey()).f2777g);
        int i5 = ((O.b) entry.getKey()).f2773c;
        nVar2.getClass();
        AbstractC0294o.a();
        nVar2.b();
        v0.e.g(!nVar2.j, "Consumer can only be linked once.");
        nVar2.j = true;
        M.m mVar = nVar2.f2439l;
        H.l.a(H.l.j(mVar.c(), new M.l(nVar2, mVar, i5, c0023k2, c0023k), AbstractC0329u.d()), new C0009c0(25, this, nVar2, false), AbstractC0329u.d());
    }

    @Override // c0.InterfaceC0724m
    public void g(J j) {
        ((V.E) this.f65V).f3225E = j;
    }

    @Override // c0.InterfaceC0724m
    public void h(InterfaceC0720i interfaceC0720i) {
        boolean z2;
        V.E e6 = (V.E) this.f65V;
        MediaMuxer mediaMuxer = e6.f3221A;
        C0193i c0193i = (C0193i) this.f63T;
        if (mediaMuxer != null) {
            try {
                e6.M(interfaceC0720i, c0193i);
                interfaceC0720i.close();
                return;
            } catch (Throwable th) {
                try {
                    interfaceC0720i.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (e6.f3265p) {
            B5.a.b("Recorder", "Drop video data since recording is stopping.");
            interfaceC0720i.close();
            return;
        }
        InterfaceC0720i interfaceC0720i2 = e6.f3238R;
        if (interfaceC0720i2 != null) {
            interfaceC0720i2.close();
            e6.f3238R = null;
            z2 = true;
        } else {
            z2 = false;
        }
        if (!interfaceC0720i.s()) {
            if (z2) {
                B5.a.b("Recorder", "Dropped cached keyframe since we have new video data and have not yet received audio data.");
            }
            B5.a.b("Recorder", "Dropped video data since muxer has not yet started and data is not a keyframe.");
            C0736y c0736y = e6.f3224D;
            c0736y.f6502h.execute(new RunnableC0201q(c0736y, 5));
            interfaceC0720i.close();
            return;
        }
        e6.f3238R = interfaceC0720i;
        if (!e6.n() || !e6.f3239S.c()) {
            B5.a.b("Recorder", "Received video keyframe. Starting muxer...");
            e6.E(c0193i);
        } else if (z2) {
            B5.a.b("Recorder", "Replaced cached video keyframe with newer keyframe.");
        } else {
            B5.a.b("Recorder", "Cached video keyframe while we wait for first audio sample before starting muxer.");
        }
    }

    public int j(int i5, int i6) {
        ArrayList arrayList = (ArrayList) this.f65V;
        int size = arrayList.size();
        while (i6 < size) {
            ((AbstractC0602a) arrayList.get(i6)).getClass();
            i6++;
        }
        return i5;
    }

    @Override // c0.InterfaceC0724m
    public void k() {
        ((androidx.concurrent.futures.k) this.f64U).b(null);
    }

    public androidx.lifecycle.Y l(Class cls, String key) {
        androidx.lifecycle.Y viewModel;
        kotlin.jvm.internal.l.f(key, "key");
        androidx.lifecycle.d0 d0Var = (androidx.lifecycle.d0) this.f63T;
        d0Var.getClass();
        LinkedHashMap linkedHashMap = d0Var.f6176a;
        androidx.lifecycle.Y y6 = (androidx.lifecycle.Y) linkedHashMap.get(key);
        boolean isInstance = cls.isInstance(y6);
        androidx.lifecycle.b0 b0Var = (androidx.lifecycle.b0) this.f64U;
        if (!isInstance) {
            P0.c cVar = new P0.c((P0.b) this.f65V);
            cVar.f2839a.put(androidx.lifecycle.Z.f6165b, key);
            try {
                viewModel = b0Var.b(cls, cVar);
            } catch (AbstractMethodError unused) {
                viewModel = b0Var.a(cls);
            }
            kotlin.jvm.internal.l.f(viewModel, "viewModel");
            androidx.lifecycle.Y y7 = (androidx.lifecycle.Y) linkedHashMap.put(key, viewModel);
            if (y7 != null) {
                y7.b();
            }
            return viewModel;
        }
        androidx.lifecycle.W w3 = b0Var instanceof androidx.lifecycle.W ? (androidx.lifecycle.W) b0Var : null;
        if (w3 != null) {
            kotlin.jvm.internal.l.c(y6);
            AbstractC0691p abstractC0691p = w3.f6157d;
            if (abstractC0691p != null) {
                b1.e eVar = w3.f6158e;
                kotlin.jvm.internal.l.c(eVar);
                androidx.lifecycle.T.a(y6, eVar, abstractC0691p);
            }
        }
        kotlin.jvm.internal.l.d(y6, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return y6;
    }

    @Override // c0.InterfaceC0724m
    public void m(C0719h c0719h) {
        ((androidx.concurrent.futures.k) this.f64U).d(c0719h);
    }

    public void n(c3.s sVar) {
        try {
            d3.h hVar = (d3.h) this.f64U;
            c3.u uVar = new c3.u(this, sVar);
            Parcel K5 = hVar.K();
            V2.r.d(K5, uVar);
            hVar.M(K5, 9);
        } catch (RemoteException e6) {
            throw new e3.x(e6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0136  */
    /* JADX WARN: Type inference failed for: r5v10, types: [D.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public D.InterfaceC0072b0 o(int r32) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.o(int):D.b0");
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        B2.c cVar = (B2.c) this.f63T;
        String str = (String) this.f65V;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f64U;
        synchronized (cVar.f328a) {
            cVar.f328a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // H.c
    public void onSuccess(Object obj) {
        H.l.g((ListenableFuture) this.f63T, (androidx.concurrent.futures.k) this.f64U);
    }

    public InterfaceC0072b0 p(int i5) {
        HashMap hashMap = (HashMap) this.f65V;
        if (hashMap.containsKey(Integer.valueOf(i5))) {
            return (InterfaceC0072b0) hashMap.get(Integer.valueOf(i5));
        }
        InterfaceC0070a0 interfaceC0070a0 = (InterfaceC0070a0) this.f63T;
        C0077e c0077e = null;
        if (interfaceC0070a0.e(i5)) {
            InterfaceC0072b0 b2 = interfaceC0070a0.b(i5);
            if (b2 != null) {
                ArrayList arrayList = new ArrayList();
                for (C0079f c0079f : b2.c()) {
                    if (d0.b.a(c0079f, (E) this.f64U)) {
                        arrayList.add(c0079f);
                    }
                }
                if (!arrayList.isEmpty()) {
                    c0077e = C0077e.e(b2.d(), b2.a(), b2.b(), arrayList);
                }
            }
            hashMap.put(Integer.valueOf(i5), c0077e);
        }
        return c0077e;
    }

    @Override // H.c
    public void q(Throwable th) {
        boolean z2 = th instanceof CancellationException;
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f64U;
        if (z2) {
            v0.e.g(kVar.d(new C0(AbstractC0020i.m(new StringBuilder(), (String) this.f65V, " cancelled."), th)), null);
        } else {
            kVar.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r4 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public D.InterfaceC0072b0 r(int r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.Object r2 = r0.f65V
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r3 = r2.containsKey(r3)
            if (r3 == 0) goto L1d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r2.get(r1)
            D.b0 r1 = (D.InterfaceC0072b0) r1
            return r1
        L1d:
            java.lang.Object r3 = r0.f63T
            D.a0 r3 = (D.InterfaceC0070a0) r3
            boolean r4 = r3.e(r1)
            if (r4 == 0) goto Ld0
            D.b0 r3 = r3.b(r1)
            java.util.Objects.requireNonNull(r3)
            java.lang.Object r4 = r0.f64U
            B.D r4 = (B.D) r4
            java.lang.Class<androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk> r6 = androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk.class
            java.util.ArrayList r4 = r4.d(r6)
            java.util.Iterator r4 = r4.iterator()
        L3c:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L53
            java.lang.Object r6 = r4.next()
            androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk r6 = (androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk) r6
            if (r6 == 0) goto L3c
            r4 = 4
            if (r1 == r4) goto L69
            r4 = 5
            if (r1 == r4) goto L5f
            r4 = 6
            if (r1 == r4) goto L55
        L53:
            r4 = 0
            goto L72
        L55:
            android.util.Size r4 = new android.util.Size
            r6 = 1440(0x5a0, float:2.018E-42)
            r7 = 1080(0x438, float:1.513E-42)
            r4.<init>(r6, r7)
            goto L72
        L5f:
            android.util.Size r4 = new android.util.Size
            r6 = 960(0x3c0, float:1.345E-42)
            r7 = 720(0x2d0, float:1.009E-42)
            r4.<init>(r6, r7)
            goto L72
        L69:
            android.util.Size r4 = new android.util.Size
            r6 = 640(0x280, float:8.97E-43)
            r7 = 480(0x1e0, float:6.73E-43)
            r4.<init>(r6, r7)
        L72:
            if (r4 != 0) goto L76
            r5 = r3
            goto Ld1
        L76:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r7 = r3.c()
            java.util.Iterator r7 = r7.iterator()
        L83:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb8
            java.lang.Object r8 = r7.next()
            D.f r8 = (D.C0079f) r8
            int r10 = r8.f1090a
            int r14 = r4.getWidth()
            int r15 = r4.getHeight()
            D.f r9 = new D.f
            int r11 = r8.f1098i
            int r12 = r8.j
            r18 = r11
            java.lang.String r11 = r8.f1091b
            r19 = r12
            int r12 = r8.f1092c
            int r13 = r8.f1093d
            int r5 = r8.f1096g
            int r8 = r8.f1097h
            r16 = r5
            r17 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r6.add(r9)
            goto L83
        Lb8:
            boolean r4 = r6.isEmpty()
            if (r4 == 0) goto Lbf
            goto Ld0
        Lbf:
            int r4 = r3.d()
            int r5 = r3.a()
            java.util.List r3 = r3.b()
            D.e r5 = D.C0077e.e(r4, r5, r3, r6)
            goto Ld1
        Ld0:
            r5 = 0
        Ld1:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.put(r1, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.r(int):D.b0");
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(Class cls, ObjectEncoder objectEncoder) {
        ((HashMap) this.f63T).put(cls, objectEncoder);
        ((HashMap) this.f64U).remove(cls);
        return this;
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        kVar.a(new A3.a(5, this), AbstractC0329u.a());
        ((G.d) this.f65V).f1669S.set(kVar);
        return "HandlerScheduledFuture-" + ((Callable) this.f64U).toString();
    }

    public String toString() {
        switch (this.f62S) {
            case 17:
                return ((U7) this.f64U).toString() + ", hidden list:" + ((ArrayList) this.f65V).size();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ce, code lost:
    
        if (L.b.a(r3) < (r5.getHeight() * r5.getWidth())) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList u(D.a1 r14) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.B0.u(D.a1):java.util.ArrayList");
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        C0828f5 c0828f5 = (C0828f5) ((C0838g5) obj).n();
        BinderC0798c5 binderC0798c5 = new BinderC0798c5((C0818e5) this.f63T, (C2.k) this.f64U);
        Parcel K5 = c0828f5.K();
        K5.writeString((String) this.f65V);
        L2.c(K5, binderC0798c5);
        c0828f5.M(K5, 28);
    }

    public View x(int i5) {
        return ((RecyclerView) ((C0184d) this.f63T).f3142T).getChildAt(i5);
    }

    public int y() {
        return ((RecyclerView) ((C0184d) this.f63T).f3142T).getChildCount();
    }

    public /* synthetic */ B0(Object obj, Object obj2, Object obj3, int i5) {
        this.f62S = i5;
        this.f63T = obj;
        this.f64U = obj2;
        this.f65V = obj3;
    }

    public /* synthetic */ B0(Object obj, String str, Object obj2, int i5) {
        this.f62S = i5;
        this.f63T = obj;
        this.f65V = str;
        this.f64U = obj2;
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(Class cls, ValueEncoder valueEncoder) {
        ((HashMap) this.f64U).put(cls, valueEncoder);
        ((HashMap) this.f63T).remove(cls);
        return this;
    }

    public B0(int i5) {
        this.f62S = i5;
        switch (i5) {
            case 20:
                this.f63T = new C0782b(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 0L, null);
                this.f64U = new C0782b(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 0L, null);
                this.f65V = new ArrayList();
                break;
            case 24:
                this.f63T = new AtomicBoolean(false);
                new ConcurrentHashMap();
                this.f64U = new ConcurrentHashMap();
                new ConcurrentHashMap();
                this.f65V = new ConcurrentHashMap();
                break;
            default:
                this.f63T = new HashMap();
                this.f64U = new HashMap();
                this.f65V = C0240f.f3808c;
                break;
        }
    }

    public B0(Context context, C1396q0 c1396q0) {
        this.f62S = 28;
        this.f65V = new AtomicLong(-1L);
        this.f64U = new H2.e(context, null, H2.e.f2011l, new F2.r("measurement:api"), D2.f.f1197c);
        this.f63T = c1396q0;
    }

    public B0(c3.p pVar, d3.h hVar) {
        this.f62S = 19;
        this.f64U = hVar;
        F2.C.h(pVar);
        this.f63T = pVar;
    }

    public B0(com.google.android.gms.internal.measurement.U u3, String str) {
        this.f62S = 23;
        this.f63T = p3.d.f11517c;
        this.f64U = G4.a(new G2(4, this, u3));
        this.f65V = G4.a(new G2(3, this, str));
    }

    public B0(C0952s5 c0952s5, String str) {
        this.f62S = 25;
        this.f63T = c0952s5;
        this.f65V = str;
        Pattern pattern = AbstractC0800c7.f7279a;
        u.o0 o0Var = new u.o0(c0952s5.f7551b);
        o0Var.k("phenotype");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4);
        sb.append("/");
        sb.append(str);
        sb.append(".pb");
        o0Var.l(sb.toString());
        this.f64U = o0Var.m();
    }

    public B0(C0782b c0782b) {
        this.f62S = 20;
        this.f63T = c0782b;
        this.f64U = c0782b.clone();
        this.f65V = new ArrayList();
    }

    public B0(androidx.lifecycle.d0 store, androidx.lifecycle.b0 b0Var, P0.b defaultCreationExtras) {
        this.f62S = 18;
        kotlin.jvm.internal.l.f(store, "store");
        kotlin.jvm.internal.l.f(defaultCreationExtras, "defaultCreationExtras");
        this.f63T = store;
        this.f64U = b0Var;
        this.f65V = defaultCreationExtras;
    }

    public B0(InterfaceC0070a0 interfaceC0070a0, E e6) {
        this.f62S = 13;
        this.f65V = new HashMap();
        this.f63T = interfaceC0070a0;
        this.f64U = e6;
    }

    public B0(C0184d c0184d) {
        this.f62S = 17;
        this.f63T = c0184d;
        this.f64U = new U7();
        this.f65V = new ArrayList();
    }

    public B0(InterfaceC0070a0 interfaceC0070a0, D d4) {
        this.f62S = 26;
        this.f65V = new HashMap();
        this.f63T = interfaceC0070a0;
        this.f64U = d4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public B0(androidx.lifecycle.d0 store, androidx.lifecycle.b0 b0Var) {
        this(store, b0Var, P0.a.f2838b);
        this.f62S = 18;
        kotlin.jvm.internal.l.f(store, "store");
    }

    public B0(L3.a aVar) {
        this.f62S = 16;
        this.f63T = new c4.a(30, 7);
        this.f64U = new ArrayList();
        this.f65V = new ArrayList();
        new K3.b(this);
    }

    public B0(D.D d4, Size size) {
        Rational rational;
        this.f62S = 6;
        this.f63T = d4;
        d4.b();
        d4.c();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List k6 = d4.k(256);
            if (k6.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(k6, new F.f(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.f64U = rational;
        this.f65V = new I.k(d4, rational);
    }

    public B0(B0 b02) {
        this.f62S = 12;
        Z z2 = C0711D.f6403U;
        this.f65V = new HashMap();
        this.f63T = b02;
        this.f64U = z2;
    }

    public B0(D.F f6, M.f fVar) {
        this.f62S = 8;
        this.f64U = f6;
        this.f63T = fVar;
    }

    public B0(C0058o c0058o, I3.a aVar, H0.d dVar, Set set) {
        this.f62S = 5;
        this.f63T = aVar;
        this.f64U = c0058o;
        this.f65V = dVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            B(str, 0, str.length(), 1, true, new H0.o(str, 0));
        }
    }

    public B0(G.d dVar, Handler handler, Callable callable) {
        this.f62S = 4;
        this.f65V = dVar;
        this.f63T = handler;
        this.f64U = callable;
    }

    public B0(V.E e6, androidx.concurrent.futures.k kVar, C0193i c0193i) {
        this.f62S = 9;
        this.f65V = e6;
        this.f64U = kVar;
        this.f63T = c0193i;
    }
}
