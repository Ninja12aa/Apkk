package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Process;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.InterfaceC1489b;
import o3.AbstractC1664b;
import o3.AbstractC1665c;
import o3.C1663a;
import o3.C1666d;
import o3.C1667e;
import r3.C1696A;
import r3.InterfaceC1720y;
import r3.InterfaceC1721z;

/* loaded from: classes.dex */
public final class G2 implements InterfaceC1489b, E2.i, m3.j, X6, InterfaceC1720y {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6843S;

    /* renamed from: T, reason: collision with root package name */
    public Object f6844T;

    /* renamed from: U, reason: collision with root package name */
    public Object f6845U;

    public /* synthetic */ G2(int i5, Object obj, Object obj2) {
        this.f6843S = i5;
        this.f6844T = obj;
        this.f6845U = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.X6
    public Object a(W6 w6) {
        AtomicLong atomicLong = AbstractC0900m7.f7454a;
        int myPid = Process.myPid();
        long id = Thread.currentThread().getId();
        long currentTimeMillis = System.currentTimeMillis();
        long andIncrement = AbstractC0900m7.f7454a.getAndIncrement();
        int length = String.valueOf(myPid).length();
        int length2 = String.valueOf(id).length();
        StringBuilder sb = new StringBuilder(length + 15 + length2 + 1 + String.valueOf(currentTimeMillis).length() + 1 + String.valueOf(andIncrement).length());
        sb.append(".mobstore_tmp-");
        sb.append(myPid);
        sb.append("-");
        sb.append(id);
        sb.append("-");
        sb.append(currentTimeMillis);
        sb.append("-");
        sb.append(andIncrement);
        String sb2 = sb.toString();
        Uri uri = w6.f7179d;
        Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(sb2)).build();
        InterfaceC0910n7 interfaceC0910n7 = w6.f7176a;
        ArrayList a3 = w6.a(interfaceC0910n7.c(build));
        G2[] g2Arr = (G2[]) this.f6845U;
        if (g2Arr != null) {
            g2Arr[0].d(a3);
        }
        try {
            OutputStream outputStream = (OutputStream) a3.get(0);
            try {
                ((M) this.f6844T).b(outputStream);
                G2[] g2Arr2 = (G2[]) this.f6845U;
                if (g2Arr2 != null) {
                    G2 g2 = g2Arr2[0];
                    if (((C0850h7) g2.f6845U) == null) {
                        throw new P4.c("Cannot sync underlying stream");
                    }
                    ((OutputStream) g2.f6844T).flush();
                    ((C0850h7) g2.f6845U).f7362S.getFD().sync();
                }
                outputStream.close();
                interfaceC0910n7.e(build, uri);
                return null;
            } finally {
            }
        } catch (Exception e6) {
            try {
                interfaceC0910n7.d(build);
            } catch (FileNotFoundException unused) {
            }
            if (e6 instanceof IOException) {
                throw ((IOException) e6);
            }
            throw new IOException(e6);
        }
    }

    public AbstractC0859i6 b(int i5, String str, boolean z2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f6844T;
        AbstractC0859i6 abstractC0859i6 = (AbstractC0859i6) atomicReferenceArray.get(i5);
        if (abstractC0859i6 != null) {
            return abstractC0859i6;
        }
        C0819e6 d4 = ((P2) this.f6845U).d(str, z2);
        while (!atomicReferenceArray.compareAndSet(i5, null, d4)) {
            if (atomicReferenceArray.get(i5) != null) {
                AbstractC0859i6 abstractC0859i62 = (AbstractC0859i6) atomicReferenceArray.get(i5);
                abstractC0859i62.getClass();
                return abstractC0859i62;
            }
        }
        return d4;
    }

    public void c(F2 f22) {
        Iterator it = f22.f6824a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.f6844T).put(Integer.valueOf(((J2) it.next()).f6977S).toString(), f22);
        }
    }

    @Override // r3.InterfaceC1720y
    public ListenableFuture call() {
        switch (this.f6843S) {
            case 8:
                C0937q7 c0937q7 = (C0937q7) this.f6845U;
                String valueOf = String.valueOf(c0937q7.f7517a);
                C0833g0 c0833g0 = c0937q7.f7524h;
                String concat = "Initialize ".concat(valueOf);
                c0833g0.getClass();
                P7 d4 = C0833g0.d(concat);
                try {
                    synchronized (c0937q7.f7523g) {
                        try {
                            if (((List) this.f6844T) == null) {
                                this.f6844T = c0937q7.f7525i;
                                c0937q7.f7525i = Collections.EMPTY_LIST;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ArrayList arrayList = new ArrayList(((List) this.f6844T).size());
                    C0990w7 c0990w7 = new C0990w7((C0937q7) this.f6845U);
                    Iterator it = ((List) this.f6844T).iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(((InterfaceC1721z) it.next()).apply(c0990w7));
                        } catch (Exception e6) {
                            arrayList.add(r3.K.c(e6));
                        }
                    }
                    n3.h p6 = n3.h.p(arrayList);
                    CallableC0772a callableC0772a = new CallableC0772a(2, this);
                    r3.B b2 = new r3.B(p6, true);
                    b2.f11608f0 = new C1696A(b2, callableC0772a);
                    b2.s();
                    d4.a(b2);
                    d4.close();
                    return b2;
                } catch (Throwable th2) {
                    try {
                        d4.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            default:
                W7 w7 = (W7) this.f6844T;
                V7 c6 = I7.c();
                W7 b4 = I7.b(c6, w7);
                try {
                    ListenableFuture call = ((InterfaceC1720y) this.f6845U).call();
                    I7.b(c6, b4);
                    kotlin.jvm.internal.l.e(call, "wrapInTrace(...)");
                    return call;
                } finally {
                }
        }
    }

    public void d(ArrayList arrayList) {
        OutputStream outputStream = (OutputStream) Y2.U.a(arrayList);
        if (outputStream instanceof C0850h7) {
            this.f6845U = (C0850h7) outputStream;
            this.f6844T = (OutputStream) arrayList.get(0);
        }
    }

    public A2 e(G3 g32, A2 a22) {
        AbstractC0801c8.o(g32);
        if (!(a22 instanceof B2)) {
            return a22;
        }
        B2 b2 = (B2) a22;
        ArrayList arrayList = b2.f6750T;
        HashMap hashMap = (HashMap) this.f6844T;
        String str = b2.f6749S;
        return (hashMap.containsKey(str) ? (F2) hashMap.get(str) : (F2) this.f6845U).a(str, g32, arrayList);
    }

    public AbstractC0859i6 f(long j, String str, int i5) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f6844T;
        AbstractC0859i6 abstractC0859i6 = (AbstractC0859i6) atomicReferenceArray.get(i5);
        if (abstractC0859i6 != null) {
            return abstractC0859i6;
        }
        C0839g6 c0839g6 = new C0839g6(str, (C2.k) ((P2) this.f6845U).f7075T, j);
        while (!atomicReferenceArray.compareAndSet(i5, null, c0839g6)) {
            if (atomicReferenceArray.get(i5) != null) {
                AbstractC0859i6 abstractC0859i62 = (AbstractC0859i6) atomicReferenceArray.get(i5);
                abstractC0859i62.getClass();
                return abstractC0859i62;
            }
        }
        return c0839g6;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        boolean z2 = abstractC1497j.h() instanceof D2.n;
        B5 b52 = (B5) this.f6845U;
        C0818e5 c0818e5 = (C0818e5) this.f6844T;
        if (z2) {
            return c0818e5.e(b52.t());
        }
        if (!(abstractC1497j.h() instanceof D2.d)) {
            return abstractC1497j;
        }
        D2.d dVar = (D2.d) abstractC1497j.h();
        dVar.getClass();
        return dVar.f1196S.f6718S == 29514 ? c0818e5.e(b52.t()) : abstractC1497j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // m3.j
    public Object get() {
        long j;
        char c6;
        long j6;
        long j7;
        char c7;
        long j8;
        char c8;
        long j9;
        char c9;
        long j10;
        long j11;
        char c10;
        char c11;
        switch (this.f6843S) {
            case 3:
                B.B0 b02 = (B.B0) this.f6844T;
                b02.getClass();
                int i5 = AbstractC1665c.f11423a;
                int i6 = C1667e.f11430S;
                C1666d c12 = new C1666d().c(((String) this.f6845U).getBytes());
                ByteBuffer byteBuffer = c12.f11424a;
                byteBuffer.put((byte) 0);
                if (byteBuffer.remaining() < 8) {
                    c12.a();
                }
                C1666d c13 = c12.c(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING.getBytes());
                c13.a();
                ByteBuffer byteBuffer2 = c13.f11424a;
                byteBuffer2.flip();
                if (byteBuffer2.remaining() > 0) {
                    c13.f11429f = byteBuffer2.remaining() + c13.f11429f;
                    long j12 = 0;
                    switch (byteBuffer2.remaining()) {
                        case 1:
                            j = 0;
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 2:
                            c6 = '\b';
                            j6 = 0;
                            j = j6 ^ ((byteBuffer2.get(1) & 255) << c6);
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 3:
                            c6 = '\b';
                            j7 = 0;
                            j6 = j7 ^ ((byteBuffer2.get(2) & 255) << 16);
                            j = j6 ^ ((byteBuffer2.get(1) & 255) << c6);
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 4:
                            c6 = '\b';
                            c7 = 24;
                            j8 = 0;
                            j7 = j8 ^ ((byteBuffer2.get(3) & 255) << c7);
                            j6 = j7 ^ ((byteBuffer2.get(2) & 255) << 16);
                            j = j6 ^ ((byteBuffer2.get(1) & 255) << c6);
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 5:
                            c6 = '\b';
                            c8 = ' ';
                            c7 = 24;
                            j9 = 0;
                            j8 = j9 ^ ((byteBuffer2.get(4) & 255) << c8);
                            j7 = j8 ^ ((byteBuffer2.get(3) & 255) << c7);
                            j6 = j7 ^ ((byteBuffer2.get(2) & 255) << 16);
                            j = j6 ^ ((byteBuffer2.get(1) & 255) << c6);
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 6:
                            c9 = 24;
                            c8 = ' ';
                            j10 = 0;
                            c6 = '\b';
                            c7 = c9;
                            j9 = ((byteBuffer2.get(5) & 255) << 40) ^ j10;
                            j8 = j9 ^ ((byteBuffer2.get(4) & 255) << c8);
                            j7 = j8 ^ ((byteBuffer2.get(3) & 255) << c7);
                            j6 = j7 ^ ((byteBuffer2.get(2) & 255) << 16);
                            j = j6 ^ ((byteBuffer2.get(1) & 255) << c6);
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 7:
                            c9 = 24;
                            c8 = ' ';
                            j10 = (byteBuffer2.get(6) & 255) << 48;
                            c6 = '\b';
                            c7 = c9;
                            j9 = ((byteBuffer2.get(5) & 255) << 40) ^ j10;
                            j8 = j9 ^ ((byteBuffer2.get(4) & 255) << c8);
                            j7 = j8 ^ ((byteBuffer2.get(3) & 255) << c7);
                            j6 = j7 ^ ((byteBuffer2.get(2) & 255) << 16);
                            j = j6 ^ ((byteBuffer2.get(1) & 255) << c6);
                            j11 = j ^ (byteBuffer2.get(0) & 255);
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 8:
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 9:
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 10:
                            j12 ^= (byteBuffer2.get(9) & 255) << 8;
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 11:
                            j12 ^= (byteBuffer2.get(10) & 255) << 16;
                            j12 ^= (byteBuffer2.get(9) & 255) << 8;
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 12:
                            c10 = 24;
                            j12 ^= (byteBuffer2.get(11) & 255) << c10;
                            j12 ^= (byteBuffer2.get(10) & 255) << 16;
                            j12 ^= (byteBuffer2.get(9) & 255) << 8;
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 13:
                            c10 = 24;
                            c11 = ' ';
                            j12 ^= (byteBuffer2.get(12) & 255) << c11;
                            j12 ^= (byteBuffer2.get(11) & 255) << c10;
                            j12 ^= (byteBuffer2.get(10) & 255) << 16;
                            j12 ^= (byteBuffer2.get(9) & 255) << 8;
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 14:
                            c10 = 24;
                            c11 = ' ';
                            j12 ^= (byteBuffer2.get(13) & 255) << 40;
                            j12 ^= (byteBuffer2.get(12) & 255) << c11;
                            j12 ^= (byteBuffer2.get(11) & 255) << c10;
                            j12 ^= (byteBuffer2.get(10) & 255) << 16;
                            j12 ^= (byteBuffer2.get(9) & 255) << 8;
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 15:
                            j12 = (byteBuffer2.get(14) & 255) << 48;
                            c10 = 24;
                            c11 = ' ';
                            j12 ^= (byteBuffer2.get(13) & 255) << 40;
                            j12 ^= (byteBuffer2.get(12) & 255) << c11;
                            j12 ^= (byteBuffer2.get(11) & 255) << c10;
                            j12 ^= (byteBuffer2.get(10) & 255) << 16;
                            j12 ^= (byteBuffer2.get(9) & 255) << 8;
                            j12 ^= byteBuffer2.get(8) & 255;
                            j11 = byteBuffer2.getLong();
                            c13.f11427d = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c13.f11427d;
                            c13.f11428e ^= Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        default:
                            throw new AssertionError("Should never get here.");
                    }
                }
                long j13 = c13.f11427d;
                long j14 = c13.f11429f;
                long j15 = j13 ^ j14;
                long j16 = j14 ^ c13.f11428e;
                long j17 = j15 + j16;
                long j18 = j16 + j17;
                long j19 = (j17 ^ (j17 >>> 33)) * (-49064778989728563L);
                long j20 = (j19 ^ (j19 >>> 33)) * (-4265267296055464877L);
                long j21 = (j18 ^ (j18 >>> 33)) * (-49064778989728563L);
                long j22 = (j21 ^ (j21 >>> 33)) * (-4265267296055464877L);
                long j23 = j22 ^ (j22 >>> 33);
                long j24 = (j20 ^ (j20 >>> 33)) + j23;
                c13.f11427d = j24;
                c13.f11428e = j23 + j24;
                byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(c13.f11427d).putLong(c13.f11428e).array();
                char[] cArr = AbstractC1664b.f11422S;
                new C1663a(array);
                return ((p3.c) b02.f63T).a((byte[]) array.clone());
            default:
                return ((p3.c) ((B.B0) this.f6844T).f63T).a(((U) this.f6845U).q());
        }
    }

    public void h(G3 g32, B.B0 b02) {
        C0888l5 c0888l5 = new C0888l5(b02);
        TreeMap treeMap = (TreeMap) this.f6844T;
        for (Integer num : treeMap.keySet()) {
            C0782b clone = ((C0782b) b02.f64U).clone();
            A2 d4 = ((C1012z2) treeMap.get(num)).d(g32, Collections.singletonList(c0888l5));
            int k6 = d4 instanceof C0904n1 ? AbstractC0801c8.k(((C0904n1) d4).f7460S.doubleValue()) : -1;
            if (k6 == 2 || k6 == -1) {
                b02.f64U = clone;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.f6845U;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            A2 d6 = ((C1012z2) treeMap2.get((Integer) it.next())).d(g32, Collections.singletonList(c0888l5));
            if (d6 instanceof C0904n1) {
                AbstractC0801c8.k(((C0904n1) d6).f7460S.doubleValue());
            }
        }
    }

    public AbstractC0859i6 i(int i5, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f6844T;
        AbstractC0859i6 abstractC0859i6 = (AbstractC0859i6) atomicReferenceArray.get(i5);
        if (abstractC0859i6 != null) {
            return abstractC0859i6;
        }
        C0849h6 c0849h6 = new C0849h6(str, (C2.k) ((P2) this.f6845U).f7075T, str2);
        while (!atomicReferenceArray.compareAndSet(i5, null, c0849h6)) {
            if (atomicReferenceArray.get(i5) != null) {
                AbstractC0859i6 abstractC0859i62 = (AbstractC0859i6) atomicReferenceArray.get(i5);
                abstractC0859i62.getClass();
                return abstractC0859i62;
            }
        }
        return c0849h6;
    }

    public String toString() {
        switch (this.f6843S) {
            case 9:
                InterfaceC1720y interfaceC1720y = (InterfaceC1720y) this.f6845U;
                StringBuilder sb = new StringBuilder(interfaceC1720y.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(interfaceC1720y);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        int i5 = C0818e5.f7311k;
        BinderC0798c5 binderC0798c5 = new BinderC0798c5((C1498k) obj2);
        C0828f5 c0828f5 = (C0828f5) ((C0838g5) obj).n();
        Parcel K5 = c0828f5.K();
        L2.c(K5, binderC0798c5);
        K5.writeString((String) this.f6844T);
        K5.writeInt(0);
        K5.writeStringArray((String[]) this.f6845U);
        K5.writeByteArray(null);
        c0828f5.M(K5, 1);
    }

    public G2(M m6) {
        this.f6843S = 7;
        this.f6844T = m6;
    }

    public G2(int i5) {
        this.f6843S = i5;
        switch (i5) {
            case 6:
                break;
            case 10:
                this.f6844T = new TreeMap();
                this.f6845U = new TreeMap();
                break;
            default:
                this.f6844T = new HashMap();
                this.f6845U = new F2(6);
                F2 f22 = new F2(0);
                ArrayList arrayList = f22.f6824a;
                arrayList.add(J2.BITWISE_AND);
                arrayList.add(J2.BITWISE_LEFT_SHIFT);
                arrayList.add(J2.BITWISE_NOT);
                arrayList.add(J2.BITWISE_OR);
                arrayList.add(J2.BITWISE_RIGHT_SHIFT);
                arrayList.add(J2.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(J2.BITWISE_XOR);
                c(f22);
                F2 f23 = new F2(1);
                ArrayList arrayList2 = f23.f6824a;
                arrayList2.add(J2.EQUALS);
                arrayList2.add(J2.GREATER_THAN);
                arrayList2.add(J2.GREATER_THAN_EQUALS);
                arrayList2.add(J2.IDENTITY_EQUALS);
                arrayList2.add(J2.IDENTITY_NOT_EQUALS);
                arrayList2.add(J2.LESS_THAN);
                arrayList2.add(J2.LESS_THAN_EQUALS);
                arrayList2.add(J2.NOT_EQUALS);
                c(f23);
                F2 f24 = new F2(2);
                ArrayList arrayList3 = f24.f6824a;
                arrayList3.add(J2.APPLY);
                arrayList3.add(J2.BLOCK);
                arrayList3.add(J2.BREAK);
                arrayList3.add(J2.CASE);
                arrayList3.add(J2.DEFAULT);
                arrayList3.add(J2.CONTINUE);
                arrayList3.add(J2.DEFINE_FUNCTION);
                arrayList3.add(J2.FN);
                arrayList3.add(J2.IF);
                arrayList3.add(J2.QUOTE);
                arrayList3.add(J2.RETURN);
                arrayList3.add(J2.SWITCH);
                arrayList3.add(J2.TERNARY);
                c(f24);
                F2 f25 = new F2(3);
                ArrayList arrayList4 = f25.f6824a;
                arrayList4.add(J2.AND);
                arrayList4.add(J2.NOT);
                arrayList4.add(J2.OR);
                c(f25);
                F2 f26 = new F2(4);
                ArrayList arrayList5 = f26.f6824a;
                arrayList5.add(J2.FOR_IN);
                arrayList5.add(J2.FOR_IN_CONST);
                arrayList5.add(J2.FOR_IN_LET);
                arrayList5.add(J2.FOR_LET);
                arrayList5.add(J2.FOR_OF);
                arrayList5.add(J2.FOR_OF_CONST);
                arrayList5.add(J2.FOR_OF_LET);
                arrayList5.add(J2.WHILE);
                c(f26);
                F2 f27 = new F2(5);
                ArrayList arrayList6 = f27.f6824a;
                arrayList6.add(J2.ADD);
                arrayList6.add(J2.DIVIDE);
                arrayList6.add(J2.MODULUS);
                arrayList6.add(J2.MULTIPLY);
                arrayList6.add(J2.NEGATE);
                arrayList6.add(J2.POST_DECREMENT);
                arrayList6.add(J2.POST_INCREMENT);
                arrayList6.add(J2.PRE_DECREMENT);
                arrayList6.add(J2.PRE_INCREMENT);
                arrayList6.add(J2.SUBTRACT);
                c(f27);
                F2 f28 = new F2(7);
                ArrayList arrayList7 = f28.f6824a;
                arrayList7.add(J2.ASSIGN);
                arrayList7.add(J2.CONST);
                arrayList7.add(J2.CREATE_ARRAY);
                arrayList7.add(J2.CREATE_OBJECT);
                arrayList7.add(J2.EXPRESSION_LIST);
                arrayList7.add(J2.GET);
                arrayList7.add(J2.GET_INDEX);
                arrayList7.add(J2.GET_PROPERTY);
                arrayList7.add(J2.NULL);
                arrayList7.add(J2.SET_PROPERTY);
                arrayList7.add(J2.TYPEOF);
                arrayList7.add(J2.UNDEFINED);
                arrayList7.add(J2.VAR);
                c(f28);
                break;
        }
    }

    public G2(P2 p22, int i5) {
        this.f6843S = 5;
        this.f6845U = p22;
        this.f6844T = new AtomicReferenceArray(i5);
    }

    public /* synthetic */ G2(C0937q7 c0937q7) {
        this.f6843S = 8;
        Objects.requireNonNull(c0937q7);
        this.f6845U = c0937q7;
    }
}
