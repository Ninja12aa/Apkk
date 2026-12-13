package androidx.lifecycle;

import a7.C0363a;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.TextView;
import b6.C0446a;
import b6.C0448c;
import c0.C0510s;
import c0.InterfaceC0494h;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;
import d6.AbstractC0658b;
import d6.C0657a;
import d6.C0659c;
import e5.InterfaceC0682a;
import f0.C0713c;
import g5.C0764g;
import g5.C0771n;
import g5.RunnableC0766i;
import h.C0776a;
import j5.InterfaceC0868f;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0926I;
import l0.C0930M;
import l0.C0938V;
import n6.C1009a;
import o4.C1042l;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import q.InterfaceC1113g0;
import s1.C1230c;
import s1.C1231d;
import s1.C1232e;
import v0.C1342E;
import v0.C1364g;
import x7.C1502k;
import y0.AbstractC1506a;
import y0.C1521p;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public class G implements com.dexterous.flutterlocalnotifications.h, com.google.gson.internal.k, InterfaceC0682a, InterfaceC0494h, g5.D, InterfaceC0868f, InterfaceC1113g0, h.b, p4.c, T7.d, q.W, C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9047a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9048b;

    public /* synthetic */ G(Object obj, int i9) {
        this.f9047a = i9;
        this.f9048b = obj;
    }

    public static boolean r(int i9) {
        return (48 <= i9 && i9 <= 57) || i9 == 35 || i9 == 42;
    }

    @Override // T7.d
    public Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        Object E8 = ((T7.d) this.f9048b).E(new C0510s(eVar, 1), interfaceC1572f);
        return E8 == A7.a.f168a ? E8 : C1502k.f17666a;
    }

    @Override // h.b
    public void b(Object obj) {
        C0776a c0776a = (C0776a) obj;
        C0930M c0930m = (C0930M) this.f9048b;
        C0926I c0926i = (C0926I) c0930m.f13760F.pollLast();
        if (c0926i == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        C0938V c0938v = c0930m.f13772c;
        String str = c0926i.f13750a;
        AbstractComponentCallbacksC0965x i9 = c0938v.i(str);
        if (i9 != null) {
            i9.B(c0926i.f13751b, c0776a.f12307a, c0776a.f12308b);
        } else {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    @Override // c0.InterfaceC0494h
    public Object c(I7.p pVar, B7.i iVar) {
        return ((InterfaceC0494h) this.f9048b).c(new C0713c(pVar, null), iVar);
    }

    @Override // g5.D
    public void d(l5.i iVar, g5.F f9, g5.M m, g5.M m2) {
        ((C0771n) this.f9048b).q(new RunnableC0766i(this, iVar, m2));
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        switch (this.f9047a) {
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                g5.t tVar = (g5.t) obj;
                boolean isEmpty = c0764g.isEmpty();
                g5.E e9 = (g5.E) this.f9048b;
                if (!isEmpty && tVar.g()) {
                    l5.i iVar = tVar.d().f14191a;
                    g5.D d4 = e9.f12142f;
                    l5.i k2 = g5.E.k(iVar);
                    e9.m(iVar);
                    d4.h(k2);
                    return null;
                }
                Iterator it = tVar.e().iterator();
                while (it.hasNext()) {
                    l5.i iVar2 = ((l5.j) it.next()).f14191a;
                    g5.D d7 = e9.f12142f;
                    l5.i k8 = g5.E.k(iVar2);
                    e9.m(iVar2);
                    d7.h(k8);
                }
                return null;
            default:
                return !((Boolean) obj).booleanValue() ? ((InterfaceC0868f) this.f9048b).e(c0764g, null, obj2) : obj2;
        }
    }

    @Override // e5.InterfaceC0682a
    public void f(String str) {
        ((TaskCompletionSource) this.f9048b).setResult(str);
    }

    @Override // c0.InterfaceC0494h
    public T7.d getData() {
        return ((InterfaceC0494h) this.f9048b).getData();
    }

    @Override // com.dexterous.flutterlocalnotifications.h
    public void i(boolean z8) {
        ((Z6.q) this.f9048b).c(Boolean.valueOf(z8));
    }

    @Override // e5.InterfaceC0682a
    public void j(String str) {
        switch (this.f9047a) {
            case 3:
                c8.f fVar = ((c8.e) this.f9048b).f9868d;
                b5.m mVar = fVar.f9871b;
                mVar.getClass();
                HashMap hashMap = new HashMap();
                hashMap.put("error", str);
                hashMap.put("job", Integer.valueOf(fVar.f9876g));
                ((Z6.r) mVar.f9452c).a("onHtmlError", hashMap, null);
                break;
            default:
                ((TaskCompletionSource) this.f9048b).setException(new Exception(str));
                break;
        }
    }

    @Override // com.google.gson.internal.k
    public Object k() {
        switch (this.f9047a) {
            case 5:
                Class cls = (Class) this.f9048b;
                try {
                    return com.google.gson.internal.p.f11260a.a(cls);
                } catch (Exception e9) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e9);
                }
            default:
                Type type = (Type) this.f9048b;
                if (!(type instanceof ParameterizedType)) {
                    throw new com.google.gson.f("Invalid EnumMap type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return new EnumMap((Class) type2);
                }
                throw new com.google.gson.f("Invalid EnumMap type: " + type.toString());
        }
    }

    @Override // com.dexterous.flutterlocalnotifications.h
    public void l() {
        ((Z6.q) this.f9048b).a(null, "permissionRequestInProgress", "Another permission request is already in progress");
    }

    @Override // androidx.lifecycle.C
    public void n(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        t.C c3 = (t.C) this.f9048b;
        Handler handler = c3.f16074A0;
        C6.c cVar = c3.f16075B0;
        handler.removeCallbacks(cVar);
        TextView textView = c3.f16080G0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        c3.f16074A0.postDelayed(cVar, 2000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(int i9, int i10, a1.n nVar) {
        int i11;
        int i12;
        int i13;
        long j9;
        int i14;
        int i15;
        int i16;
        int i17;
        C1231d c1231d = (C1231d) this.f9048b;
        SparseArray sparseArray = c1231d.f15948c;
        int i18 = 1;
        int i19 = 0;
        if (i9 != 161 && i9 != 163) {
            if (i9 == 165) {
                if (c1231d.f15928J != 2) {
                    return;
                }
                C1230c c1230c = (C1230c) sparseArray.get(c1231d.P);
                if (c1231d.f15936S != 4 || !"V_VP9".equals(c1230c.f15891c)) {
                    nVar.k(i10, false);
                    return;
                }
                C1521p c1521p = c1231d.f15961p;
                c1521p.G(i10);
                nVar.d(c1521p.f17717a, 0, i10, false);
                return;
            }
            if (i9 == 16877) {
                c1231d.c(i9);
                C1230c c1230c2 = c1231d.f15969x;
                int i20 = c1230c2.f15896h;
                if (i20 != 1685485123 && i20 != 1685480259) {
                    nVar.k(i10, false);
                    return;
                }
                byte[] bArr = new byte[i10];
                c1230c2.P = bArr;
                nVar.d(bArr, 0, i10, false);
                return;
            }
            if (i9 == 16981) {
                c1231d.c(i9);
                byte[] bArr2 = new byte[i10];
                c1231d.f15969x.f15898j = bArr2;
                nVar.d(bArr2, 0, i10, false);
                return;
            }
            if (i9 == 18402) {
                byte[] bArr3 = new byte[i10];
                nVar.d(bArr3, 0, i10, false);
                c1231d.c(i9);
                c1231d.f15969x.f15899k = new a1.H(1, bArr3, 0, 0);
                return;
            }
            if (i9 == 21419) {
                C1521p c1521p2 = c1231d.f15958k;
                Arrays.fill(c1521p2.f17717a, (byte) 0);
                nVar.d(c1521p2.f17717a, 4 - i10, i10, false);
                c1521p2.J(0);
                c1231d.f15971z = (int) c1521p2.z();
                return;
            }
            if (i9 == 25506) {
                c1231d.c(i9);
                byte[] bArr4 = new byte[i10];
                c1231d.f15969x.l = bArr4;
                nVar.d(bArr4, 0, i10, false);
                return;
            }
            if (i9 != 30322) {
                throw C1342E.a(null, "Unexpected id: " + i9);
            }
            c1231d.c(i9);
            byte[] bArr5 = new byte[i10];
            c1231d.f15969x.f15910x = bArr5;
            nVar.d(bArr5, 0, i10, false);
            return;
        }
        int i21 = c1231d.f15928J;
        C1521p c1521p3 = c1231d.f15956i;
        if (i21 == 0) {
            C1232e c1232e = c1231d.f15946b;
            c1231d.P = (int) c1232e.c(nVar, false, true, 8);
            c1231d.f15934Q = c1232e.f15975c;
            c1231d.f15930L = -9223372036854775807L;
            c1231d.f15928J = 1;
            c1521p3.G(0);
        }
        C1230c c1230c3 = (C1230c) sparseArray.get(c1231d.P);
        if (c1230c3 == null) {
            nVar.k(i10 - c1231d.f15934Q, false);
            c1231d.f15928J = 0;
            return;
        }
        c1230c3.f15887Z.getClass();
        if (c1231d.f15928J == 1) {
            c1231d.h(nVar, 3);
            int i22 = (c1521p3.f17717a[2] & 6) >> 1;
            int i23 = 255;
            if (i22 == 0) {
                c1231d.f15932N = 1;
                int[] iArr = c1231d.f15933O;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                c1231d.f15933O = iArr;
                iArr[0] = (i10 - c1231d.f15934Q) - 3;
            } else {
                c1231d.h(nVar, 4);
                int i24 = (c1521p3.f17717a[3] & 255) + 1;
                c1231d.f15932N = i24;
                int[] iArr2 = c1231d.f15933O;
                if (iArr2 == null) {
                    iArr2 = new int[i24];
                } else if (iArr2.length < i24) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i24)];
                }
                c1231d.f15933O = iArr2;
                if (i22 == 2) {
                    int i25 = (i10 - c1231d.f15934Q) - 4;
                    int i26 = c1231d.f15932N;
                    Arrays.fill(iArr2, 0, i26, i25 / i26);
                } else {
                    if (i22 != 1) {
                        if (i22 != 3) {
                            throw C1342E.a(null, "Unexpected lacing value: " + i22);
                        }
                        int i27 = 0;
                        int i28 = 0;
                        int i29 = 4;
                        while (true) {
                            int i30 = c1231d.f15932N - i18;
                            if (i27 >= i30) {
                                i11 = i18;
                                i12 = i19;
                                c1231d.f15933O[i30] = ((i10 - c1231d.f15934Q) - i29) - i28;
                                break;
                            }
                            c1231d.f15933O[i27] = i19;
                            int i31 = i29 + 1;
                            c1231d.h(nVar, i31);
                            if (c1521p3.f17717a[i29] == 0) {
                                throw C1342E.a(null, "No valid varint length mask found");
                            }
                            int i32 = i18;
                            int i33 = i19;
                            while (true) {
                                if (i33 >= 8) {
                                    i13 = i19;
                                    j9 = 0;
                                    i14 = i31;
                                    break;
                                }
                                int i34 = i32 << (7 - i33);
                                i13 = i19;
                                if ((c1521p3.f17717a[i29] & i34) != 0) {
                                    i14 = i31 + i33;
                                    c1231d.h(nVar, i14);
                                    j9 = c1521p3.f17717a[i29] & i23 & (~i34);
                                    while (i31 < i14) {
                                        j9 = (j9 << 8) | (c1521p3.f17717a[i31] & i23);
                                        i31++;
                                        i23 = 255;
                                    }
                                    if (i27 > 0) {
                                        j9 -= (1 << ((i33 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i33++;
                                    i19 = i13;
                                    i23 = 255;
                                }
                            }
                            if (j9 < -2147483648L || j9 > 2147483647L) {
                                break;
                            }
                            int i35 = (int) j9;
                            int[] iArr3 = c1231d.f15933O;
                            if (i27 != 0) {
                                i35 += iArr3[i27 - 1];
                            }
                            iArr3[i27] = i35;
                            i28 += i35;
                            i27++;
                            i29 = i14;
                            i18 = i32;
                            i19 = i13;
                            i23 = 255;
                        }
                        throw C1342E.a(null, "EBML lacing sample size out of range.");
                    }
                    int i36 = 0;
                    int i37 = 0;
                    int i38 = 4;
                    while (true) {
                        i15 = c1231d.f15932N - 1;
                        if (i36 >= i15) {
                            break;
                        }
                        c1231d.f15933O[i36] = 0;
                        while (true) {
                            i16 = i38 + 1;
                            c1231d.h(nVar, i16);
                            int i39 = c1521p3.f17717a[i38] & 255;
                            int[] iArr4 = c1231d.f15933O;
                            i17 = iArr4[i36] + i39;
                            iArr4[i36] = i17;
                            if (i39 != 255) {
                                break;
                            } else {
                                i38 = i16;
                            }
                        }
                        i37 += i17;
                        i36++;
                        i38 = i16;
                    }
                    c1231d.f15933O[i15] = ((i10 - c1231d.f15934Q) - i38) - i37;
                }
            }
            i11 = 1;
            i12 = 0;
            byte[] bArr6 = c1521p3.f17717a;
            c1231d.f15929K = c1231d.k((bArr6[i11] & ForkServer.ERROR) | (bArr6[i12] << 8)) + c1231d.f15923E;
            c1231d.f15935R = (c1230c3.f15893e == 2 || (i9 == 163 && (c1521p3.f17717a[2] & 128) == 128)) ? i11 : i12;
            c1231d.f15928J = 2;
            c1231d.f15931M = i12;
        } else {
            i11 = 1;
        }
        if (i9 == 163) {
            while (true) {
                int i40 = c1231d.f15931M;
                if (i40 >= c1231d.f15932N) {
                    c1231d.f15928J = 0;
                    return;
                } else {
                    c1231d.f(c1230c3, c1231d.f15929K + ((c1231d.f15931M * c1230c3.f15894f) / PipesIterator.DEFAULT_QUEUE_SIZE), c1231d.f15935R, c1231d.m(nVar, c1230c3, c1231d.f15933O[i40], false), 0);
                    c1231d.f15931M++;
                }
            }
        } else {
            while (true) {
                int i41 = c1231d.f15931M;
                if (i41 >= c1231d.f15932N) {
                    return;
                }
                int[] iArr5 = c1231d.f15933O;
                boolean z8 = i11;
                iArr5[i41] = c1231d.m(nVar, c1230c3, iArr5[i41], z8);
                c1231d.f15931M += z8 ? 1 : 0;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0683, code lost:
    
        if (r3.length() <= 0) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0685, code lost:
    
        r2.append((java.lang.CharSequence) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0688, code lost:
    
        r2 = r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0693, code lost:
    
        if (r4.isEmpty() == false) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0695, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0699, code lost:
    
        return new D6.i(r0, r2, r4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0399, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[LOOP:15: B:115:0x0354->B:148:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public D6.i p(Z5.b bVar) {
        byte[] bArr;
        Z5.b bVar2;
        Z5.b bVar3;
        int i9;
        int i10;
        int f9;
        int i11;
        int f10;
        int f11;
        s3.k kVar = new s3.k(bVar);
        C0659c c0659c = (C0659c) kVar.f16023d;
        int i12 = c0659c.f11479g;
        byte[] bArr2 = new byte[i12];
        Z5.b bVar4 = (Z5.b) kVar.f16021b;
        int i13 = bVar4.f8178b;
        int i14 = 0;
        int i15 = 0;
        boolean z8 = false;
        int i16 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        int i17 = 4;
        while (true) {
            int i18 = bVar4.f8177a;
            if (i17 == i13 && i15 == 0 && !z8) {
                int i19 = i16 + 1;
                int i20 = i13 - 1;
                int i21 = (kVar.R(i20, i14, i13, i18) ? 1 : 0) << 1;
                if (kVar.R(i20, 1, i13, i18)) {
                    i21 |= 1;
                }
                int i22 = i21 << 1;
                if (kVar.R(i20, 2, i13, i18)) {
                    i22 |= 1;
                }
                int i23 = i22 << 1;
                bArr = bArr2;
                if (kVar.R(0, i18 - 2, i13, i18)) {
                    i23 |= 1;
                }
                int i24 = i23 << 1;
                int i25 = i18 - 1;
                if (kVar.R(0, i25, i13, i18)) {
                    i24 |= 1;
                }
                int i26 = i24 << 1;
                if (kVar.R(1, i25, i13, i18)) {
                    i26 |= 1;
                }
                int i27 = i26 << 1;
                if (kVar.R(2, i25, i13, i18)) {
                    i27 |= 1;
                }
                int i28 = i27 << 1;
                if (kVar.R(3, i25, i13, i18)) {
                    i28 |= 1;
                }
                bArr[i16] = (byte) i28;
                i17 -= 2;
                i15 += 2;
                bVar2 = bVar4;
                i16 = i19;
                z8 = true;
            } else {
                bArr = bArr2;
                int i29 = i13 - 2;
                if (i17 != i29 || i15 != 0 || (i18 & 3) == 0 || z9) {
                    bVar2 = bVar4;
                    if (i17 == i13 + 4 && i15 == 2 && (i18 & 7) == 0 && !z10) {
                        int i30 = i16 + 1;
                        int i31 = i13 - 1;
                        int i32 = (kVar.R(i31, 0, i13, i18) ? 1 : 0) << 1;
                        int i33 = i18 - 1;
                        if (kVar.R(i31, i33, i13, i18)) {
                            i32 |= 1;
                        }
                        int i34 = i32 << 1;
                        int i35 = i18 - 3;
                        if (kVar.R(0, i35, i13, i18)) {
                            i34 |= 1;
                        }
                        int i36 = i34 << 1;
                        int i37 = i18 - 2;
                        if (kVar.R(0, i37, i13, i18)) {
                            i36 |= 1;
                        }
                        int i38 = i36 << 1;
                        if (kVar.R(0, i33, i13, i18)) {
                            i38 |= 1;
                        }
                        int i39 = i38 << 1;
                        if (kVar.R(1, i35, i13, i18)) {
                            i39 |= 1;
                        }
                        int i40 = i39 << 1;
                        if (kVar.R(1, i37, i13, i18)) {
                            i40 |= 1;
                        }
                        int i41 = i40 << 1;
                        if (kVar.R(1, i33, i13, i18)) {
                            i41 |= 1;
                        }
                        bArr[i16] = (byte) i41;
                        i17 -= 2;
                        i15 += 2;
                        i16 = i30;
                        z10 = true;
                    } else if (i17 == i29 && i15 == 0 && (i18 & 7) == 4 && !z11) {
                        int i42 = i16 + 1;
                        int i43 = (kVar.R(i13 + (-3), 0, i13, i18) ? 1 : 0) << 1;
                        if (kVar.R(i29, 0, i13, i18)) {
                            i43 |= 1;
                        }
                        int i44 = i43 << 1;
                        if (kVar.R(i13 - 1, 0, i13, i18)) {
                            i44 |= 1;
                        }
                        int i45 = i44 << 1;
                        if (kVar.R(0, i18 - 2, i13, i18)) {
                            i45 |= 1;
                        }
                        int i46 = i45 << 1;
                        int i47 = i18 - 1;
                        if (kVar.R(0, i47, i13, i18)) {
                            i46 |= 1;
                        }
                        int i48 = i46 << 1;
                        if (kVar.R(1, i47, i13, i18)) {
                            i48 |= 1;
                        }
                        int i49 = i48 << 1;
                        if (kVar.R(2, i47, i13, i18)) {
                            i49 |= 1;
                        }
                        int i50 = i49 << 1;
                        if (kVar.R(3, i47, i13, i18)) {
                            i50 |= 1;
                        }
                        bArr[i16] = (byte) i50;
                        i17 -= 2;
                        i15 += 2;
                        i16 = i42;
                        z11 = true;
                    } else {
                        while (true) {
                            bVar3 = (Z5.b) kVar.f16022c;
                            if (i17 < i13 && i15 >= 0 && !bVar3.b(i15, i17)) {
                                bArr[i16] = (byte) kVar.S(i17, i15, i13, i18);
                                i16++;
                            }
                            int i51 = i17 - 2;
                            int i52 = i15 + 2;
                            if (i51 < 0 || i52 >= i18) {
                                break;
                            }
                            i17 = i51;
                            i15 = i52;
                        }
                        int i53 = i17 - 1;
                        int i54 = i15 + 5;
                        while (true) {
                            if (i53 >= 0 && i54 < i18 && !bVar3.b(i54, i53)) {
                                bArr[i16] = (byte) kVar.S(i53, i54, i13, i18);
                                i16++;
                            }
                            int i55 = i53 + 2;
                            int i56 = i54 - 2;
                            if (i55 >= i13 || i56 < 0) {
                                break;
                            }
                            i53 = i55;
                            i54 = i56;
                        }
                        i17 = i53 + 5;
                        i15 = i54 - 1;
                    }
                } else {
                    int i57 = i16 + 1;
                    bVar2 = bVar4;
                    int i58 = (kVar.R(i13 + (-3), 0, i13, i18) ? 1 : 0) << 1;
                    if (kVar.R(i29, 0, i13, i18)) {
                        i58 |= 1;
                    }
                    int i59 = i58 << 1;
                    if (kVar.R(i13 - 1, 0, i13, i18)) {
                        i59 |= 1;
                    }
                    int i60 = i59 << 1;
                    if (kVar.R(0, i18 - 4, i13, i18)) {
                        i60 |= 1;
                    }
                    int i61 = i60 << 1;
                    if (kVar.R(0, i18 - 3, i13, i18)) {
                        i61 |= 1;
                    }
                    int i62 = i61 << 1;
                    if (kVar.R(0, i18 - 2, i13, i18)) {
                        i62 |= 1;
                    }
                    int i63 = i62 << 1;
                    int i64 = i18 - 1;
                    if (kVar.R(0, i64, i13, i18)) {
                        i63 |= 1;
                    }
                    int i65 = i63 << 1;
                    if (kVar.R(1, i64, i13, i18)) {
                        i65 |= 1;
                    }
                    bArr[i16] = (byte) i65;
                    i17 -= 2;
                    i15 += 2;
                    i16 = i57;
                    z9 = true;
                }
            }
            if (i17 >= i13 && i15 >= i18) {
                break;
            }
            bVar4 = bVar2;
            i14 = 0;
            bArr2 = bArr;
        }
        if (i16 != c0659c.f11479g) {
            throw V5.e.a();
        }
        L0.w wVar = c0659c.f11478f;
        D0.j[] jVarArr = (D0.j[]) wVar.f4274b;
        int i66 = 0;
        for (D0.j jVar : jVarArr) {
            i66 += jVar.f1282b;
        }
        C0657a[] c0657aArr = new C0657a[i66];
        int length = jVarArr.length;
        int i67 = 0;
        int i68 = 0;
        while (true) {
            i9 = wVar.f4273a;
            if (i67 >= length) {
                break;
            }
            D0.j jVar2 = jVarArr[i67];
            int i69 = 0;
            while (i69 < jVar2.f1282b) {
                int i70 = jVar2.f1283c;
                c0657aArr[i68] = new C0657a(new byte[i9 + i70], i70);
                i69++;
                i68++;
            }
            i67++;
        }
        int length2 = c0657aArr[0].f11466b.length - i9;
        int i71 = length2 - 1;
        int i72 = 0;
        for (int i73 = 0; i73 < i71; i73++) {
            int i74 = 0;
            while (i74 < i68) {
                c0657aArr[i74].f11466b[i73] = bArr[i72];
                i74++;
                i72++;
            }
        }
        boolean z12 = c0659c.f11473a == 24;
        int i75 = 8;
        int i76 = z12 ? 8 : i68;
        int i77 = 0;
        while (i77 < i76) {
            c0657aArr[i77].f11466b[i71] = bArr[i72];
            i77++;
            i72++;
        }
        int length3 = c0657aArr[0].f11466b.length;
        while (true) {
            i10 = 7;
            if (length2 >= length3) {
                break;
            }
            int i78 = 0;
            while (i78 < i68) {
                int i79 = z12 ? (i78 + 8) % i68 : i78;
                c0657aArr[i79].f11466b[(!z12 || i79 <= 7) ? length2 : length2 - 1] = bArr[i72];
                i78++;
                i72++;
            }
            length2++;
        }
        if (i72 != i12) {
            throw new IllegalArgumentException();
        }
        int i80 = 0;
        for (int i81 = 0; i81 < i66; i81++) {
            i80 += c0657aArr[i81].f11465a;
        }
        byte[] bArr3 = new byte[i80];
        for (int i82 = 0; i82 < i66; i82++) {
            C0657a c0657a = c0657aArr[i82];
            byte[] bArr4 = c0657a.f11466b;
            int i83 = c0657a.f11465a;
            int length4 = bArr4.length;
            int[] iArr = new int[length4];
            for (int i84 = 0; i84 < length4; i84++) {
                iArr[i84] = bArr4[i84] & ForkServer.ERROR;
            }
            try {
                ((Y6.f) this.f9048b).q(iArr, bArr4.length - i83);
                for (int i85 = 0; i85 < i83; i85++) {
                    bArr4[i85] = (byte) iArr[i85];
                }
                for (int i86 = 0; i86 < i83; i86++) {
                    bArr3[(i86 * i66) + i82] = bArr4[i86];
                }
            } catch (C0448c unused) {
                throw V5.b.a();
            }
        }
        E.g gVar = new E.g(bArr3);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        int i87 = 2;
        while (true) {
            int i88 = 6;
            if (i87 == 2) {
                boolean z13 = false;
                while (true) {
                    int f12 = gVar.f(i75);
                    if (f12 == 0) {
                        throw V5.e.a();
                    }
                    if (f12 <= 128) {
                        if (z13) {
                            f12 += 128;
                        }
                        sb.append((char) (f12 - 1));
                        i88 = 2;
                    } else if (f12 == 129) {
                        i88 = 1;
                    } else {
                        if (f12 > 229) {
                            switch (f12) {
                                case 230:
                                    i88 = 3;
                                    break;
                                case 231:
                                    i88 = i10;
                                    break;
                                case 232:
                                    sb.append((char) 29);
                                    if (gVar.d() <= 0) {
                                        i88 = 2;
                                        break;
                                    }
                                case 233:
                                case 234:
                                case 241:
                                    break;
                                case 235:
                                    z13 = true;
                                    if (gVar.d() <= 0) {
                                    }
                                    break;
                                case 236:
                                    sb.append("[)>\u001e05\u001d");
                                    sb2.insert(0, "\u001e\u0004");
                                    if (gVar.d() <= 0) {
                                    }
                                    break;
                                case 237:
                                    sb.append("[)>\u001e06\u001d");
                                    sb2.insert(0, "\u001e\u0004");
                                    if (gVar.d() <= 0) {
                                    }
                                    break;
                                case 238:
                                    i88 = 5;
                                    break;
                                case 239:
                                    i88 = 4;
                                    break;
                                case 240:
                                    break;
                                default:
                                    if (f12 != 254 || gVar.d() != 0) {
                                    }
                                    break;
                            }
                        } else {
                            int i89 = f12 - 130;
                            if (i89 < 10) {
                                sb.append('0');
                            }
                            sb.append(i89);
                        }
                        if (gVar.d() <= 0) {
                        }
                    }
                }
                i87 = i88;
            } else {
                int d4 = B.j.d(i87);
                if (d4 == 2) {
                    int i90 = 3;
                    int[] iArr2 = new int[3];
                    boolean z14 = false;
                    int i91 = 0;
                    while (gVar.d() != 8 && (f9 = gVar.f(8)) != 254) {
                        AbstractC0658b.a(f9, gVar.f(8), iArr2);
                        int i92 = i91;
                        boolean z15 = z14;
                        int i93 = 0;
                        while (i93 < i90) {
                            int i94 = iArr2[i93];
                            if (i92 != 0) {
                                if (i92 != 1) {
                                    if (i92 == 2) {
                                        if (i94 < 27) {
                                            char c3 = AbstractC0658b.f11468b[i94];
                                            if (z15) {
                                                sb.append((char) (c3 + 128));
                                                z15 = false;
                                            } else {
                                                sb.append(c3);
                                            }
                                        } else if (i94 == 27) {
                                            sb.append((char) 29);
                                        } else {
                                            if (i94 != 30) {
                                                throw V5.e.a();
                                            }
                                            z15 = true;
                                        }
                                        i92 = 0;
                                    } else {
                                        if (i92 != i90) {
                                            throw V5.e.a();
                                        }
                                        if (z15) {
                                            sb.append((char) (i94 + 224));
                                            z15 = false;
                                            i92 = 0;
                                        } else {
                                            sb.append((char) (i94 + 96));
                                            i92 = 0;
                                        }
                                    }
                                } else if (z15) {
                                    sb.append((char) (i94 + 128));
                                    z15 = false;
                                    i92 = 0;
                                } else {
                                    sb.append((char) i94);
                                    i92 = 0;
                                }
                            } else if (i94 < i90) {
                                i92 = i94 + 1;
                            } else {
                                if (i94 >= 40) {
                                    throw V5.e.a();
                                }
                                char c9 = AbstractC0658b.f11467a[i94];
                                if (z15) {
                                    sb.append((char) (c9 + 128));
                                    z15 = false;
                                } else {
                                    sb.append(c9);
                                }
                            }
                            i93++;
                            i90 = 3;
                        }
                        i11 = 2;
                        if (gVar.d() <= 0) {
                            i87 = i11;
                        } else {
                            z14 = z15;
                            i91 = i92;
                            i90 = 3;
                        }
                    }
                } else if (d4 == 3) {
                    int i95 = 3;
                    int[] iArr3 = new int[3];
                    boolean z16 = false;
                    int i96 = 0;
                    for (int i97 = 254; gVar.d() != i75 && (f10 = gVar.f(i75)) != i97; i97 = 254) {
                        AbstractC0658b.a(f10, gVar.f(i75), iArr3);
                        int i98 = i96;
                        int i99 = 0;
                        while (i99 < i95) {
                            int i100 = iArr3[i99];
                            if (i98 != 0) {
                                if (i98 != 1) {
                                    if (i98 == 2) {
                                        if (i100 < 27) {
                                            char c10 = AbstractC0658b.f11470d[i100];
                                            if (z16) {
                                                sb.append((char) (c10 + 128));
                                                z16 = false;
                                            } else {
                                                sb.append(c10);
                                            }
                                        } else if (i100 == 27) {
                                            sb.append((char) 29);
                                        } else {
                                            if (i100 != 30) {
                                                throw V5.e.a();
                                            }
                                            z16 = true;
                                        }
                                        i98 = 0;
                                    } else {
                                        if (i98 != i95) {
                                            throw V5.e.a();
                                        }
                                        if (i100 >= 32) {
                                            throw V5.e.a();
                                        }
                                        char c11 = AbstractC0658b.f11471e[i100];
                                        if (z16) {
                                            sb.append((char) (c11 + 128));
                                            z16 = false;
                                            i98 = 0;
                                        } else {
                                            sb.append(c11);
                                            i98 = 0;
                                        }
                                    }
                                } else if (z16) {
                                    sb.append((char) (i100 + 128));
                                    z16 = false;
                                    i98 = 0;
                                } else {
                                    sb.append((char) i100);
                                    i98 = 0;
                                }
                            } else if (i100 < i95) {
                                i98 = i100 + 1;
                            } else {
                                if (i100 >= 40) {
                                    throw V5.e.a();
                                }
                                char c12 = AbstractC0658b.f11469c[i100];
                                if (z16) {
                                    sb.append((char) (c12 + 128));
                                    z16 = false;
                                } else {
                                    sb.append(c12);
                                }
                            }
                            i99++;
                            i95 = 3;
                        }
                        if (gVar.d() > 0) {
                            i96 = i98;
                            i75 = 8;
                            i95 = 3;
                        }
                    }
                } else if (d4 == 4) {
                    int i101 = 3;
                    int[] iArr4 = new int[3];
                    while (gVar.d() != i75 && (f11 = gVar.f(i75)) != 254) {
                        AbstractC0658b.a(f11, gVar.f(i75), iArr4);
                        int i102 = 0;
                        while (i102 < i101) {
                            int i103 = iArr4[i102];
                            if (i103 == 0) {
                                sb.append('\r');
                            } else if (i103 == 1) {
                                sb.append('*');
                            } else if (i103 == 2) {
                                sb.append('>');
                            } else if (i103 == i101) {
                                sb.append(' ');
                            } else if (i103 < 14) {
                                sb.append((char) (i103 + 44));
                            } else {
                                if (i103 >= 40) {
                                    throw V5.e.a();
                                }
                                sb.append((char) (i103 + 51));
                            }
                            i102++;
                            i101 = 3;
                        }
                        if (gVar.d() > 0) {
                            i101 = 3;
                        }
                    }
                } else if (d4 == 5) {
                    while (true) {
                        if (gVar.d() > 16) {
                            int i104 = 0;
                            while (true) {
                                if (i104 < 4) {
                                    int f13 = gVar.f(6);
                                    if (f13 == 31) {
                                        int i105 = 8 - gVar.f1683c;
                                        if (i105 != i75) {
                                            gVar.f(i105);
                                        }
                                    } else {
                                        if ((f13 & 32) == 0) {
                                            f13 |= 64;
                                        }
                                        sb.append((char) f13);
                                        i104++;
                                    }
                                } else if (gVar.d() <= 0) {
                                }
                            }
                        }
                    }
                } else {
                    if (d4 != 6) {
                        throw V5.e.a();
                    }
                    int i106 = gVar.f1682b;
                    int i107 = i106 + 2;
                    int b9 = AbstractC0658b.b(gVar.f(i75), i106 + 1);
                    if (b9 == 0) {
                        b9 = gVar.d() / 8;
                    } else if (b9 >= 250) {
                        b9 = ((b9 - 249) * 250) + AbstractC0658b.b(gVar.f(i75), i107);
                        i107 = i106 + 3;
                    }
                    if (b9 < 0) {
                        throw V5.e.a();
                    }
                    byte[] bArr5 = new byte[b9];
                    int i108 = 0;
                    while (i108 < b9) {
                        if (gVar.d() < i75) {
                            throw V5.e.a();
                        }
                        bArr5[i108] = (byte) AbstractC0658b.b(gVar.f(i75), i107);
                        i108++;
                        i107++;
                    }
                    arrayList.add(bArr5);
                    try {
                        sb.append(new String(bArr5, "ISO8859_1"));
                    } catch (UnsupportedEncodingException e9) {
                        throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e9)));
                    }
                }
                i11 = 2;
                i87 = i11;
            }
            if (i87 != 1 && gVar.d() > 0) {
                i75 = 8;
                i10 = 7;
            }
        }
    }

    public void q(int i9, long j9) {
        C1231d c1231d = (C1231d) this.f9048b;
        c1231d.getClass();
        if (i9 == 20529) {
            if (j9 == 0) {
                return;
            }
            throw C1342E.a(null, "ContentEncodingOrder " + j9 + " not supported");
        }
        if (i9 == 20530) {
            if (j9 == 1) {
                return;
            }
            throw C1342E.a(null, "ContentEncodingScope " + j9 + " not supported");
        }
        switch (i9) {
            case 131:
                c1231d.c(i9);
                c1231d.f15969x.f15893e = (int) j9;
                return;
            case 136:
                c1231d.c(i9);
                c1231d.f15969x.f15885X = j9 == 1;
                return;
            case 155:
                c1231d.f15930L = c1231d.k(j9);
                return;
            case 159:
                c1231d.c(i9);
                c1231d.f15969x.f15878Q = (int) j9;
                return;
            case 176:
                c1231d.c(i9);
                c1231d.f15969x.f15900n = (int) j9;
                return;
            case 179:
                c1231d.b(i9);
                c1231d.f15924F.c(c1231d.k(j9));
                return;
            case 186:
                c1231d.c(i9);
                c1231d.f15969x.f15901o = (int) j9;
                return;
            case 215:
                c1231d.c(i9);
                c1231d.f15969x.f15892d = (int) j9;
                return;
            case 231:
                c1231d.f15923E = c1231d.k(j9);
                return;
            case 238:
                c1231d.f15936S = (int) j9;
                return;
            case 241:
                if (c1231d.f15926H) {
                    return;
                }
                c1231d.b(i9);
                c1231d.f15925G.c(j9);
                c1231d.f15926H = true;
                return;
            case 251:
                c1231d.f15937T = true;
                return;
            case 16871:
                c1231d.c(i9);
                c1231d.f15969x.f15896h = (int) j9;
                return;
            case 16980:
                if (j9 == 3) {
                    return;
                }
                throw C1342E.a(null, "ContentCompAlgo " + j9 + " not supported");
            case 17029:
                if (j9 < 1 || j9 > 2) {
                    throw C1342E.a(null, "DocTypeReadVersion " + j9 + " not supported");
                }
                return;
            case 17143:
                if (j9 == 1) {
                    return;
                }
                throw C1342E.a(null, "EBMLReadVersion " + j9 + " not supported");
            case 18401:
                if (j9 == 5) {
                    return;
                }
                throw C1342E.a(null, "ContentEncAlgo " + j9 + " not supported");
            case 18408:
                if (j9 == 1) {
                    return;
                }
                throw C1342E.a(null, "AESSettingsCipherMode " + j9 + " not supported");
            case 21420:
                c1231d.f15919A = j9 + c1231d.f15964s;
                return;
            case 21432:
                int i10 = (int) j9;
                c1231d.c(i9);
                if (i10 == 0) {
                    c1231d.f15969x.f15911y = 0;
                    return;
                }
                if (i10 == 1) {
                    c1231d.f15969x.f15911y = 2;
                    return;
                } else if (i10 == 3) {
                    c1231d.f15969x.f15911y = 1;
                    return;
                } else {
                    if (i10 != 15) {
                        return;
                    }
                    c1231d.f15969x.f15911y = 3;
                    return;
                }
            case 21680:
                c1231d.c(i9);
                c1231d.f15969x.f15903q = (int) j9;
                return;
            case 21682:
                c1231d.c(i9);
                c1231d.f15969x.f15905s = (int) j9;
                return;
            case 21690:
                c1231d.c(i9);
                c1231d.f15969x.f15904r = (int) j9;
                return;
            case 21930:
                c1231d.c(i9);
                c1231d.f15969x.f15884W = j9 == 1;
                return;
            case 21938:
                c1231d.c(i9);
                C1230c c1230c = c1231d.f15969x;
                c1230c.f15912z = true;
                c1230c.f15902p = (int) j9;
                return;
            case 21998:
                c1231d.c(i9);
                c1231d.f15969x.f15895g = (int) j9;
                return;
            case 22186:
                c1231d.c(i9);
                c1231d.f15969x.f15881T = j9;
                return;
            case 22203:
                c1231d.c(i9);
                c1231d.f15969x.f15882U = j9;
                return;
            case 25188:
                c1231d.c(i9);
                c1231d.f15969x.f15879R = (int) j9;
                return;
            case 30114:
                c1231d.f15938U = j9;
                return;
            case 30321:
                c1231d.c(i9);
                int i11 = (int) j9;
                if (i11 == 0) {
                    c1231d.f15969x.f15906t = 0;
                    return;
                }
                if (i11 == 1) {
                    c1231d.f15969x.f15906t = 1;
                    return;
                } else if (i11 == 2) {
                    c1231d.f15969x.f15906t = 2;
                    return;
                } else {
                    if (i11 != 3) {
                        return;
                    }
                    c1231d.f15969x.f15906t = 3;
                    return;
                }
            case 2352003:
                c1231d.c(i9);
                c1231d.f15969x.f15894f = (int) j9;
                return;
            case 2807729:
                c1231d.f15965t = j9;
                return;
            default:
                switch (i9) {
                    case 21945:
                        c1231d.c(i9);
                        int i12 = (int) j9;
                        if (i12 == 1) {
                            c1231d.f15969x.f15865C = 2;
                            return;
                        } else {
                            if (i12 != 2) {
                                return;
                            }
                            c1231d.f15969x.f15865C = 1;
                            return;
                        }
                    case 21946:
                        c1231d.c(i9);
                        int g2 = C1364g.g((int) j9);
                        if (g2 != -1) {
                            c1231d.f15969x.f15864B = g2;
                            return;
                        }
                        return;
                    case 21947:
                        c1231d.c(i9);
                        c1231d.f15969x.f15912z = true;
                        int f9 = C1364g.f((int) j9);
                        if (f9 != -1) {
                            c1231d.f15969x.f15863A = f9;
                            return;
                        }
                        return;
                    case 21948:
                        c1231d.c(i9);
                        c1231d.f15969x.f15866D = (int) j9;
                        return;
                    case 21949:
                        c1231d.c(i9);
                        c1231d.f15969x.f15867E = (int) j9;
                        return;
                    default:
                        return;
                }
        }
    }

    public void s(int i9, long j9, long j10) {
        C1231d c1231d = (C1231d) this.f9048b;
        AbstractC1506a.j(c1231d.f15952e0);
        if (i9 == 160) {
            c1231d.f15937T = false;
            c1231d.f15938U = 0L;
            return;
        }
        if (i9 != 174) {
            if (i9 == 187) {
                c1231d.f15926H = false;
                return;
            }
            if (i9 == 19899) {
                c1231d.f15971z = -1;
                c1231d.f15919A = -1L;
                return;
            }
            if (i9 == 20533) {
                c1231d.c(i9);
                c1231d.f15969x.f15897i = true;
                return;
            }
            if (i9 == 21968) {
                c1231d.c(i9);
                c1231d.f15969x.f15912z = true;
                return;
            }
            if (i9 == 408125543) {
                long j11 = c1231d.f15964s;
                if (j11 != -1 && j11 != j9) {
                    throw C1342E.a(null, "Multiple Segment elements not supported");
                }
                c1231d.f15964s = j9;
                c1231d.f15963r = j10;
                return;
            }
            if (i9 == 475249515) {
                c1231d.f15924F = new L0.w(13, (byte) 0);
                c1231d.f15925G = new L0.w(13, (byte) 0);
                return;
            } else {
                if (i9 == 524531317 && !c1231d.f15970y) {
                    if (c1231d.f15950d && c1231d.f15921C != -1) {
                        c1231d.f15920B = true;
                        return;
                    } else {
                        c1231d.f15952e0.h(new a1.v(c1231d.f15967v));
                        c1231d.f15970y = true;
                        return;
                    }
                }
                return;
            }
        }
        C1230c c1230c = new C1230c();
        c1230c.f15900n = -1;
        c1230c.f15901o = -1;
        c1230c.f15902p = -1;
        c1230c.f15903q = -1;
        c1230c.f15904r = -1;
        c1230c.f15905s = 0;
        c1230c.f15906t = -1;
        c1230c.f15907u = 0.0f;
        c1230c.f15908v = 0.0f;
        c1230c.f15909w = 0.0f;
        c1230c.f15910x = null;
        c1230c.f15911y = -1;
        c1230c.f15912z = false;
        c1230c.f15863A = -1;
        c1230c.f15864B = -1;
        c1230c.f15865C = -1;
        c1230c.f15866D = PipesIterator.DEFAULT_QUEUE_SIZE;
        c1230c.f15867E = 200;
        c1230c.f15868F = -1.0f;
        c1230c.f15869G = -1.0f;
        c1230c.f15870H = -1.0f;
        c1230c.f15871I = -1.0f;
        c1230c.f15872J = -1.0f;
        c1230c.f15873K = -1.0f;
        c1230c.f15874L = -1.0f;
        c1230c.f15875M = -1.0f;
        c1230c.f15876N = -1.0f;
        c1230c.f15877O = -1.0f;
        c1230c.f15878Q = 1;
        c1230c.f15879R = -1;
        c1230c.f15880S = 8000;
        c1230c.f15881T = 0L;
        c1230c.f15882U = 0L;
        c1230c.f15885X = true;
        c1230c.f15886Y = "eng";
        c1231d.f15969x = c1230c;
        c1230c.f15888a = c1231d.f15968w;
    }

    @Override // p4.c
    public Object zza() {
        return new C1042l(((u3.k) ((C0363a) this.f9048b).f8461b).f16552a);
    }

    public G(int i9) {
        this.f9047a = i9;
        switch (i9) {
            case 7:
                this.f9048b = new Y6.f(C0446a.m, 6);
                break;
            case 21:
                this.f9048b = C1009a.f14379e;
                break;
            default:
                this.f9048b = new AtomicInteger(0);
                break;
        }
    }

    public G(ArrayList arrayList) {
        this.f9047a = 26;
        this.f9048b = Collections.unmodifiableList(arrayList);
    }

    public G(EditText editText) {
        this.f9047a = 13;
        this.f9048b = new b5.m(editText);
    }

    @Override // q.W
    public void a(int i9) {
    }

    @Override // q.W
    public void g(int i9) {
    }

    @Override // g5.D
    public void h(l5.i iVar) {
    }

    @Override // q.W
    public void m(int i9, float f9) {
    }
}
