package D0;

import D2.p;
import O0.A;
import O0.B;
import U.L;
import Y4.C0327e;
import Z6.r;
import a1.C0358j;
import a1.InterfaceC0359k;
import a7.C0363a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.View;
import android.widget.ImageView;
import b5.C0445b;
import com.google.android.gms.common.api.internal.AbstractC0552k;
import com.google.android.gms.internal.common.zzg;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import g5.C0764g;
import g5.I;
import j.AbstractC0847a;
import j5.AbstractC0877o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import k5.AbstractC0915b;
import l0.AbstractActivityC0918A;
import o4.C1035e;
import o5.s;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.utils.StringUtils;
import org.xmlpull.v1.XmlPullParserException;
import q.AbstractC1125m0;
import q.C1137t;
import r2.AbstractC1195i;
import u1.C1279b;
import v0.C1342E;
import v0.C1372o;
import w0.AbstractC1404c;
import x.C1427e;
import x4.AbstractC1444E;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.C1453N;
import x4.C1454O;
import x4.l0;
import x4.n0;
import x4.x0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class k implements D6.h, InterfaceC0359k {

    /* renamed from: a, reason: collision with root package name */
    public int f1284a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1285b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1286c;

    public k() {
        this.f1285b = Collections.synchronizedMap(new C1427e(0));
        this.f1284a = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x01df, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k g(Resources resources, int i9, Resources.Theme theme) {
        int next;
        float f9;
        int i10;
        float f10;
        float f11;
        Shader radialGradient;
        XmlResourceParser xml = resources.getXml(i9);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList b9 = K.c.b(resources, xml, asAttributeSet, theme);
                return new k((Shader) null, b9, b9.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray g2 = K.b.g(resources, theme, asAttributeSet, H.a.f2482e);
        float f12 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null) ? 0.0f : g2.getFloat(8, 0.0f);
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? g2.getFloat(9, 0.0f) : 0.0f;
        float f14 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? g2.getFloat(10, 0.0f) : 0.0f;
        float f15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? g2.getFloat(11, 0.0f) : 0.0f;
        float f16 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null) ? 0.0f : g2.getFloat(3, 0.0f);
        float f17 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? g2.getFloat(4, 0.0f) : 0.0f;
        int i11 = !(xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null) ? 0 : g2.getInt(2, 0);
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? g2.getColor(0, 0) : 0;
        boolean z8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? g2.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? g2.getColor(1, 0) : 0;
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
            f9 = f12;
            i10 = g2.getInt(6, 0);
        } else {
            f9 = f12;
            i10 = 0;
        }
        float f18 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? g2.getFloat(5, 0.0f) : 0.0f;
        g2.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f19 = f18;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f10 = f13;
            if (next2 == 1) {
                f11 = f14;
                break;
            }
            int depth2 = xml.getDepth();
            f11 = f14;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray g9 = K.b.g(resources, theme, asAttributeSet, H.a.f2483f);
                boolean hasValue = g9.hasValue(0);
                boolean hasValue2 = g9.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color4 = g9.getColor(0, 0);
                float f20 = g9.getFloat(1, 0.0f);
                g9.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f20));
            }
            f13 = f10;
            f14 = f11;
        }
        A0.l lVar = arrayList2.size() > 0 ? new A0.l(arrayList2, arrayList) : null;
        if (lVar == null) {
            lVar = z8 ? new A0.l(color, color2, color3) : new A0.l(color, color3);
        }
        if (i11 != 1) {
            if (i11 != 2) {
                radialGradient = new LinearGradient(f9, f10, f11, f15, (int[]) lVar.f50b, (float[]) lVar.f51c, i10 != 1 ? i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
            } else {
                radialGradient = new SweepGradient(f16, f17, (int[]) lVar.f50b, (float[]) lVar.f51c);
            }
        } else {
            if (f19 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            radialGradient = new RadialGradient(f16, f17, f19, (int[]) lVar.f50b, (float[]) lVar.f51c, i10 != 1 ? i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        }
        return new k(radialGradient, (ColorStateList) null, 0);
    }

    @Override // a1.InterfaceC0359k
    public void E() {
        byte[] bArr = AbstractC1527v.f17732b;
        C1521p c1521p = (C1521p) this.f1286c;
        c1521p.getClass();
        c1521p.H(bArr, bArr.length);
    }

    @Override // D6.h
    public void a(D6.f fVar) {
        ((Handler) this.f1286c).post(fVar.f1546b);
    }

    @Override // D6.h
    public void b() {
        HandlerThread handlerThread = (HandlerThread) this.f1285b;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f1285b = null;
            this.f1286c = null;
        }
    }

    public void d() {
        C0327e c0327e;
        ImageView imageView = (ImageView) this.f1285b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC1125m0.a(drawable);
        }
        if (drawable == null || (c0327e = (C0327e) this.f1286c) == null) {
            return;
        }
        C1137t.e(drawable, c0327e, imageView.getDrawableState());
    }

    public E5.b e() {
        if (StringUtils.EMPTY.isEmpty()) {
            return new E5.b((String) this.f1286c, ((Long) this.f1285b).longValue(), this.f1284a);
        }
        throw new IllegalStateException("Missing required properties:".concat(StringUtils.EMPTY));
    }

    public n0 f() {
        C1454O c1454o = (C1454O) this.f1286c;
        if (c1454o != null) {
            throw c1454o.a();
        }
        n0 e9 = n0.e(this.f1284a, (Object[]) this.f1285b, this);
        C1454O c1454o2 = (C1454O) this.f1286c;
        if (c1454o2 == null) {
            return e9;
        }
        throw c1454o2.a();
    }

    public p h(b5.l lVar) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        C0764g c0764g = lVar.f9448b;
        hashMap.put(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, c0764g.y() != null ? c0764g.y().f14664a : null);
        C0363a c0363a = lVar.f9447a;
        hashMap.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, ((s) c0363a.f8461b).m(c0764g).getValue());
        hashMap2.put("snapshot", hashMap);
        hashMap2.put("transactionKey", Integer.valueOf(this.f1284a));
        try {
            b5.m mVar = new b5.m((r) this.f1285b);
            new Handler(Looper.getMainLooper()).post(new Z4.d(15, mVar, hashMap2));
            Object await = Tasks.await(((TaskCompletionSource) mVar.f9451b).getTask());
            Objects.requireNonNull(await);
            Map map = (Map) await;
            Object obj = map.get("aborted");
            Objects.requireNonNull(obj);
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = map.get("exception");
            Objects.requireNonNull(obj2);
            boolean booleanValue2 = ((Boolean) obj2).booleanValue();
            if (!booleanValue && !booleanValue2) {
                Object obj3 = map.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                new I(c0764g).g(obj3);
                Object a2 = AbstractC0915b.a(obj3);
                AbstractC0877o.e(a2);
                c0363a.f8461b = ((s) c0363a.f8461b).f(c0764g, AbstractC1195i.a(a2, o5.k.f14683e));
                return new p(true, ((s) c0363a.f8461b).m(c0764g));
            }
            return new p(false, (s) null);
        } catch (Exception e9) {
            Log.e("firebase_database", "An unexpected exception occurred for a transaction.", e9);
            return new p(false, (s) null);
        }
    }

    public Object i(int i9) {
        SparseArray sparseArray;
        if (this.f1284a == -1) {
            this.f1284a = 0;
        }
        while (true) {
            int i10 = this.f1284a;
            sparseArray = (SparseArray) this.f1285b;
            if (i10 <= 0 || i9 >= sparseArray.keyAt(i10)) {
                break;
            }
            this.f1284a--;
        }
        while (this.f1284a < sparseArray.size() - 1 && i9 >= sparseArray.keyAt(this.f1284a + 1)) {
            this.f1284a++;
        }
        return sparseArray.valueAt(this.f1284a);
    }

    public int j() {
        int contentSensitivity;
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f1285b;
        int i9 = this.f1284a;
        View findViewById = abstractActivityC0918A.findViewById(i9);
        if (findViewById == null) {
            throw new IllegalArgumentException(U4.e.g("FlutterView with ID ", i9, "not found"));
        }
        contentSensitivity = findViewById.getContentSensitivity();
        return contentSensitivity;
    }

    public B k(int i9, String str, Map map, Uri uri) {
        O0.n nVar = (O0.n) this.f1286c;
        String str2 = nVar.f4900c;
        int i10 = this.f1284a;
        this.f1284a = i10 + 1;
        n nVar2 = new n(str2, i10, str);
        if (nVar.f4892A != null) {
            AbstractC1506a.j(nVar.f4907w);
            try {
                nVar2.k("Authorization", nVar.f4892A.b(nVar.f4907w, uri, i9));
            } catch (C1342E e9) {
                O0.n.a(nVar, new F0.b(e9));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            nVar2.k((String) entry.getKey(), (String) entry.getValue());
        }
        return new B(uri, i9, new O0.o(nVar2), StringUtils.EMPTY);
    }

    public boolean l() {
        ColorStateList colorStateList;
        return ((Shader) this.f1285b) == null && (colorStateList = (ColorStateList) this.f1286c) != null && colorStateList.isStateful();
    }

    public void m(AttributeSet attributeSet, int i9) {
        int resourceId;
        ImageView imageView = (ImageView) this.f1285b;
        Context context = imageView.getContext();
        int[] iArr = AbstractC0847a.f13281f;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, i9);
        L.l(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) z8.f14638b, i9);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) z8.f14638b;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC1404c.l(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC1125m0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(z8.t(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC1125m0.c(typedArray.getInt(3, -1), null));
            }
            z8.A();
        } catch (Throwable th) {
            z8.A();
            throw th;
        }
    }

    public void n(b5.c cVar, boolean z8, C0445b c0445b) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1286c;
        if (cVar != null) {
            taskCompletionSource.setException(g7.e.a(cVar));
            return;
        }
        if (c0445b != null) {
            P6.f fVar = new P6.f(c0445b);
            HashMap hashMap = new HashMap();
            hashMap.put("committed", Boolean.valueOf(z8));
            HashMap hashMap2 = fVar.f5346a;
            HashMap hashMap3 = new HashMap();
            fVar.f5346a = hashMap3;
            hashMap3.putAll(hashMap2);
            fVar.f5346a.putAll(hashMap);
            taskCompletionSource.setResult(fVar.f5346a);
        }
    }

    public void o(Object obj, Object obj2) {
        int i9 = (this.f1284a + 1) * 2;
        Object[] objArr = (Object[]) this.f1285b;
        if (i9 > objArr.length) {
            this.f1285b = Arrays.copyOf(objArr, AbstractC1444E.e(objArr.length, i9));
        }
        AbstractC1484t.c(obj, obj2);
        Object[] objArr2 = (Object[]) this.f1285b;
        int i10 = this.f1284a;
        int i11 = i10 * 2;
        objArr2[i11] = obj;
        objArr2[i11 + 1] = obj2;
        this.f1284a = i10 + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p() {
        AbstractC1506a.j((B) this.f1285b);
        O0.o oVar = ((B) this.f1285b).f4777c;
        HashMap hashMap = new HashMap();
        C1453N c1453n = oVar.f4911a;
        x0 it = ((l0) c1453n.f17511d.keySet()).iterator();
        while (true) {
            C1448I c1448i = (C1448I) it;
            if (!c1448i.hasNext()) {
                B b9 = (B) this.f1285b;
                q(k(b9.f4776b, ((O0.n) this.f1286c).f4908x, hashMap, b9.f4775a));
                return;
            }
            String str = (String) c1448i.next();
            if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                hashMap.put(str, (String) AbstractC1484t.j(c1453n.d(str)));
            }
        }
    }

    public void q(B b9) {
        String b10 = b9.f4777c.b("CSeq");
        b10.getClass();
        int parseInt = Integer.parseInt(b10);
        O0.n nVar = (O0.n) this.f1286c;
        AbstractC1506a.i(nVar.f4903f.get(parseInt) == null);
        nVar.f4903f.append(parseInt, b9);
        nVar.f4906v.b(A.f(b9));
        this.f1285b = b9;
    }

    public void r(int i9) {
        int contentSensitivity;
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f1285b;
        int i10 = this.f1284a;
        View findViewById = abstractActivityC0918A.findViewById(i10);
        if (findViewById == null) {
            throw new IllegalArgumentException(U4.e.g("FlutterView with ID ", i10, "not found"));
        }
        contentSensitivity = findViewById.getContentSensitivity();
        if (contentSensitivity == i9) {
            return;
        }
        findViewById.setContentSensitivity(i9);
        findViewById.invalidate();
    }

    public List s(CharSequence charSequence) {
        charSequence.getClass();
        C1279b c1279b = (C1279b) this.f1286c;
        c1279b.getClass();
        w4.g gVar = new w4.g(c1279b, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (gVar.hasNext()) {
            arrayList.add((String) gVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // D6.h
    public void start() {
        HandlerThread handlerThread = new HandlerThread("Sqflite", this.f1284a);
        this.f1285b = handlerThread;
        handlerThread.start();
        this.f1286c = new Handler(((HandlerThread) this.f1285b).getLooper());
    }

    public void t(String str, AbstractC0552k abstractC0552k) {
        Map map = (Map) this.f1285b;
        if (map.containsKey(str)) {
            StringBuilder sb = new StringBuilder(str.length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        map.put(str, abstractC0552k);
        if (this.f1284a > 0) {
            new zzg(Looper.getMainLooper()).post(new D6.m(this, abstractC0552k, str));
        }
    }

    @Override // a1.InterfaceC0359k
    public C0358j u(a1.n nVar, long j9) {
        long j10 = nVar.f8368d;
        int min = (int) Math.min(112800, nVar.f8367c - j10);
        C1521p c1521p = (C1521p) this.f1286c;
        c1521p.G(min);
        nVar.t(c1521p.f17717a, 0, min, false);
        int i9 = c1521p.f17719c;
        long j11 = -1;
        long j12 = -1;
        long j13 = -9223372036854775807L;
        while (c1521p.a() >= 188) {
            byte[] bArr = c1521p.f17717a;
            int i10 = c1521p.f17718b;
            while (i10 < i9 && bArr[i10] != 71) {
                i10++;
            }
            int i11 = i10 + 188;
            if (i11 > i9) {
                break;
            }
            long E8 = E2.e.E(c1521p, i10, this.f1284a);
            if (E8 != -9223372036854775807L) {
                long b9 = ((C1526u) this.f1285b).b(E8);
                if (b9 > j9) {
                    return j13 == -9223372036854775807L ? new C0358j(-1, b9, j10) : new C0358j(0, -9223372036854775807L, j10 + j12);
                }
                j13 = b9;
                if (PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH + j13 > j9) {
                    return new C0358j(0, -9223372036854775807L, j10 + i10);
                }
                j12 = i10;
            }
            c1521p.J(i11);
            j11 = i11;
        }
        return j13 != -9223372036854775807L ? new C0358j(-2, j13, j10 + j11) : C0358j.f8348d;
    }

    public void v(Bundle bundle) {
        this.f1284a = 1;
        this.f1286c = bundle;
        for (Map.Entry entry : ((Map) this.f1285b).entrySet()) {
            ((AbstractC0552k) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public void w(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.f1285b).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((AbstractC0552k) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public k(ImageView imageView) {
        this.f1284a = 0;
        this.f1285b = imageView;
    }

    public k(Shader shader, ColorStateList colorStateList, int i9) {
        this.f1285b = shader;
        this.f1286c = colorStateList;
        this.f1284a = i9;
    }

    public k(int i9, int i10) {
        switch (i10) {
            case 14:
                this.f1285b = new Object[i9 * 2];
                this.f1284a = 0;
                break;
            default:
                this.f1284a = i9;
                break;
        }
    }

    public k(C1279b c1279b) {
        this.f1286c = c1279b;
        this.f1285b = w4.c.f17293a;
        this.f1284a = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public k(C1372o c1372o, int i9, String str) {
        this.f1285b = c1372o;
        this.f1284a = i9;
        this.f1286c = str;
    }
}
