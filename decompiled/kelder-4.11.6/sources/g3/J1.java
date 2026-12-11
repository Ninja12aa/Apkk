package g3;

import C0.C0058o;
import X2.AbstractC0322s4;
import Y2.S4;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Size;
import android.util.TypedValue;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import h.C1422a;
import h0.C1438i;
import io.flutter.plugin.common.BasicMessageChannel;
import j2.EnumC1468d;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import n0.AbstractC1623b;
import n0.InterfaceC1625d;
import n1.C1638j;
import o2.InterfaceC1662b;
import org.xmlpull.v1.XmlPullParserException;
import r2.InterfaceC1695b;
import s2.C1732a;
import t2.InterfaceC1744d;
import u.C1785z;
import u.RunnableC1780u;
import x.AbstractC1845a;

/* loaded from: classes.dex */
public final class J1 implements Z, InterfaceC1662b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9188S;

    /* renamed from: T, reason: collision with root package name */
    public Object f9189T;

    /* renamed from: U, reason: collision with root package name */
    public Object f9190U;

    /* renamed from: V, reason: collision with root package name */
    public Object f9191V;

    public /* synthetic */ J1(int i5) {
        this.f9188S = i5;
    }

    public static J1 h(Context context, AttributeSet attributeSet, int[] iArr, int i5) {
        return new J1(context, context.obtainStyledAttributes(attributeSet, iArr, i5, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.String] */
    @Override // g3.Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r9, int r10, java.io.IOException r11, byte[] r12, java.util.Map r13) {
        /*
            r8 = this;
            int r9 = r8.f9188S
            switch(r9) {
                case 0: goto Lad;
                default: goto L5;
            }
        L5:
            java.lang.Object r9 = r8.f9190U
            g3.N1 r9 = (g3.N1) r9
            g3.o0 r13 = r9.k()
            r13.C()
            r9.l0()
            r13 = 0
            if (r12 != 0) goto L1d
            byte[] r12 = new byte[r13]     // Catch: java.lang.Throwable -> L19
            goto L1d
        L19:
            r0 = move-exception
            r10 = r0
            goto La7
        L1d:
            java.lang.Object r0 = r8.f9191V
            g3.O1 r0 = (g3.O1) r0
            r1 = 200(0xc8, float:2.8E-43)
            long r2 = r0.f9268a
            java.lang.Object r0 = r8.f9189T
            java.lang.String r0 = (java.lang.String) r0
            if (r10 == r1) goto L30
            r1 = 204(0xcc, float:2.86E-43)
            if (r10 != r1) goto L6b
            r10 = r1
        L30:
            if (r11 != 0) goto L6b
            g3.m r11 = r9.f9220U     // Catch: java.lang.Throwable -> L19
            g3.N1.T(r11)     // Catch: java.lang.Throwable -> L19
            java.lang.Long r12 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L19
            r11.J(r12)     // Catch: java.lang.Throwable -> L19
            g3.X r11 = r9.f()     // Catch: java.lang.Throwable -> L19
            g3.V r11 = r11.f9403f0     // Catch: java.lang.Throwable -> L19
            java.lang.String r12 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L19
            r11.c(r0, r12, r10)     // Catch: java.lang.Throwable -> L19
            g3.b0 r10 = r9.f9219T     // Catch: java.lang.Throwable -> L19
            g3.N1.T(r10)     // Catch: java.lang.Throwable -> L19
            boolean r10 = r10.G()     // Catch: java.lang.Throwable -> L19
            if (r10 == 0) goto L67
            g3.m r10 = r9.f9220U     // Catch: java.lang.Throwable -> L19
            g3.N1.T(r10)     // Catch: java.lang.Throwable -> L19
            boolean r10 = r10.I(r0)     // Catch: java.lang.Throwable -> L19
            if (r10 == 0) goto L67
            r9.t(r0)     // Catch: java.lang.Throwable -> L19
            goto La1
        L67:
            r9.N()     // Catch: java.lang.Throwable -> L19
            goto La1
        L6b:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L19
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L19
            r1.<init>(r12, r4)     // Catch: java.lang.Throwable -> L19
            int r12 = r1.length()     // Catch: java.lang.Throwable -> L19
            r4 = 32
            int r12 = java.lang.Math.min(r4, r12)     // Catch: java.lang.Throwable -> L19
            java.lang.String r12 = r1.substring(r13, r12)     // Catch: java.lang.Throwable -> L19
            g3.X r1 = r9.f()     // Catch: java.lang.Throwable -> L19
            g3.V r1 = r1.f9400c0     // Catch: java.lang.Throwable -> L19
            java.lang.String r4 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L19
            if (r11 != 0) goto L8f
            r11 = r12
        L8f:
            r1.d(r4, r0, r10, r11)     // Catch: java.lang.Throwable -> L19
            g3.m r10 = r9.f9220U     // Catch: java.lang.Throwable -> L19
            g3.N1.T(r10)     // Catch: java.lang.Throwable -> L19
            java.lang.Long r11 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L19
            r10.O(r11)     // Catch: java.lang.Throwable -> L19
            r9.N()     // Catch: java.lang.Throwable -> L19
        La1:
            r9.m0 = r13
            r9.O()
            return
        La7:
            r9.m0 = r13
            r9.O()
            throw r10
        Lad:
            java.lang.Object r9 = r8.f9191V
            r6 = r9
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r9 = r8.f9190U
            r0 = r9
            g3.N1 r0 = (g3.N1) r0
            r1 = 1
            java.lang.Object r9 = r8.f9189T
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r13
            r0.z(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.J1.a(java.lang.String, int, java.io.IOException, byte[], java.util.Map):void");
    }

    public void b(Object obj) {
        Boolean bool = (Boolean) obj;
        ((x1.r) this.f9189T).cancel();
        kotlin.jvm.internal.s sVar = (kotlin.jvm.internal.s) this.f9191V;
        if (sVar.f10556S) {
            return;
        }
        sVar.f10556S = true;
        io.flutter.plugins.firebase.analytics.b bVar = (io.flutter.plugins.firebase.analytics.b) this.f9190U;
        Throwable a3 = F4.j.a(bool);
        BasicMessageChannel.Reply reply = bVar.f10063T;
        if (a3 != null) {
            reply.reply(S4.a(a3));
        } else {
            reply.reply(G4.l.e(bool));
        }
    }

    public m2.j c() {
        String str = ((String) this.f9189T) == null ? " backendName" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((EnumC1468d) this.f9190U) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new m2.j((String) this.f9189T, (byte[]) this.f9191V, (EnumC1468d) this.f9190U);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public ColorStateList d(int i5) {
        int resourceId;
        ColorStateList a3;
        TypedArray typedArray = (TypedArray) this.f9191V;
        return (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0 || (a3 = AbstractC0322s4.a((Context) this.f9189T, resourceId)) == null) ? typedArray.getColorStateList(i5) : a3;
    }

    public Drawable e(int i5) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f9191V;
        return (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0) ? typedArray.getDrawable(i5) : AbstractC0322s4.b((Context) this.f9189T, resourceId);
    }

    public Typeface f(int i5, int i6, Z3.b bVar) {
        Z3.b bVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int i7 = 9;
        int resourceId = ((TypedArray) this.f9191V).getResourceId(i5, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.f9190U) == null) {
                this.f9190U = new TypedValue();
            }
            TypedValue typedValue = (TypedValue) this.f9190U;
            ThreadLocal threadLocal = n0.j.f11264a;
            Context context = (Context) this.f9189T;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    bVar.a();
                    return null;
                }
                int i8 = typedValue.assetCookie;
                C1438i c1438i = o0.c.f11401b;
                Typeface typeface = (Typeface) c1438i.b(o0.c.b(resources, resourceId, charSequence2, i8, i6));
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new e.c(i7, bVar, typeface));
                    return typeface;
                }
                try {
                } catch (IOException e6) {
                    e = e6;
                    bVar2 = bVar;
                } catch (XmlPullParserException e7) {
                    e = e7;
                    bVar2 = bVar;
                }
                try {
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        int i9 = typedValue.assetCookie;
                        Typeface d4 = o0.c.f11400a.d(context, resources, resourceId, charSequence2, i6);
                        if (d4 != null) {
                            c1438i.c(o0.c.b(resources, resourceId, charSequence2, i9, i6), d4);
                        }
                        if (d4 != null) {
                            new Handler(Looper.getMainLooper()).post(new e.c(i7, bVar, d4));
                        } else {
                            bVar.a();
                        }
                        return d4;
                    }
                    InterfaceC1625d d6 = AbstractC1623b.d(resources.getXml(resourceId), resources);
                    if (d6 != null) {
                        return o0.c.a(context, d6, resources, resourceId, charSequence2, typedValue.assetCookie, i6, bVar);
                    }
                    try {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        bVar.a();
                        return null;
                    } catch (IOException e8) {
                        iOException = e8;
                        bVar2 = bVar;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                        bVar2.a();
                        return null;
                    } catch (XmlPullParserException e9) {
                        xmlPullParserException = e9;
                        bVar2 = bVar;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                        bVar2.a();
                        return null;
                    }
                } catch (IOException e10) {
                    e = e10;
                    iOException = e;
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                    bVar2.a();
                    return null;
                } catch (XmlPullParserException e11) {
                    e = e11;
                    xmlPullParserException = e;
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                    bVar2.a();
                    return null;
                }
            }
        }
        return null;
    }

    public Size[] g(int i5) {
        List list;
        ArrayList arrayList;
        HashMap hashMap = (HashMap) this.f9190U;
        if (hashMap.containsKey(Integer.valueOf(i5))) {
            if (((Size[]) hashMap.get(Integer.valueOf(i5))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) hashMap.get(Integer.valueOf(i5))).clone();
        }
        Size[] outputSizes = ((StreamConfigurationMap) ((i1.n) this.f9189T).f9994T).getOutputSizes(i5);
        if (outputSizes == null || outputSizes.length == 0) {
            B5.a.h("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i5);
            return outputSizes;
        }
        n2.g gVar = (n2.g) this.f9191V;
        gVar.getClass();
        ArrayList arrayList2 = new ArrayList(Arrays.asList(outputSizes));
        if (((ExtraSupportedOutputSizeQuirk) gVar.f11324T) != null) {
            Size[] sizeArr = (i5 == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1440, 1080), new Size(960, 720)} : new Size[0];
            if (sizeArr.length > 0) {
                arrayList2.addAll(Arrays.asList(sizeArr));
            }
        }
        H0.o oVar = (H0.o) gVar.f11325U;
        oVar.getClass();
        if (((ExcludedSupportedSizesQuirk) AbstractC1845a.f12383a.c(ExcludedSupportedSizesQuirk.class)) == null) {
            list = new ArrayList();
        } else {
            String str = oVar.f1791T;
            String str2 = Build.BRAND;
            if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) && i5 == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) && i5 == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else {
                if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) && (i5 == 34 || i5 == 35)) {
                        arrayList.add(new Size(720, 720));
                        arrayList.add(new Size(400, 400));
                    }
                } else if (ExcludedSupportedSizesQuirk.f()) {
                    arrayList = new ArrayList();
                    if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
                        if (i5 == 34) {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        } else if (i5 == 35) {
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_YES) && (i5 == 34 || i5 == 35)) {
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2448, 2448));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if (ExcludedSupportedSizesQuirk.e()) {
                    arrayList = new ArrayList();
                    if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
                        if (i5 == 34) {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        } else if (i5 == 35) {
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_YES) && (i5 == 34 || i5 == 35)) {
                        arrayList.add(new Size(2576, 1932));
                        arrayList.add(new Size(2560, 1440));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) && i5 == 256) {
                        arrayList.add(new Size(9280, 6944));
                    }
                } else {
                    B5.a.h("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                    list = Collections.EMPTY_LIST;
                }
            }
            list = arrayList;
        }
        if (!list.isEmpty()) {
            arrayList2.removeAll(list);
        }
        if (arrayList2.isEmpty()) {
            B5.a.h("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        Size[] sizeArr2 = (Size[]) arrayList2.toArray(new Size[0]);
        hashMap.put(Integer.valueOf(i5), sizeArr2);
        return (Size[]) sizeArr2.clone();
    }

    @Override // E4.a
    public Object get() {
        switch (this.f9188S) {
            case 4:
                return new m2.q(new C1419z(14), new D(13), (InterfaceC1695b) ((C.l) this.f9189T).get(), (s2.g) ((n.E0) this.f9191V).get(), (s2.h) ((C0058o) this.f9190U).get());
            default:
                return new s2.c((Context) ((C1422a) this.f9189T).f9862S, (InterfaceC1744d) ((E4.a) this.f9191V).get(), (C1732a) ((D) this.f9190U).get());
        }
    }

    public void i(Activity activity, C1638j c1638j) {
        kotlin.jvm.internal.l.f(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f9191V;
        reentrantLock.lock();
        WeakHashMap weakHashMap = (WeakHashMap) this.f9190U;
        try {
            if (c1638j.equals((C1638j) weakHashMap.get(activity))) {
                return;
            }
            reentrantLock.unlock();
            Iterator it = ((q1.k) ((i1.n) this.f9189T).f9994T).f11542b.iterator();
            while (it.hasNext()) {
                q1.j jVar = (q1.j) it.next();
                if (jVar.f11536a.equals(activity)) {
                    jVar.f11538c = c1638j;
                    jVar.f11537b.accept(c1638j);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public void j() {
        ((TypedArray) this.f9191V).recycle();
    }

    public void k(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f9189T = str;
    }

    public String toString() {
        switch (this.f9188S) {
            case 5:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f9189T);
                sb.append('{');
                U.g gVar = (U.g) ((U.g) this.f9191V).f3122U;
                String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                while (gVar != null) {
                    Object obj = gVar.f3121T;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    gVar = (U.g) gVar.f3122U;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ J1(Object obj, Object obj2, Object obj3, int i5) {
        this.f9188S = i5;
        this.f9189T = obj;
        this.f9191V = obj2;
        this.f9190U = obj3;
    }

    public J1(N1 n12, String str, O1 o12) {
        this.f9188S = 1;
        this.f9189T = str;
        this.f9191V = o12;
        Objects.requireNonNull(n12);
        this.f9190U = n12;
    }

    public J1(N1 n12, String str, ArrayList arrayList) {
        this.f9188S = 0;
        this.f9189T = str;
        this.f9191V = arrayList;
        Objects.requireNonNull(n12);
        this.f9190U = n12;
    }

    public J1(StreamConfigurationMap streamConfigurationMap, n2.g gVar) {
        this.f9188S = 11;
        this.f9190U = new HashMap();
        new HashMap();
        new HashMap();
        this.f9189T = new i1.n(19, streamConfigurationMap);
        this.f9191V = gVar;
    }

    public J1(Context context, TypedArray typedArray) {
        this.f9188S = 6;
        this.f9189T = context;
        this.f9191V = typedArray;
    }

    public J1(String str) {
        this.f9188S = 5;
        U.g gVar = new U.g(27);
        this.f9191V = gVar;
        this.f9190U = gVar;
        this.f9189T = str;
    }

    public J1(i1.n nVar) {
        this.f9188S = 7;
        this.f9189T = nVar;
        this.f9191V = new ReentrantLock();
        this.f9190U = new WeakHashMap();
    }

    public J1(URL url, l2.n nVar, String str) {
        this.f9188S = 2;
        this.f9191V = url;
        this.f9190U = nVar;
        this.f9189T = str;
    }

    public J1(n2.g gVar) {
        this.f9188S = 10;
        this.f9190U = gVar;
        this.f9191V = new AtomicBoolean(false);
        this.f9189T = ((C1785z) gVar.f11325U).f12167V.schedule(new RunnableC1780u(this, 0), 2000L, TimeUnit.MILLISECONDS);
    }
}
