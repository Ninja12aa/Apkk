package n;

import B.C0033v;
import B.InterfaceC0031t;
import D.C0090k0;
import D.D;
import G4.t;
import G4.v;
import J3.c;
import Y2.AbstractC0572x0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import android.util.AttributeSet;
import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.J1;
import i.AbstractC1449a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;
import u.C1751C;
import v.C1792a;
import v.C1806o;

/* renamed from: n.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1610n implements p5.b {

    /* renamed from: a, reason: collision with root package name */
    public int f11189a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11190b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11191c;

    /* renamed from: d, reason: collision with root package name */
    public Object f11192d;

    /* renamed from: e, reason: collision with root package name */
    public Object f11193e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11194f;

    public C1610n(r5.b json, s5.k kVar, b0.a aVar, o5.d descriptor) {
        kotlin.jvm.internal.l.f(json, "json");
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f11190b = json;
        this.f11191c = kVar;
        this.f11192d = aVar;
        this.f11189a = -1;
        S3.e eVar = json.f11704a;
        this.f11193e = eVar;
        this.f11194f = eVar.f3052b ? null : new s5.f(descriptor);
    }

    @Override // p5.b
    public C1610n a(o5.d descriptor) {
        byte b2;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        r5.b bVar = (r5.b) this.f11190b;
        s5.k g2 = s5.h.g(descriptor, bVar);
        b0.a aVar = (b0.a) this.f11192d;
        B4.a aVar2 = (B4.a) aVar.f6312V;
        int i5 = aVar2.f388b + 1;
        aVar2.f388b = i5;
        Object[] objArr = (Object[]) aVar2.f389c;
        if (i5 == objArr.length) {
            int i6 = i5 * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i6);
            kotlin.jvm.internal.l.e(copyOf, "copyOf(...)");
            aVar2.f389c = copyOf;
            int[] copyOf2 = Arrays.copyOf((int[]) aVar2.f390d, i6);
            kotlin.jvm.internal.l.e(copyOf2, "copyOf(...)");
            aVar2.f390d = copyOf2;
        }
        ((Object[]) aVar2.f389c)[i5] = descriptor;
        aVar.e(g2.f11771S);
        int i7 = aVar.f6310T;
        while (true) {
            int n4 = aVar.n(i7);
            b2 = 10;
            if (n4 == -1) {
                aVar.f6310T = n4;
                break;
            }
            char charAt = ((String) aVar.f6314X).charAt(n4);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                aVar.f6310T = n4;
                b2 = s5.h.b(charAt);
                break;
            }
            i7 = n4 + 1;
        }
        if (b2 != 4) {
            int ordinal = g2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new C1610n(bVar, g2, aVar, descriptor) : (((s5.k) this.f11191c) == g2 && bVar.f11704a.f3052b) ? this : new C1610n(bVar, g2, aVar, descriptor);
        }
        b0.a.k(aVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    @Override // p5.b
    public long b() {
        return ((b0.a) this.f11192d).f();
    }

    @Override // p5.b
    public boolean c() {
        boolean z2;
        boolean z6;
        b0.a aVar = (b0.a) this.f11192d;
        int o6 = aVar.o();
        String str = (String) aVar.f6314X;
        if (o6 == str.length()) {
            b0.a.k(aVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(o6) == '\"') {
            o6++;
            z2 = true;
        } else {
            z2 = false;
        }
        int n4 = aVar.n(o6);
        if (n4 >= str.length() || n4 == -1) {
            b0.a.k(aVar, "EOF", 0, 6);
            throw null;
        }
        int i5 = n4 + 1;
        int charAt = str.charAt(n4) | ' ';
        if (charAt == 102) {
            aVar.c(i5, "alse");
            z6 = false;
        } else {
            if (charAt != 116) {
                b0.a.k(aVar, "Expected valid boolean literal prefix, but had '" + aVar.h() + '\'', 0, 6);
                throw null;
            }
            aVar.c(i5, "rue");
            z6 = true;
        }
        if (!z2) {
            return z6;
        }
        if (aVar.f6310T == str.length()) {
            b0.a.k(aVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(aVar.f6310T) == '\"') {
            aVar.f6310T++;
            return z6;
        }
        b0.a.k(aVar, "Expected closing quotation mark", 0, 6);
        throw null;
    }

    @Override // p5.b
    public boolean d() {
        s5.f fVar = (s5.f) this.f11194f;
        if (!(fVar != null ? fVar.f11758b : false)) {
            b0.a aVar = (b0.a) this.f11192d;
            int n4 = aVar.n(aVar.o());
            String str = (String) aVar.f6314X;
            int length = str.length() - n4;
            boolean z2 = false;
            if (length >= 4 && n4 != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 < 4) {
                        if ("null".charAt(i5) != str.charAt(n4 + i5)) {
                            break;
                        }
                        i5++;
                    } else if (length <= 4 || s5.h.b(str.charAt(n4 + 4)) != 0) {
                        aVar.f6310T = n4 + 4;
                        z2 = true;
                    }
                }
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    @Override // p5.b
    public int e() {
        b0.a aVar = (b0.a) this.f11192d;
        long f6 = aVar.f();
        int i5 = (int) f6;
        if (f6 == i5) {
            return i5;
        }
        b0.a.k(aVar, "Failed to parse int for input '" + f6 + '\'', 0, 6);
        throw null;
    }

    @Override // p5.b
    public String f() {
        ((S3.e) this.f11193e).getClass();
        return ((b0.a) this.f11192d).g();
    }

    @Override // p5.b
    public double g() {
        b0.a aVar = (b0.a) this.f11192d;
        String h6 = aVar.h();
        try {
            double parseDouble = Double.parseDouble(h6);
            ((r5.b) this.f11190b).f11704a.getClass();
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return parseDouble;
            }
            b0.a.k(aVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            b0.a.k(aVar, "Failed to parse type 'double' for input '" + h6 + '\'', 0, 6);
            throw null;
        }
    }

    @Override // p5.b
    public Object h(m5.a deserializer) {
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        try {
            return deserializer.deserialize(this);
        } catch (m5.b e6) {
            String message = e6.getMessage();
            kotlin.jvm.internal.l.c(message);
            if (a5.o.c(message, "at path")) {
                throw e6;
            }
            throw new m5.b(e6.f11000S, e6.getMessage() + " at path: " + ((B4.a) ((b0.a) this.f11192d).f6312V).f(), e6);
        }
    }

    public void i() {
        View view = (View) this.f11190b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((H1.E) this.f11192d) != null) {
                if (((H1.E) this.f11194f) == null) {
                    this.f11194f = new H1.E();
                }
                H1.E e6 = (H1.E) this.f11194f;
                e6.f1833c = null;
                e6.f1832b = false;
                e6.f1834d = null;
                e6.f1831a = false;
                Field field = w0.I.f12291a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    e6.f1832b = true;
                    e6.f1833c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    e6.f1831a = true;
                    e6.f1834d = backgroundTintMode;
                }
                if (e6.f1832b || e6.f1831a) {
                    C1611o.c(background, e6, view.getDrawableState());
                    return;
                }
            }
            H1.E e7 = (H1.E) this.f11193e;
            if (e7 != null) {
                C1611o.c(background, e7, view.getDrawableState());
                return;
            }
            H1.E e8 = (H1.E) this.f11192d;
            if (e8 != null) {
                C1611o.c(background, e8, view.getDrawableState());
            }
        }
    }

    public int j(final o5.d descriptor) {
        char c6;
        Object invoke;
        char c7;
        Object obj;
        char c8;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        s5.k kVar = (s5.k) this.f11191c;
        int ordinal = kVar.ordinal();
        b0.a aVar = (b0.a) this.f11192d;
        int i5 = 0;
        r7 = false;
        boolean z2 = false;
        final r5.b json = (r5.b) this.f11190b;
        int i6 = -1;
        if (ordinal == 0) {
            boolean p6 = aVar.p();
            boolean b2 = aVar.b();
            s5.f fVar = (s5.f) this.f11194f;
            if (b2) {
                ((S3.e) this.f11193e).getClass();
                String string = aVar.d();
                aVar.e(':');
                kotlin.jvm.internal.l.f(descriptor, "<this>");
                kotlin.jvm.internal.l.f(json, "json");
                kotlin.jvm.internal.l.f(string, "name");
                S3.e eVar = json.f11704a;
                eVar.getClass();
                s5.h.f(descriptor, json);
                int a3 = descriptor.a(string);
                i6 = -3;
                if (a3 == -3 && eVar.f3053c) {
                    s5.i iVar = s5.h.f11761a;
                    R4.a aVar2 = new R4.a() { // from class: s5.g
                        @Override // R4.a
                        public final Object invoke() {
                            String[] names;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            r5.b bVar = json;
                            bVar.f11704a.getClass();
                            o5.d dVar = o5.d.this;
                            h.f(dVar, bVar);
                            int d4 = dVar.d();
                            for (int i7 = 0; i7 < d4; i7++) {
                                List h6 = dVar.h(i7);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : h6) {
                                    if (obj2 instanceof r5.d) {
                                        arrayList.add(obj2);
                                    }
                                }
                                r5.d dVar2 = (r5.d) (arrayList.size() == 1 ? arrayList.get(0) : null);
                                if (dVar2 != null && (names = dVar2.names()) != null) {
                                    for (String str : names) {
                                        String str2 = l.a(dVar.c(), o5.e.f11448c) ? "enum value" : "property";
                                        if (linkedHashMap.containsKey(str)) {
                                            String message = "The suggested name '" + str + "' for " + str2 + ' ' + dVar.e(i7) + " is already one of the names for " + str2 + ' ' + dVar.e(((Number) v.a(linkedHashMap, str)).intValue()) + " in " + dVar;
                                            l.f(message, "message");
                                            throw new m5.d(message);
                                        }
                                        linkedHashMap.put(str, Integer.valueOf(i7));
                                    }
                                }
                            }
                            return linkedHashMap.isEmpty() ? t.f1730S : linkedHashMap;
                        }
                    };
                    O1.b bVar = json.f11706c;
                    bVar.getClass();
                    bVar.getClass();
                    kotlin.jvm.internal.l.f(descriptor, "descriptor");
                    Map map = (Map) bVar.f2806a.get(descriptor);
                    Object obj2 = map != null ? map.get(iVar) : null;
                    Object obj3 = obj2 != null ? obj2 : null;
                    if (obj3 != null) {
                        invoke = obj3;
                        c8 = 6;
                    } else {
                        invoke = aVar2.invoke();
                        ConcurrentHashMap concurrentHashMap = bVar.f2806a;
                        Object obj4 = concurrentHashMap.get(descriptor);
                        if (obj4 == null) {
                            c7 = 6;
                            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(descriptor, concurrentHashMap2);
                            obj = concurrentHashMap2;
                        } else {
                            c7 = 6;
                            obj = obj4;
                        }
                        ((Map) obj).put(iVar, invoke);
                        c8 = c7;
                    }
                    Integer num = (Integer) ((Map) invoke).get(string);
                    c6 = c8;
                    if (num != null) {
                        i6 = num.intValue();
                        c6 = c8;
                    }
                } else {
                    c6 = 6;
                    i6 = a3;
                }
                if (i6 == -3) {
                    String obj5 = ((String) aVar.f6314X).subSequence(0, aVar.f6310T).toString();
                    int d4 = (c6 & 2) != 0 ? a5.o.d(obj5) : 0;
                    kotlin.jvm.internal.l.f(obj5, "<this>");
                    kotlin.jvm.internal.l.f(string, "string");
                    aVar.j(obj5.lastIndexOf(string, d4), "Encountered an unknown key '" + string + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
                if (fVar != null) {
                    q5.d dVar = fVar.f11757a;
                    if (i6 < 64) {
                        dVar.f11555c |= 1 << i6;
                    } else {
                        int i7 = (i6 >>> 6) - 1;
                        long[] jArr = dVar.f11556d;
                        jArr[i7] = jArr[i7] | (1 << (i6 & 63));
                    }
                }
            } else {
                if (p6) {
                    json.f11704a.getClass();
                    s5.h.d(aVar, "object");
                    throw null;
                }
                if (fVar != null) {
                    q5.d dVar2 = fVar.f11757a;
                    o5.d dVar3 = dVar2.f11553a;
                    int d6 = dVar3.d();
                    while (true) {
                        long j = dVar2.f11555c;
                        long j6 = -1;
                        s5.e eVar2 = dVar2.f11554b;
                        if (j != -1) {
                            int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                            dVar2.f11555c |= 1 << numberOfTrailingZeros;
                            if (((Boolean) eVar2.invoke(dVar3, Integer.valueOf(numberOfTrailingZeros))).booleanValue()) {
                                i6 = numberOfTrailingZeros;
                                break;
                            }
                        } else if (d6 > 64) {
                            long[] jArr2 = dVar2.f11556d;
                            int length = jArr2.length;
                            loop1: while (i5 < length) {
                                int i8 = i5 + 1;
                                int i9 = i8 * 64;
                                long j7 = j6;
                                long j8 = jArr2[i5];
                                while (j8 != j7) {
                                    s5.e eVar3 = eVar2;
                                    int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j8);
                                    j8 |= 1 << numberOfTrailingZeros2;
                                    i6 = numberOfTrailingZeros2 + i9;
                                    if (((Boolean) eVar3.invoke(dVar3, Integer.valueOf(i6))).booleanValue()) {
                                        jArr2[i5] = j8;
                                        break loop1;
                                    }
                                    eVar2 = eVar3;
                                }
                                jArr2[i5] = j8;
                                i5 = i8;
                                j6 = j7;
                            }
                        }
                    }
                }
                i6 = -1;
            }
        } else if (ordinal != 2) {
            boolean p7 = aVar.p();
            if (aVar.b()) {
                int i10 = this.f11189a;
                if (i10 != -1 && !p7) {
                    b0.a.k(aVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i6 = i10 + 1;
                this.f11189a = i6;
            } else if (p7) {
                json.f11704a.getClass();
                s5.h.d(aVar, "array");
                throw null;
            }
        } else {
            int i11 = this.f11189a;
            boolean z6 = i11 % 2 != 0;
            if (!z6) {
                aVar.e(':');
            } else if (i11 != -1) {
                z2 = aVar.p();
            }
            if (aVar.b()) {
                if (z6) {
                    if (this.f11189a == -1) {
                        int i12 = aVar.f6310T;
                        if (z2) {
                            b0.a.k(aVar, "Unexpected leading comma", i12, 4);
                            throw null;
                        }
                    } else {
                        int i13 = aVar.f6310T;
                        if (!z2) {
                            b0.a.k(aVar, "Expected comma after the key-value pair", i13, 4);
                            throw null;
                        }
                    }
                }
                i6 = this.f11189a + 1;
                this.f11189a = i6;
            } else if (z2) {
                json.f11704a.getClass();
                s5.h.d(aVar, "object");
                throw null;
            }
        }
        if (kVar != s5.k.f11767W) {
            B4.a aVar3 = (B4.a) aVar.f6312V;
            ((int[]) aVar3.f390d)[aVar3.f388b] = i6;
        }
        return i6;
    }

    public int k(o5.d descriptor, int i5) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return e();
    }

    public long l(o5.d descriptor, int i5) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return b();
    }

    public Object m(o5.d descriptor, int i5, m5.a deserializer, Object obj) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        if (deserializer.getDescriptor().g() || d()) {
            return h(deserializer);
        }
        return null;
    }

    public Object n(o5.d descriptor, int i5, m5.a deserializer, Object obj) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        boolean z2 = ((s5.k) this.f11191c) == s5.k.f11767W && (i5 & 1) == 0;
        B4.a aVar = (B4.a) ((b0.a) this.f11192d).f6312V;
        if (z2) {
            int[] iArr = (int[]) aVar.f390d;
            int i6 = aVar.f388b;
            if (iArr[i6] == -2) {
                ((Object[]) aVar.f389c)[i6] = s5.i.f11762a;
            }
        }
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(deserializer, "deserializer");
        Object h6 = h(deserializer);
        if (z2) {
            int[] iArr2 = (int[]) aVar.f390d;
            int i7 = aVar.f388b;
            if (iArr2[i7] != -2) {
                int i8 = i7 + 1;
                aVar.f388b = i8;
                Object[] objArr = (Object[]) aVar.f389c;
                if (i8 == objArr.length) {
                    int i9 = i8 * 2;
                    Object[] copyOf = Arrays.copyOf(objArr, i9);
                    kotlin.jvm.internal.l.e(copyOf, "copyOf(...)");
                    aVar.f389c = copyOf;
                    int[] copyOf2 = Arrays.copyOf((int[]) aVar.f390d, i9);
                    kotlin.jvm.internal.l.e(copyOf2, "copyOf(...)");
                    aVar.f390d = copyOf2;
                }
            }
            Object[] objArr2 = (Object[]) aVar.f389c;
            int i10 = aVar.f388b;
            objArr2[i10] = h6;
            ((int[]) aVar.f390d)[i10] = -2;
        }
        return h6;
    }

    public String o(o5.d descriptor, int i5) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return f();
    }

    public void p(o5.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        r5.b bVar = (r5.b) this.f11190b;
        bVar.f11704a.getClass();
        b0.a aVar = (b0.a) this.f11192d;
        if (aVar.p()) {
            bVar.f11704a.getClass();
            s5.h.d(aVar, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            throw null;
        }
        aVar.e(((s5.k) this.f11191c).f11772T);
        B4.a aVar2 = (B4.a) aVar.f6312V;
        int i5 = aVar2.f388b;
        int[] iArr = (int[]) aVar2.f390d;
        if (iArr[i5] == -2) {
            iArr[i5] = -1;
            aVar2.f388b = i5 - 1;
        }
        int i6 = aVar2.f388b;
        if (i6 != -1) {
            aVar2.f388b = i6 - 1;
        }
    }

    public ArrayList q() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((HashSet) this.f11194f).iterator();
        while (it.hasNext()) {
            Set<String> set = (Set) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (final String str : set) {
                C1806o c1806o = (C1806o) this.f11190b;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new InterfaceC0031t() { // from class: z.a
                    @Override // B.InterfaceC0031t
                    public final List a(List list) {
                        String str2;
                        D d4;
                        Iterator it2 = list.iterator();
                        do {
                            boolean hasNext = it2.hasNext();
                            str2 = str;
                            if (!hasNext) {
                                throw new IllegalArgumentException(AbstractC1781v.d("No camera can be find for id: ", str2));
                            }
                            d4 = (D) it2.next();
                        } while (!str2.equals(((C1751C) c.x(d4).f2167T).f11848a));
                        return Collections.singletonList(d4);
                    }
                });
                try {
                    int intValue = ((Integer) c1806o.b(str).a(CameraCharacteristics.LENS_FACING)).intValue();
                    v0.e.g(intValue != -1, "The specified lens facing is invalid.");
                    linkedHashSet.add(new C0090k0(intValue));
                    arrayList2.add(new C0033v(linkedHashSet));
                } catch (C1792a e6) {
                    throw new RuntimeException(e6);
                }
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public String r(String str) {
        HashMap hashMap = (HashMap) this.f11192d;
        if (!hashMap.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) hashMap.get(str)) {
            Iterator it = ((ArrayList) this.f11193e).iterator();
            while (it.hasNext()) {
                if (str2.equals(((C1751C) J3.c.x((D.D) it.next()).f2167T).f11848a)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public void s(AttributeSet attributeSet, int i5) {
        ColorStateList f6;
        View view = (View) this.f11190b;
        Context context = view.getContext();
        int[] iArr = AbstractC1449a.f9976t;
        J1 h6 = J1.h(context, attributeSet, iArr, i5);
        TypedArray typedArray = (TypedArray) h6.f9191V;
        View view2 = (View) this.f11190b;
        w0.I.d(view2, view2.getContext(), iArr, attributeSet, (TypedArray) h6.f9191V, i5);
        try {
            if (typedArray.hasValue(0)) {
                this.f11189a = typedArray.getResourceId(0, -1);
                C1611o c1611o = (C1611o) this.f11191c;
                Context context2 = view.getContext();
                int i6 = this.f11189a;
                synchronized (c1611o) {
                    f6 = c1611o.f11197a.f(context2, i6);
                }
                if (f6 != null) {
                    u(f6);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(h6.d(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(K.c(typedArray.getInt(2, -1), null));
            }
            h6.j();
        } catch (Throwable th) {
            h6.j();
            throw th;
        }
    }

    public void t(int i5) {
        ColorStateList colorStateList;
        this.f11189a = i5;
        C1611o c1611o = (C1611o) this.f11191c;
        if (c1611o != null) {
            Context context = ((View) this.f11190b).getContext();
            synchronized (c1611o) {
                colorStateList = c1611o.f11197a.f(context, i5);
            }
        } else {
            colorStateList = null;
        }
        u(colorStateList);
        i();
    }

    public void u(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((H1.E) this.f11192d) == null) {
                this.f11192d = new H1.E();
            }
            H1.E e6 = (H1.E) this.f11192d;
            e6.f1833c = colorStateList;
            e6.f1832b = true;
        } else {
            this.f11192d = null;
        }
        i();
    }

    public void v(ColorStateList colorStateList) {
        if (((H1.E) this.f11193e) == null) {
            this.f11193e = new H1.E();
        }
        H1.E e6 = (H1.E) this.f11193e;
        e6.f1833c = colorStateList;
        e6.f1832b = true;
        i();
    }

    public void w(PorterDuff.Mode mode) {
        if (((H1.E) this.f11193e) == null) {
            this.f11193e = new H1.E();
        }
        H1.E e6 = (H1.E) this.f11193e;
        e6.f1834d = mode;
        e6.f1831a = true;
        i();
    }

    public C1610n(View view) {
        C1611o c1611o;
        this.f11189a = -1;
        this.f11190b = view;
        PorterDuff.Mode mode = C1611o.f11195b;
        synchronized (C1611o.class) {
            try {
                if (C1611o.f11196c == null) {
                    C1611o.b();
                }
                c1611o = C1611o.f11196c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f11191c = c1611o;
    }

    public C1610n(C1806o c1806o) {
        this.f11189a = 0;
        this.f11190b = c1806o;
        this.f11192d = new HashMap();
        this.f11194f = new HashSet();
        this.f11191c = new ArrayList();
        this.f11193e = new ArrayList();
        Set hashSet = new HashSet();
        try {
            hashSet = c1806o.f12234a.j();
        } catch (C1792a unused) {
            B5.a.c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList((Set) it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (AbstractC0572x0.a(str, c1806o) && AbstractC0572x0.a(str2, c1806o)) {
                        ((HashSet) this.f11194f).add(new HashSet(Arrays.asList(str, str2)));
                        HashMap hashMap = (HashMap) this.f11192d;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, new ArrayList());
                        }
                        if (!hashMap.containsKey(str2)) {
                            hashMap.put(str2, new ArrayList());
                        }
                        ((List) hashMap.get(str)).add((String) arrayList.get(1));
                        ((List) hashMap.get(str2)).add((String) arrayList.get(0));
                    }
                } catch (B.k0 unused2) {
                    B5.a.b("Camera2CameraCoordinator", AbstractC1781v.e("Concurrent camera id pair: (", str, ", ", str2, ") is not backward compatible"));
                }
            }
        }
    }
}
