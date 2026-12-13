package J5;

import I.RunnableC0054c;
import Q7.C0240t;
import Q7.InterfaceC0216b0;
import Q7.InterfaceC0226g0;
import S0.t0;
import Y4.C0326d;
import Y4.C0329g;
import Y4.C0330h;
import Y4.C0340s;
import a3.InterfaceC0361b;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import b5.C0445b;
import c0.C0465K;
import c0.C0468N;
import c0.C0483b0;
import c0.C0484c;
import c0.C0493g0;
import c0.C0496i;
import c0.C0502l;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.auth.zze;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.internal.p002firebaseauthapi.zzahn;
import com.google.android.gms.internal.p002firebaseauthapi.zzbe;
import com.google.android.gms.internal.p002firebaseauthapi.zzcn;
import com.google.android.gms.internal.p002firebaseauthapi.zzmy;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import g0.C0745r;
import g0.C0748u;
import g5.C0764g;
import g5.C0770m;
import g5.C0771n;
import h0.C0777a;
import h0.C0778b;
import io.flutter.embedding.engine.FlutterJNI;
import j5.C0869g;
import j5.C0870h;
import j5.C0875m;
import j5.InterfaceC0868f;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.Inflater;
import k3.AbstractC0909d;
import k3.InterfaceC0912g;
import org.apache.tika.utils.XMLReaderUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x.C1427e;
import x.C1429g;
import x.C1432j;
import x0.C1435b;
import x1.C1436a;
import x3.C1439a;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import x7.C1502k;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.InterfaceC1511f;
import z5.C1563d;

/* loaded from: classes.dex */
public final class B implements x1.l, E6.d, Continuation, InterfaceC0868f, InterfaceC0361b, e5.u, InterfaceC0912g {

    /* renamed from: f, reason: collision with root package name */
    public static B f3828f;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3829a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3830b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3831c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3832d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3833e;

    public /* synthetic */ B(int i9, boolean z8) {
        this.f3829a = i9;
    }

    public static void A(long j9, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j9) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            hashMap.remove(arrayList.get(i9));
        }
    }

    public static d5.n k(List list, Map map, Comparator comparator) {
        B b9 = new B(list, map);
        Collections.sort(list, comparator);
        d5.m mVar = new d5.m(list.size());
        int i9 = mVar.f11461b - 1;
        int size = list.size();
        while (i9 >= 0) {
            boolean z8 = (mVar.f11460a & ((long) (1 << i9))) == 0;
            int pow = (int) Math.pow(2.0d, i9);
            i9--;
            size -= pow;
            if (z8) {
                b9.m(2, pow, size);
            } else {
                b9.m(2, pow, size);
                size -= pow;
                b9.m(1, pow, size);
            }
        }
        d5.i iVar = (d5.k) b9.f3832d;
        if (iVar == null) {
            iVar = d5.h.f11452a;
        }
        return new d5.n(iVar, comparator);
    }

    public static synchronized B q() {
        B b9;
        synchronized (B.class) {
            try {
                if (f3828f == null) {
                    f3828f = new B(0);
                }
                b9 = f3828f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[Catch: all -> 0x0098, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:25:0x0067, B:29:0x0079), top: B:24:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v6, types: [Z7.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object B(B7.c cVar) {
        C0483b0 c0483b0;
        int i9;
        Z7.d dVar;
        B b9;
        Z7.a aVar;
        Throwable th;
        B b10;
        try {
            if (cVar instanceof C0483b0) {
                c0483b0 = (C0483b0) cVar;
                int i10 = c0483b0.f9601e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0483b0.f9601e = i10 - Integer.MIN_VALUE;
                    Object obj = c0483b0.f9599c;
                    A7.a aVar2 = A7.a.f168a;
                    i9 = c0483b0.f9601e;
                    C1502k c1502k = C1502k.f17666a;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        if (!(((C0240t) this.f3831c).w() instanceof InterfaceC0216b0)) {
                            return c1502k;
                        }
                        c0483b0.f9597a = this;
                        dVar = (Z7.d) this.f3830b;
                        c0483b0.f9598b = dVar;
                        c0483b0.f9601e = 1;
                        if (dVar.c(c0483b0) != aVar2) {
                            b9 = this;
                        }
                        return aVar2;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar = c0483b0.f9598b;
                        b10 = c0483b0.f9597a;
                        try {
                            p8.a.B(obj);
                            ((C0240t) b10.f3831c).C(c1502k);
                            ((Z7.d) aVar).e(null);
                            return c1502k;
                        } catch (Throwable th2) {
                            th = th2;
                            ((Z7.d) aVar).e(null);
                            throw th;
                        }
                    }
                    ?? r22 = c0483b0.f9598b;
                    b9 = c0483b0.f9597a;
                    p8.a.B(obj);
                    dVar = r22;
                    if (((C0240t) b9.f3831c).w() instanceof InterfaceC0216b0) {
                        dVar.e(null);
                        return c1502k;
                    }
                    c0483b0.f9597a = b9;
                    c0483b0.f9598b = dVar;
                    c0483b0.f9601e = 2;
                    if (b9.p(c0483b0) != aVar2) {
                        aVar = dVar;
                        b10 = b9;
                        ((C0240t) b10.f3831c).C(c1502k);
                        ((Z7.d) aVar).e(null);
                        return c1502k;
                    }
                    return aVar2;
                }
            }
            if (((C0240t) b9.f3831c).w() instanceof InterfaceC0216b0) {
            }
        } catch (Throwable th3) {
            aVar = dVar;
            th = th3;
            ((Z7.d) aVar).e(null);
            throw th;
        }
        c0483b0 = new C0483b0(this, cVar);
        Object obj2 = c0483b0.f9599c;
        A7.a aVar22 = A7.a.f168a;
        i9 = c0483b0.f9601e;
        C1502k c1502k2 = C1502k.f17666a;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0200  */
    @Override // x1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C(byte[] bArr, int i9, int i10, x1.k kVar, InterfaceC1511f interfaceC1511f) {
        ArrayList arrayList;
        C1521p c1521p;
        int i11;
        int i12;
        int i13;
        C1435b c1435b;
        int i14;
        int i15;
        int i16;
        C1435b c1435b2;
        int i17;
        C1435b c1435b3;
        i0 i0Var;
        Rect rect;
        int i18;
        int i19 = 128;
        int i20 = 3;
        int i21 = 2;
        int i22 = 0;
        int i23 = 1;
        int i24 = 4;
        switch (this.f3829a) {
            case 1:
                int i25 = 4;
                C1521p c1521p2 = (C1521p) this.f3830b;
                c1521p2.H(bArr, i9 + i10);
                c1521p2.J(i9);
                if (((Inflater) this.f3833e) == null) {
                    this.f3833e = new Inflater();
                }
                Inflater inflater = (Inflater) this.f3833e;
                C1521p c1521p3 = (C1521p) this.f3831c;
                if (AbstractC1527v.K(c1521p2, c1521p3, inflater)) {
                    c1521p2.H(c1521p3.f17717a, c1521p3.f17719c);
                }
                A1.a aVar = (A1.a) this.f3832d;
                aVar.f100d = 0;
                aVar.f101e = 0;
                aVar.f102f = 0;
                aVar.f103g = 0;
                aVar.f104h = 0;
                aVar.f105i = 0;
                C1521p c1521p4 = aVar.f97a;
                c1521p4.G(0);
                aVar.f99c = false;
                ArrayList arrayList2 = new ArrayList();
                while (c1521p2.a() >= i20) {
                    int i26 = c1521p2.f17719c;
                    int x8 = c1521p2.x();
                    int D8 = c1521p2.D();
                    int i27 = c1521p2.f17718b + D8;
                    if (i27 > i26) {
                        c1521p2.J(i26);
                        arrayList = arrayList2;
                        i13 = i23;
                        i11 = i25;
                        i14 = i22;
                        i12 = i19;
                        c1435b2 = null;
                    } else {
                        int[] iArr = aVar.f98b;
                        if (x8 != i19) {
                            switch (x8) {
                                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                    i11 = i25;
                                    if (D8 % 5 == i21) {
                                        c1521p2.K(i21);
                                        Arrays.fill(iArr, i22);
                                        int i28 = D8 / 5;
                                        int i29 = i22;
                                        while (i29 < i28) {
                                            int x9 = c1521p2.x();
                                            double x10 = c1521p2.x();
                                            int i30 = i19;
                                            double x11 = c1521p2.x() - 128;
                                            double x12 = c1521p2.x() - 128;
                                            iArr[x9] = (AbstractC1527v.i((int) ((x10 - (0.34414d * x12)) - (x11 * 0.71414d)), 0, 255) << 8) | (c1521p2.x() << 24) | (AbstractC1527v.i((int) ((1.402d * x11) + x10), 0, 255) << 16) | AbstractC1527v.i((int) ((x12 * 1.772d) + x10), 0, 255);
                                            i29++;
                                            arrayList2 = arrayList2;
                                            c1521p2 = c1521p2;
                                            i19 = i30;
                                            i23 = i23;
                                        }
                                        i17 = i19;
                                        arrayList = arrayList2;
                                        c1521p = c1521p2;
                                        aVar.f99c = i23;
                                        break;
                                    }
                                    i17 = i19;
                                    arrayList = arrayList2;
                                    c1521p = c1521p2;
                                    break;
                                case 21:
                                    int i31 = i25;
                                    if (D8 < i31) {
                                        i11 = i31;
                                    } else {
                                        c1521p2.K(i20);
                                        int i32 = D8 - 4;
                                        if (((c1521p2.x() & i19) != 0 ? i23 : i22) == 0) {
                                            i11 = 4;
                                        } else if (i32 < 7) {
                                            i11 = 4;
                                        } else {
                                            int A8 = c1521p2.A();
                                            i11 = 4;
                                            if (A8 >= 4) {
                                                aVar.f104h = c1521p2.D();
                                                aVar.f105i = c1521p2.D();
                                                c1521p4.G(A8 - 4);
                                                i32 = D8 - 11;
                                            }
                                        }
                                        int i33 = c1521p4.f17718b;
                                        int i34 = c1521p4.f17719c;
                                        if (i33 < i34 && i32 > 0) {
                                            int min = Math.min(i32, i34 - i33);
                                            c1521p2.i(c1521p4.f17717a, i33, min);
                                            c1521p4.J(i33 + min);
                                        }
                                    }
                                    i17 = i19;
                                    arrayList = arrayList2;
                                    c1521p = c1521p2;
                                    break;
                                case 22:
                                    if (D8 >= 19) {
                                        aVar.f100d = c1521p2.D();
                                        aVar.f101e = c1521p2.D();
                                        c1521p2.K(11);
                                        aVar.f102f = c1521p2.D();
                                        aVar.f103g = c1521p2.D();
                                    }
                                default:
                                    i17 = i19;
                                    arrayList = arrayList2;
                                    c1521p = c1521p2;
                                    i11 = i25;
                                    break;
                            }
                            i12 = i17;
                            i14 = 0;
                            i13 = 1;
                            c1435b = null;
                        } else {
                            int i35 = i19;
                            arrayList = arrayList2;
                            c1521p = c1521p2;
                            i11 = i25;
                            if (aVar.f100d == 0 || aVar.f101e == 0 || aVar.f104h == 0 || aVar.f105i == 0 || (i15 = c1521p4.f17719c) == 0 || c1521p4.f17718b != i15 || !aVar.f99c) {
                                i12 = i35;
                                i13 = 1;
                                c1435b = null;
                            } else {
                                c1521p4.J(0);
                                int i36 = aVar.f104h * aVar.f105i;
                                int[] iArr2 = new int[i36];
                                int i37 = 0;
                                while (i37 < i36) {
                                    int x13 = c1521p4.x();
                                    if (x13 != 0) {
                                        iArr2[i37] = iArr[x13];
                                        i37++;
                                    } else {
                                        int x14 = c1521p4.x();
                                        if (x14 != 0) {
                                            i16 = i35;
                                            int x15 = ((x14 & 64) == 0 ? x14 & 63 : ((x14 & 63) << 8) | c1521p4.x()) + i37;
                                            Arrays.fill(iArr2, i37, x15, (x14 & i16) == 0 ? iArr[0] : iArr[c1521p4.x()]);
                                            i37 = x15;
                                            i35 = i16;
                                        }
                                    }
                                    i16 = i35;
                                    i35 = i16;
                                }
                                i12 = i35;
                                i13 = 1;
                                Bitmap createBitmap = Bitmap.createBitmap(iArr2, aVar.f104h, aVar.f105i, Bitmap.Config.ARGB_8888);
                                float f9 = aVar.f102f;
                                float f10 = aVar.f100d;
                                float f11 = f9 / f10;
                                float f12 = aVar.f103g;
                                float f13 = aVar.f101e;
                                c1435b = new C1435b(null, null, null, createBitmap, f12 / f13, 0, 0, f11, 0, Integer.MIN_VALUE, -3.4028235E38f, aVar.f104h / f10, aVar.f105i / f13, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                            }
                            i14 = 0;
                            aVar.f100d = 0;
                            aVar.f101e = 0;
                            aVar.f102f = 0;
                            aVar.f103g = 0;
                            aVar.f104h = 0;
                            aVar.f105i = 0;
                            c1521p4.G(0);
                            aVar.f99c = false;
                        }
                        c1521p2 = c1521p;
                        c1521p2.J(i27);
                        c1435b2 = c1435b;
                    }
                    ArrayList arrayList3 = arrayList;
                    if (c1435b2 != null) {
                        arrayList3.add(c1435b2);
                    }
                    arrayList2 = arrayList3;
                    i19 = i12;
                    i22 = i14;
                    i25 = i11;
                    i23 = i13;
                    i20 = 3;
                    i21 = 2;
                }
                interfaceC1511f.accept(new C1436a(-9223372036854775807L, -9223372036854775807L, arrayList2));
                break;
            default:
                C1521p c1521p5 = (C1521p) this.f3830b;
                c1521p5.H(bArr, i9 + i10);
                c1521p5.J(i9);
                if (((Inflater) this.f3833e) == null) {
                    this.f3833e = new Inflater();
                }
                Inflater inflater2 = (Inflater) this.f3833e;
                C1521p c1521p6 = (C1521p) this.f3831c;
                if (AbstractC1527v.K(c1521p5, c1521p6, inflater2)) {
                    c1521p5.H(c1521p6.f17717a, c1521p6.f17719c);
                }
                F1.a aVar2 = (F1.a) this.f3832d;
                aVar2.f2227c = false;
                aVar2.f2231g = null;
                aVar2.f2232h = -1;
                aVar2.f2233i = -1;
                int a2 = c1521p5.a();
                if (a2 >= 2 && c1521p5.D() == a2) {
                    int[] iArr3 = aVar2.f2228d;
                    if (iArr3 != null && aVar2.f2226b) {
                        c1521p5.K(c1521p5.D() - 2);
                        int D9 = c1521p5.D();
                        while (c1521p5.f17718b < D9 && c1521p5.a() > 0) {
                            int x16 = c1521p5.x();
                            int[] iArr4 = aVar2.f2225a;
                            switch (x16) {
                                case 3:
                                    i18 = i24;
                                    if (c1521p5.a() < 2) {
                                        break;
                                    } else {
                                        int x17 = c1521p5.x();
                                        int x18 = c1521p5.x();
                                        iArr4[3] = F1.a.a(iArr3, x17 >> 4);
                                        iArr4[2] = F1.a.a(iArr3, x17 & 15);
                                        iArr4[1] = F1.a.a(iArr3, x18 >> 4);
                                        iArr4[0] = F1.a.a(iArr3, x18 & 15);
                                        aVar2.f2227c = true;
                                        i24 = i18;
                                    }
                                case 4:
                                    i18 = i24;
                                    if (c1521p5.a() >= 2 && aVar2.f2227c) {
                                        int x19 = c1521p5.x();
                                        int x20 = c1521p5.x();
                                        iArr4[3] = F1.a.c(iArr4[3], x19 >> 4);
                                        iArr4[2] = F1.a.c(iArr4[2], x19 & 15);
                                        iArr4[1] = F1.a.c(iArr4[1], x20 >> 4);
                                        iArr4[0] = F1.a.c(iArr4[0], x20 & 15);
                                        i24 = i18;
                                    }
                                    break;
                                case 5:
                                    if (c1521p5.a() < 6) {
                                        break;
                                    } else {
                                        int x21 = c1521p5.x();
                                        int x22 = c1521p5.x();
                                        int i38 = (x21 << i24) | (x22 >> 4);
                                        int x23 = ((x22 & 15) << 8) | c1521p5.x();
                                        int x24 = c1521p5.x();
                                        int x25 = c1521p5.x();
                                        i18 = i24;
                                        aVar2.f2231g = new Rect(i38, (x24 << i24) | (x25 >> 4), x23 + 1, (((x25 & 15) << 8) | c1521p5.x()) + 1);
                                        i24 = i18;
                                    }
                                case 6:
                                    if (c1521p5.a() < i24) {
                                        break;
                                    } else {
                                        aVar2.f2232h = c1521p5.D();
                                        aVar2.f2233i = c1521p5.D();
                                    }
                            }
                        }
                    }
                    if (aVar2.f2228d != null && aVar2.f2226b && aVar2.f2227c && (rect = aVar2.f2231g) != null && aVar2.f2232h != -1 && aVar2.f2233i != -1 && rect.width() >= 2 && aVar2.f2231g.height() >= 2) {
                        Rect rect2 = aVar2.f2231g;
                        int[] iArr5 = new int[rect2.height() * rect2.width()];
                        a1.K k2 = new a1.K();
                        c1521p5.J(aVar2.f2232h);
                        k2.o(c1521p5);
                        aVar2.b(k2, true, rect2, iArr5);
                        c1521p5.J(aVar2.f2233i);
                        k2.o(c1521p5);
                        aVar2.b(k2, false, rect2, iArr5);
                        c1435b3 = new C1435b(null, null, null, Bitmap.createBitmap(iArr5, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / aVar2.f2230f, 0, 0, rect2.left / aVar2.f2229e, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / aVar2.f2229e, rect2.height() / aVar2.f2230f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                        if (c1435b3 == null) {
                            i0Var = AbstractC1451L.H(c1435b3);
                        } else {
                            C1448I c1448i = AbstractC1451L.f17499b;
                            i0Var = i0.f17552e;
                        }
                        interfaceC1511f.accept(new C1436a(-9223372036854775807L, 5000000L, i0Var));
                        break;
                    }
                }
                c1435b3 = null;
                if (c1435b3 == null) {
                }
                interfaceC1511f.accept(new C1436a(-9223372036854775807L, 5000000L, i0Var));
                break;
        }
    }

    public G0.b D(List list) {
        G0.b bVar;
        ArrayList d4 = d(list);
        if (d4.size() < 2) {
            return (G0.b) AbstractC1484t.i(d4, null);
        }
        Collections.sort(d4, new F0.a(0));
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = ((G0.b) d4.get(0)).f2301c;
        int i11 = 0;
        while (true) {
            if (i11 >= d4.size()) {
                break;
            }
            G0.b bVar2 = (G0.b) d4.get(i11);
            if (i10 == bVar2.f2301c) {
                arrayList.add(new Pair(bVar2.f2300b, Integer.valueOf(bVar2.f2302d)));
                i11++;
            } else if (arrayList.size() == 1) {
                return (G0.b) d4.get(0);
            }
        }
        HashMap hashMap = (HashMap) this.f3832d;
        G0.b bVar3 = (G0.b) hashMap.get(arrayList);
        if (bVar3 != null) {
            return bVar3;
        }
        List subList = d4.subList(0, arrayList.size());
        int i12 = 0;
        for (int i13 = 0; i13 < subList.size(); i13++) {
            i12 += ((G0.b) subList.get(i13)).f2302d;
        }
        int nextInt = ((Random) this.f3833e).nextInt(i12);
        int i14 = 0;
        while (true) {
            if (i9 >= subList.size()) {
                bVar = (G0.b) AbstractC1484t.j(subList);
                break;
            }
            bVar = (G0.b) subList.get(i9);
            i14 += bVar.f2302d;
            if (nextInt < i14) {
                break;
            }
            i9++;
        }
        hashMap.put(arrayList, bVar);
        return bVar;
    }

    public void E(Object obj, Z6.c cVar) {
        ((Z6.f) this.f3831c).s((String) this.f3830b, ((Z6.n) this.f3832d).a(obj), cVar == null ? null : new Z6.a(0, this, cVar));
    }

    public void F(Z6.b bVar) {
        String str = (String) this.f3830b;
        Z6.f fVar = (Z6.f) this.f3831c;
        C1563d c1563d = (C1563d) this.f3833e;
        if (c1563d != null) {
            fVar.y(str, bVar != null ? new R2.C(25, this, bVar, false) : null, c1563d);
        } else {
            fVar.a(str, bVar != null ? new R2.C(25, this, bVar, false) : null);
        }
    }

    public C0329g G(JSONObject jSONObject) {
        String string;
        String string2;
        boolean z8;
        String str;
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        C0330h a2;
        try {
            string = jSONObject.getString("cachedTokenState");
            string2 = jSONObject.getString("applicationName");
            z8 = jSONObject.getBoolean("anonymous");
            String string3 = jSONObject.getString("version");
            str = string3 != null ? string3 : "2";
            jSONArray = jSONObject.getJSONArray("userInfos");
            length = jSONArray.length();
        } catch (zzaag e9) {
            e = e9;
            Log.wtf(((C1439a) this.f3833e).f17477a, e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e10) {
            e = e10;
            Log.wtf(((C1439a) this.f3833e).f17477a, e);
            return null;
        } catch (IllegalArgumentException e11) {
            e = e11;
            Log.wtf(((C1439a) this.f3833e).f17477a, e);
            return null;
        } catch (JSONException e12) {
            e = e12;
            Log.wtf(((C1439a) this.f3833e).f17477a, e);
            return null;
        }
        if (length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i9 = 0; i9 < length; i9++) {
            arrayList.add(C0326d.h(jSONArray.getString(i9)));
        }
        C0329g c0329g = new C0329g(Q4.i.g(string2), arrayList);
        if (!TextUtils.isEmpty(string)) {
            zzahn zzb = zzahn.zzb(string);
            com.google.android.gms.common.internal.D.g(zzb);
            c0329g.f7965a = zzb;
        }
        if (!z8) {
            c0329g.f7972u = Boolean.FALSE;
        }
        c0329g.f7971t = str;
        if (jSONObject.has("userMetadata") && (a2 = C0330h.a(jSONObject.getJSONObject("userMetadata"))) != null) {
            c0329g.f7973v = a2;
        }
        if (jSONObject.has("userMultiFactorInfo") && (jSONArray3 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < jSONArray3.length(); i10++) {
                JSONObject jSONObject2 = new JSONObject(jSONArray3.getString(i10));
                String optString = jSONObject2.optString("factorIdKey");
                arrayList2.add("phone".equals(optString) ? X4.z.k(jSONObject2) : Objects.equals(optString, "totp") ? X4.C.k(jSONObject2) : null);
            }
            c0329g.l(arrayList2);
        }
        if (jSONObject.has("passkeyInfo") && (jSONArray2 = jSONObject.getJSONArray("passkeyInfo")) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                arrayList3.add(X4.J.h(new JSONObject(jSONArray2.getString(i11))));
            }
            c0329g.f7977z = arrayList3;
        }
        return c0329g;
    }

    public String H(String str) {
        String str2;
        String string = ((SharedPreferences) this.f3832d).getString(str, null);
        if (string != null) {
            if (!string.startsWith("ENCRYPTED:")) {
                return string;
            }
            Y4.B a2 = Y4.B.a((Context) this.f3831c, (String) this.f3830b);
            String substring = string.substring(10);
            a2.getClass();
            com.google.android.gms.common.internal.D.g(substring);
            zzmy zzmyVar = a2.f7889b;
            if (zzmyVar == null) {
                Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to decrypt data");
                return null;
            }
            try {
                synchronized (zzmyVar) {
                    str2 = new String(((zzbe) a2.f7889b.zza().zza(zzcn.zza(), zzbe.class)).zza(Base64.decode(substring, 2), null), StandardCharsets.UTF_8);
                }
                return str2;
            } catch (IllegalArgumentException | GeneralSecurityException e9) {
                U4.e.o("Exception encountered while decrypting bytes:\n", e9.getMessage(), "FirebearStorageCryptoHelper");
            }
        }
        return null;
    }

    public void I(String str, String str2) {
        String encodeToString;
        Y4.B a2 = Y4.B.a((Context) this.f3831c, (String) this.f3830b);
        a2.getClass();
        com.google.android.gms.common.internal.D.g(str2);
        zzmy zzmyVar = a2.f7889b;
        String str3 = null;
        if (zzmyVar == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to encrypt data");
        } else {
            try {
                synchronized (zzmyVar) {
                    encodeToString = Base64.encodeToString(((zzbe) a2.f7889b.zza().zza(zzcn.zza(), zzbe.class)).zzb(str2.getBytes(StandardCharsets.UTF_8), null), 2);
                }
                str3 = encodeToString;
            } catch (GeneralSecurityException e9) {
                U4.e.o("Exception encountered while encrypting bytes:\n", e9.getMessage(), "FirebearStorageCryptoHelper");
            }
        }
        if (str3 != null) {
            ((SharedPreferences) this.f3832d).edit().putString(str, "ENCRYPTED:".concat(str3)).apply();
        }
    }

    @Override // E6.d
    public void b(Serializable serializable) {
        this.f3831c = serializable;
    }

    @Override // E6.d
    public void c(String str, HashMap hashMap) {
        this.f3830b = "sqlite_error";
        this.f3832d = str;
        this.f3833e = hashMap;
    }

    public ArrayList d(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.f3830b;
        A(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.f3831c;
        A(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            G0.b bVar = (G0.b) list.get(i9);
            if (!hashMap.containsKey(bVar.f2300b) && !hashMap2.containsKey(Integer.valueOf(bVar.f2301c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        if (((C0869g) this.f3830b).w(c0764g) != null) {
            return null;
        }
        ((ArrayList) this.f3831c).add(new C0870h(((C0764g) this.f3832d).k(c0764g), ((o5.s) this.f3833e).m(c0764g)));
        return null;
    }

    public D4.f f() {
        D0.n nVar;
        D4.k kVar = (D4.k) this.f3830b;
        if (kVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        D0.n nVar2 = (D0.n) this.f3831c;
        if (nVar2 == null || (nVar = (D0.n) this.f3832d) == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (kVar.f1473b != ((P4.a) nVar2.f1314b).f5316a.length) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (kVar.f1474c != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        D4.j jVar = D4.j.f1457j;
        D4.j jVar2 = kVar.f1476e;
        if (jVar2 != jVar && ((Integer) this.f3833e) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f3833e) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            P4.a.a(new byte[0]);
        } else if (jVar2 == D4.j.f1456i) {
            P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f3833e).intValue()).array());
        } else {
            if (jVar2 != D4.j.f1455h) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + ((D4.k) this.f3830b).f1476e);
            }
            P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f3833e).intValue()).array());
        }
        return new D4.f();
    }

    @Override // e5.u
    public void g(String str, String str2) {
        switch (this.f3829a) {
            case 25:
                b5.c c3 = C0771n.c(str, str2);
                C0771n c0771n = (C0771n) this.f3833e;
                C0764g c0764g = (C0764g) this.f3830b;
                C0771n.d(c0771n, "onDisconnect().setValue", c0764g, c3);
                if (c3 == null) {
                    c0771n.f12231e.c(c0764g, (o5.s) this.f3831c);
                }
                c0771n.i((C0875m) this.f3832d, c3, c0764g);
                break;
            case 26:
                b5.c c9 = C0771n.c(str, str2);
                C0771n c0771n2 = (C0771n) this.f3833e;
                C0764g c0764g2 = (C0764g) this.f3830b;
                C0771n.d(c0771n2, "onDisconnect().updateChildren", c0764g2, c9);
                if (c9 == null) {
                    for (Map.Entry entry : ((TreeMap) this.f3831c).entrySet()) {
                        c0771n2.f12231e.c(c0764g2.k((C0764g) entry.getKey()), (o5.s) entry.getValue());
                    }
                }
                c0771n2.i((C0875m) this.f3832d, c9, c0764g2);
                break;
            default:
                b5.c c10 = C0771n.c(str, str2);
                C0764g c0764g3 = (C0764g) this.f3830b;
                C0771n c0771n3 = (C0771n) this.f3833e;
                C0771n.d(c0771n3, "Transaction", c0764g3, c10);
                ArrayList arrayList = new ArrayList();
                List<C0770m> list = (List) this.f3831c;
                if (c10 != null) {
                    if (c10.f9429a == -1) {
                        for (C0770m c0770m : list) {
                            if (c0770m.f12218d == 5) {
                                c0770m.f12218d = 6;
                            } else {
                                c0770m.f12218d = 2;
                            }
                        }
                    } else {
                        for (C0770m c0770m2 : list) {
                            c0770m2.f12218d = 6;
                            c0770m2.f12222u = c10;
                        }
                    }
                    c0771n3.p(c0764g3);
                    break;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        C0771n c0771n4 = (C0771n) this.f3832d;
                        if (!hasNext) {
                            c0771n3.n(c0771n3.f12232f.F(c0764g3));
                            p2.b bVar = c0771n3.f12232f;
                            c0771n3.n(bVar);
                            c0771n3.r(bVar);
                            c0771n4.m(arrayList);
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                c0771n3.l((Runnable) arrayList2.get(i9));
                            }
                            break;
                        } else {
                            C0770m c0770m3 = (C0770m) it.next();
                            c0770m3.f12218d = 4;
                            arrayList.addAll(c0771n3.f12238n.c(c0770m3.f12223v, false, false, c0771n3.f12228b));
                            o5.s sVar = c0770m3.f12226y;
                            C0764g c0764g4 = c0770m3.f12215a;
                            arrayList2.add(new RunnableC0054c(23, c0770m3, new C0445b(new b5.g(c0771n4, c0764g4), o5.m.k(sVar))));
                            c0771n3.o(new g5.J(c0771n3, c0770m3.f12217c, l5.i.a(c0764g4)));
                        }
                    }
                }
        }
    }

    @Override // w7.a
    public Object get() {
        return new e3.j((Executor) ((w7.a) this.f3830b).get(), (f3.d) ((w7.a) this.f3831c).get(), (e3.c) ((p2.b) this.f3832d).get(), (g3.c) ((w7.a) this.f3833e).get());
    }

    public J4.k h() {
        Integer num = (Integer) this.f3830b;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (((Integer) this.f3831c) == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((J4.d) this.f3832d) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((J4.d) this.f3833e) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f3830b));
        }
        Integer num2 = (Integer) this.f3831c;
        int intValue = num2.intValue();
        J4.d dVar = (J4.d) this.f3832d;
        if (intValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (dVar == J4.d.f3792g) {
            if (intValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (dVar == J4.d.f3793h) {
            if (intValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (dVar == J4.d.f3794i) {
            if (intValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (dVar == J4.d.f3795j) {
            if (intValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (dVar != J4.d.f3796k) {
                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (intValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new J4.k(((Integer) this.f3830b).intValue(), ((Integer) this.f3831c).intValue(), (J4.d) this.f3833e, (J4.d) this.f3832d);
    }

    public SpannableString i() {
        if (((String) this.f3830b) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f3830b);
        ArrayList arrayList = (ArrayList) this.f3831c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                io.flutter.view.k kVar = (io.flutter.view.k) it.next();
                int d4 = B.j.d(kVar.f12993c);
                if (d4 == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), kVar.f12991a, kVar.f12992b, 0);
                } else if (d4 == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((io.flutter.view.i) kVar).f12990d)), kVar.f12991a, kVar.f12992b, 0);
                }
            }
        }
        String str = (String) this.f3833e;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f3833e), 0, ((String) this.f3830b).length(), 0);
        }
        String str2 = (String) this.f3832d;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f3832d)), 0, ((String) this.f3830b).length(), 0);
        }
        return spannableString;
    }

    public d5.i j(int i9, int i10) {
        if (i10 == 0) {
            return d5.h.f11452a;
        }
        Map map = (Map) this.f3831c;
        List list = (List) this.f3830b;
        if (i10 == 1) {
            Object obj = list.get(i9);
            return new d5.g(obj, map.get(obj), null, null);
        }
        int i11 = i10 / 2;
        int i12 = i9 + i11;
        d5.i j9 = j(i9, i11);
        d5.i j10 = j(i12 + 1, i11);
        Object obj2 = list.get(i12);
        return new d5.g(obj2, map.get(obj2), j9, j10);
    }

    public void m(int i9, int i10, int i11) {
        d5.i j9 = j(i11 + 1, i10 - 1);
        Object obj = ((List) this.f3830b).get(i11);
        Map map = (Map) this.f3831c;
        d5.k jVar = i9 == 1 ? new d5.j(obj, map.get(obj), null, j9) : new d5.g(obj, map.get(obj), null, j9);
        if (((d5.k) this.f3832d) == null) {
            this.f3832d = jVar;
            this.f3833e = jVar;
        } else {
            ((d5.k) this.f3833e).r(jVar);
            this.f3833e = jVar;
        }
    }

    @Override // k3.InterfaceC0912g
    public Object n(IBinder iBinder) {
        Bundle zze = zze.zzb(iBinder).zze((Account) this.f3831c, (String) this.f3830b, (Bundle) this.f3832d);
        if (zze != null) {
            return AbstractC0909d.c((Context) this.f3833e, zze);
        }
        throw new IOException("Service call returned null");
    }

    public void o(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((C1432j) this.f3831c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i9 = 0; i9 < size; i9++) {
                o(arrayList2.get(i9), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(B7.c cVar) {
        C0496i c0496i;
        int i9;
        B b9;
        C0484c c0484c;
        if (cVar instanceof C0496i) {
            c0496i = (C0496i) cVar;
            int i10 = c0496i.f9638d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0496i.f9638d = i10 - Integer.MIN_VALUE;
                Object obj = c0496i.f9636b;
                A7.a aVar = A7.a.f168a;
                i9 = c0496i.f9638d;
                if (i9 != 0) {
                    p8.a.B(obj);
                    List list = (List) this.f3832d;
                    C0468N c0468n = (C0468N) this.f3833e;
                    if (list == null || list.isEmpty()) {
                        c0496i.f9635a = this;
                        c0496i.f9638d = 1;
                        obj = C0468N.f(c0468n, false, c0496i);
                        if (obj != aVar) {
                            b9 = this;
                            c0484c = (C0484c) obj;
                        }
                    } else {
                        C0493g0 g2 = c0468n.g();
                        C0502l c0502l = new C0502l(c0468n, this, null);
                        c0496i.f9635a = this;
                        c0496i.f9638d = 2;
                        obj = g2.b(c0502l, c0496i);
                        if (obj != aVar) {
                            b9 = this;
                            c0484c = (C0484c) obj;
                        }
                    }
                    return aVar;
                }
                if (i9 == 1) {
                    b9 = c0496i.f9635a;
                    p8.a.B(obj);
                    c0484c = (C0484c) obj;
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b9 = c0496i.f9635a;
                    p8.a.B(obj);
                    c0484c = (C0484c) obj;
                }
                ((C0468N) b9.f3833e).f9551u.A(c0484c);
                return C1502k.f17666a;
            }
        }
        c0496i = new C0496i(this, cVar);
        Object obj2 = c0496i.f9636b;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0496i.f9638d;
        if (i9 != 0) {
        }
        ((C0468N) b9.f3833e).f9551u.A(c0484c);
        return C1502k.f17666a;
    }

    public File r(Context context) {
        ((i4.e) this.f3831c).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public boolean s(Context context) {
        if (((Boolean) this.f3832d) == null) {
            this.f3832d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f3831c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f3832d).booleanValue();
    }

    public boolean t(Context context) {
        if (((Boolean) this.f3831c) == null) {
            this.f3831c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f3831c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f3831c).booleanValue();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f3829a) {
            case 12:
                RecaptchaAction recaptchaAction = (RecaptchaAction) this.f3831c;
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f3832d;
                String str = (String) this.f3830b;
                C0340s c0340s = (C0340s) this.f3833e;
                if (task.isSuccessful()) {
                    return Tasks.forResult(task.getResult());
                }
                Exception exception = task.getException();
                com.google.android.gms.common.internal.D.g(exception);
                if (!zzaei.zzd(exception)) {
                    Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction) + "with exception - " + exception.getMessage());
                    return Tasks.forException(exception);
                }
                if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                    Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(recaptchaAction)));
                }
                if (firebaseAuth.n() == null) {
                    com.google.crypto.tink.internal.r rVar = new com.google.crypto.tink.internal.r(firebaseAuth.f10922a, firebaseAuth);
                    synchronized (firebaseAuth) {
                        firebaseAuth.l = rVar;
                    }
                }
                com.google.crypto.tink.internal.r n2 = firebaseAuth.n();
                return n2.q(str, Boolean.FALSE, recaptchaAction).continueWithTask(c0340s).continueWithTask(new B(str, n2, recaptchaAction, c0340s, 13));
            default:
                if (task.isSuccessful()) {
                    return task;
                }
                Exception exception2 = task.getException();
                com.google.android.gms.common.internal.D.g(exception2);
                if (!zzaei.zzc(exception2)) {
                    return task;
                }
                boolean isLoggable = Log.isLoggable("RecaptchaCallWrapper", 4);
                String str2 = (String) this.f3830b;
                if (isLoggable) {
                    Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + str2);
                }
                return ((com.google.crypto.tink.internal.r) this.f3831c).q(str2, Boolean.TRUE, (RecaptchaAction) this.f3832d).continueWithTask((C0340s) this.f3833e);
        }
    }

    public void u(String str, Object... objArr) {
        String format = String.format(Locale.US, str, objArr);
        if (((D4.B) this.f3833e) != null) {
            FlutterJNI.lambda$loadLibrary$0(format);
        }
    }

    public void v(com.google.crypto.tink.internal.c cVar) {
        cVar.getClass();
        com.google.crypto.tink.internal.t tVar = new com.google.crypto.tink.internal.t(com.google.crypto.tink.internal.r.class, cVar.f10752a);
        HashMap hashMap = (HashMap) this.f3831c;
        if (!hashMap.containsKey(tVar)) {
            hashMap.put(tVar, cVar);
            return;
        }
        com.google.crypto.tink.internal.c cVar2 = (com.google.crypto.tink.internal.c) hashMap.get(tVar);
        if (cVar2.equals(cVar) && cVar.equals(cVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + tVar);
    }

    public void w(com.google.crypto.tink.internal.e eVar) {
        com.google.crypto.tink.internal.u uVar = new com.google.crypto.tink.internal.u(eVar.f10754a, com.google.crypto.tink.internal.r.class);
        HashMap hashMap = (HashMap) this.f3830b;
        if (!hashMap.containsKey(uVar)) {
            hashMap.put(uVar, eVar);
            return;
        }
        com.google.crypto.tink.internal.e eVar2 = (com.google.crypto.tink.internal.e) hashMap.get(uVar);
        if (eVar2.equals(eVar) && eVar.equals(eVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + uVar);
    }

    public void x(com.google.crypto.tink.internal.m mVar) {
        mVar.getClass();
        com.google.crypto.tink.internal.t tVar = new com.google.crypto.tink.internal.t(com.google.crypto.tink.internal.s.class, mVar.f10768a);
        HashMap hashMap = (HashMap) this.f3833e;
        if (!hashMap.containsKey(tVar)) {
            hashMap.put(tVar, mVar);
            return;
        }
        com.google.crypto.tink.internal.m mVar2 = (com.google.crypto.tink.internal.m) hashMap.get(tVar);
        if (mVar2.equals(mVar) && mVar.equals(mVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + tVar);
    }

    @Override // x1.l
    public int y() {
        switch (this.f3829a) {
        }
        return 2;
    }

    public void z(com.google.crypto.tink.internal.n nVar) {
        com.google.crypto.tink.internal.u uVar = new com.google.crypto.tink.internal.u(nVar.f10769a, com.google.crypto.tink.internal.s.class);
        HashMap hashMap = (HashMap) this.f3832d;
        if (!hashMap.containsKey(uVar)) {
            hashMap.put(uVar, nVar);
            return;
        }
        com.google.crypto.tink.internal.n nVar2 = (com.google.crypto.tink.internal.n) hashMap.get(uVar);
        if (nVar2.equals(nVar) && nVar.equals(nVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + uVar);
    }

    public /* synthetic */ B(C0771n c0771n, C0764g c0764g, Object obj, Object obj2, int i9) {
        this.f3829a = i9;
        this.f3833e = c0771n;
        this.f3830b = c0764g;
        this.f3831c = obj;
        this.f3832d = obj2;
    }

    public /* synthetic */ B(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f3829a = i9;
        this.f3830b = obj;
        this.f3831c = obj2;
        this.f3832d = obj3;
        this.f3833e = obj4;
    }

    public /* synthetic */ B(Object obj, String str, Object obj2, Object obj3, int i9) {
        this.f3829a = i9;
        this.f3831c = obj;
        this.f3830b = str;
        this.f3832d = obj2;
        this.f3833e = obj3;
    }

    public B(Q7.C c3, S7.p pVar, C0465K c0465k) {
        this.f3829a = 19;
        this.f3830b = c3;
        this.f3831c = c0465k;
        this.f3832d = S7.j.a(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, null, 6);
        this.f3833e = new androidx.lifecycle.G(1);
        InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) c3.a().get(Q7.B.f5504b);
        if (interfaceC0226g0 != null) {
            interfaceC0226g0.invokeOnCompletion(new R7.d(2, pVar, this));
        }
    }

    public B(com.google.crypto.tink.internal.v vVar) {
        this.f3829a = 21;
        this.f3830b = new HashMap(vVar.f10787a);
        this.f3831c = new HashMap(vVar.f10788b);
        this.f3832d = new HashMap(vVar.f10789c);
        this.f3833e = new HashMap(vVar.f10790d);
    }

    public B(List list) {
        int i9;
        this.f3829a = 6;
        this.f3830b = new C1521p();
        this.f3831c = new C1521p();
        F1.a aVar = new F1.a();
        this.f3832d = aVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = AbstractC1527v.f17731a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                aVar.f2228d = new int[split.length];
                for (int i10 = 0; i10 < split.length; i10++) {
                    int[] iArr = aVar.f2228d;
                    try {
                        i9 = Integer.parseInt(split[i10].trim(), 16);
                    } catch (RuntimeException unused) {
                        i9 = 0;
                    }
                    iArr[i10] = i9;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length == 2) {
                    try {
                        aVar.f2229e = Integer.parseInt(split2[0]);
                        aVar.f2230f = Integer.parseInt(split2[1]);
                        aVar.f2226b = true;
                    } catch (RuntimeException e9) {
                        AbstractC1506a.B("VobsubParser", "Parsing IDX failed", e9);
                    }
                }
            }
        }
    }

    public B(Typeface typeface, C0778b c0778b) {
        int i9;
        int i10;
        int i11;
        int i12;
        this.f3829a = 24;
        this.f3833e = typeface;
        this.f3830b = c0778b;
        this.f3832d = new C0745r(1024);
        int a2 = c0778b.a(6);
        if (a2 != 0) {
            int i13 = a2 + c0778b.f6613a;
            i9 = ((ByteBuffer) c0778b.f6616d).getInt(((ByteBuffer) c0778b.f6616d).getInt(i13) + i13);
        } else {
            i9 = 0;
        }
        this.f3831c = new char[i9 * 2];
        int a4 = c0778b.a(6);
        if (a4 != 0) {
            int i14 = a4 + c0778b.f6613a;
            i10 = ((ByteBuffer) c0778b.f6616d).getInt(((ByteBuffer) c0778b.f6616d).getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            C0748u c0748u = new C0748u(this, i15);
            C0777a b9 = c0748u.b();
            int a6 = b9.a(4);
            Character.toChars(a6 != 0 ? ((ByteBuffer) b9.f6616d).getInt(a6 + b9.f6613a) : 0, (char[]) this.f3831c, i15 * 2);
            C0777a b10 = c0748u.b();
            int a9 = b10.a(16);
            if (a9 != 0) {
                int i16 = a9 + b10.f6613a;
                i11 = ((ByteBuffer) b10.f6616d).getInt(((ByteBuffer) b10.f6616d).getInt(i16) + i16);
            } else {
                i11 = 0;
            }
            B2.x.b("invalid metadata codepoint length", i11 > 0);
            C0777a b11 = c0748u.b();
            int a10 = b11.a(16);
            if (a10 != 0) {
                int i17 = a10 + b11.f6613a;
                i12 = ((ByteBuffer) b11.f6616d).getInt(((ByteBuffer) b11.f6616d).getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            ((C0745r) this.f3832d).a(c0748u, 0, i12 - 1);
        }
    }

    public B(int i9) {
        this.f3829a = i9;
        switch (i9) {
            case 1:
                this.f3830b = new C1521p();
                this.f3831c = new C1521p();
                this.f3832d = new A1.a();
                break;
            case 5:
                Random random = new Random();
                this.f3832d = new HashMap();
                this.f3833e = random;
                this.f3830b = new HashMap();
                this.f3831c = new HashMap();
                break;
            case 7:
                this.f3830b = new B.f(10);
                this.f3831c = new C1432j(0);
                this.f3832d = new ArrayList();
                this.f3833e = new HashSet();
                break;
            case 10:
                this.f3830b = new C1427e(0);
                this.f3831c = new SparseArray();
                this.f3832d = new C1429g();
                this.f3833e = new C1427e(0);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                i4.e eVar = new i4.e(23);
                C1563d c1563d = new C1563d(22);
                this.f3830b = new HashSet();
                this.f3831c = eVar;
                this.f3832d = c1563d;
                break;
            case 21:
                this.f3830b = new HashMap();
                this.f3831c = new HashMap();
                this.f3832d = new HashMap();
                this.f3833e = new HashMap();
                break;
            default:
                this.f3830b = null;
                this.f3831c = null;
                this.f3832d = null;
                this.f3833e = new ArrayDeque();
                break;
        }
    }

    public B(List list, Map map) {
        this.f3829a = 22;
        this.f3830b = list;
        this.f3831c = map;
    }

    public B(C0468N c0468n, List list) {
        this.f3829a = 18;
        this.f3833e = c0468n;
        this.f3830b = new Z7.d();
        this.f3831c = Q7.E.a();
        this.f3832d = y7.g.c0(list);
    }

    public B(String str, String[] strArr, String str2, Y6.n nVar) {
        this.f3829a = 15;
        this.f3830b = str;
        this.f3831c = strArr;
        this.f3833e = str2;
        this.f3832d = nVar;
    }

    public B(t0 t0Var, boolean[] zArr) {
        this.f3829a = 9;
        this.f3830b = t0Var;
        this.f3831c = zArr;
        int i9 = t0Var.f6166a;
        this.f3832d = new boolean[i9];
        this.f3833e = new boolean[i9];
    }
}
