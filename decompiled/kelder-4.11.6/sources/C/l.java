package C;

import B.A0;
import B.AbstractC0020i;
import B.C0009c0;
import B.C0015f0;
import B.C0023k;
import B.E;
import B.InterfaceC0021i0;
import B.RunnableC0008c;
import B.u0;
import D.C0087j;
import D.C0091l;
import D.F;
import D.X;
import V.C0185a;
import X2.AbstractC0294o;
import X2.AbstractC0329u;
import X2.N2;
import X2.O2;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Range;
import android.util.Size;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.InterfaceC0695u;
import com.facebook.appevents.internal.Constants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import g3.J1;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import n.C1610n;
import o2.InterfaceC1662b;
import r2.C1694a;
import s4.C1736c;
import t.C1737a;
import t2.InterfaceC1744d;
import u2.InterfaceC1790c;

/* loaded from: classes.dex */
public final class l implements InterfaceC1662b {

    /* renamed from: X, reason: collision with root package name */
    public static int f428X;

    /* renamed from: S, reason: collision with root package name */
    public Object f429S;

    /* renamed from: T, reason: collision with root package name */
    public Object f430T;

    /* renamed from: U, reason: collision with root package name */
    public Object f431U;

    /* renamed from: V, reason: collision with root package name */
    public Object f432V;

    /* renamed from: W, reason: collision with root package name */
    public Object f433W;

    public static String j(String str) {
        if (str == null || !a5.o.c(str, "/")) {
            return "*";
        }
        String substring = str.substring(0, a5.o.g(str, "/", 0, 6));
        kotlin.jvm.internal.l.e(substring, "substring(...)");
        return substring;
    }

    public void a(U.b bVar, J3.c cVar, ArrayList arrayList, List list, C1610n c1610n) {
        InterfaceC0695u interfaceC0695u;
        synchronized (this.f430T) {
            try {
                boolean z2 = true;
                v0.e.a(!list.isEmpty());
                this.f433W = c1610n;
                synchronized (bVar.f3110S) {
                    interfaceC0695u = bVar.f3111T;
                }
                U.c i5 = i(interfaceC0695u);
                if (i5 == null) {
                    return;
                }
                Set set = (Set) ((HashMap) this.f432V).get(i5);
                C1610n c1610n2 = (C1610n) this.f433W;
                if (c1610n2 == null || c1610n2.f11189a != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        U.b bVar2 = (U.b) ((HashMap) this.f431U).get((U.a) it.next());
                        bVar2.getClass();
                        if (!bVar2.equals(bVar) && !bVar2.e().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    I.g gVar = bVar.f3112U;
                    synchronized (gVar.f2081d0) {
                        gVar.f2078a0 = cVar;
                    }
                    I.g gVar2 = bVar.f3112U;
                    synchronized (gVar2.f2081d0) {
                        gVar2.f2079b0 = arrayList;
                    }
                    synchronized (bVar.f3110S) {
                        bVar.f3112U.c(list);
                    }
                    if (((C0697w) interfaceC0695u.getLifecycle()).f6195c.compareTo(EnumC0690o.f6187V) < 0) {
                        z2 = false;
                    }
                    if (z2) {
                        q(interfaceC0695u);
                    }
                } catch (I.e e6) {
                    throw new IllegalArgumentException(e6);
                }
            } finally {
            }
        }
    }

    public C0087j b() {
        String str = ((X) this.f430T) == null ? " surface" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((List) this.f431U) == null) {
            str = str.concat(" sharedSurfaces");
        }
        if (((Integer) this.f432V) == null) {
            str = AbstractC0020i.i(str, " mirrorMode");
        }
        if (((Integer) this.f429S) == null) {
            str = AbstractC0020i.i(str, " surfaceGroupId");
        }
        if (((E) this.f433W) == null) {
            str = AbstractC0020i.i(str, " dynamicRange");
        }
        if (str.isEmpty()) {
            return new C0087j((X) this.f430T, (List) this.f431U, ((Integer) this.f432V).intValue(), ((Integer) this.f429S).intValue(), (E) this.f433W);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public C0091l c() {
        String str = ((Size) this.f430T) == null ? " resolution" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((E) this.f431U) == null) {
            str = str.concat(" dynamicRange");
        }
        if (((Range) this.f432V) == null) {
            str = AbstractC0020i.i(str, " expectedFrameRateRange");
        }
        if (((Boolean) this.f433W) == null) {
            str = AbstractC0020i.i(str, " zslDisabled");
        }
        if (str.isEmpty()) {
            return new C0091l((Size) this.f430T, (E) this.f431U, (Range) this.f432V, (C1737a) this.f429S, ((Boolean) this.f433W).booleanValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public C0185a d() {
        String str = ((Range) this.f430T) == null ? " bitrate" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((Range) this.f429S) == null) {
            str = AbstractC0020i.i(str, " sampleRate");
        }
        if (str.isEmpty()) {
            return new C0185a((Range) this.f430T, ((Integer) this.f431U).intValue(), ((Integer) this.f432V).intValue(), (Range) this.f429S, ((Integer) this.f433W).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void e() {
        AbstractC0294o.a();
        l lVar = (l) this.f432V;
        lVar.getClass();
        AbstractC0294o.a();
        a aVar = (a) lVar.f429S;
        Objects.requireNonNull(aVar);
        u0 u0Var = (u0) lVar.f431U;
        Objects.requireNonNull(u0Var);
        A0 a02 = aVar.f396b;
        Objects.requireNonNull(a02);
        a02.a();
        A0 a03 = aVar.f396b;
        Objects.requireNonNull(a03);
        H.l.f(a03.f1019e).addListener(new j(u0Var, 0), AbstractC0329u.d());
        A0 a04 = aVar.f397c;
        if (a04 != null) {
            a04.a();
            H.l.f(aVar.f397c.f1019e).addListener(new j(null, 1), AbstractC0329u.d());
        }
        ((o) this.f433W).getClass();
    }

    public void f(F f6, F f7, M.n nVar, M.n nVar2, Map.Entry entry) {
        M.n nVar3 = (M.n) entry.getValue();
        C0023k c0023k = new C0023k(nVar.f2435g.f1131a, ((N.a) entry.getKey()).f2480a.f2774d, nVar.f2431c ? f6 : null, ((N.a) entry.getKey()).f2480a.f2776f, ((N.a) entry.getKey()).f2480a.f2777g);
        C0023k c0023k2 = new C0023k(nVar2.f2435g.f1131a, ((N.a) entry.getKey()).f2481b.f2774d, nVar2.f2431c ? f7 : null, ((N.a) entry.getKey()).f2481b.f2776f, ((N.a) entry.getKey()).f2481b.f2777g);
        O.b bVar = ((N.a) entry.getKey()).f2480a;
        nVar3.getClass();
        AbstractC0294o.a();
        nVar3.b();
        v0.e.g(!nVar3.j, "Consumer can only be linked once.");
        nVar3.j = true;
        M.m mVar = nVar3.f2439l;
        H.l.a(H.l.j(mVar.c(), new M.l(nVar3, mVar, bVar.f2773c, c0023k, c0023k2), AbstractC0329u.d()), new C0009c0(26, this, nVar3, false), AbstractC0329u.d());
    }

    public U.b g(InterfaceC0695u interfaceC0695u, I.g gVar) {
        synchronized (this.f430T) {
            try {
                v0.e.b(((HashMap) this.f431U).get(new U.a(interfaceC0695u, gVar.f2074W)) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                U.b bVar = new U.b(interfaceC0695u, gVar);
                if (((ArrayList) gVar.v()).isEmpty()) {
                    bVar.h();
                }
                if (((C0697w) interfaceC0695u.getLifecycle()).f6195c == EnumC0690o.f6184S) {
                    return bVar;
                }
                o(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E4.a
    public Object get() {
        return new C1694a((Executor) ((E4.a) this.f430T).get(), (n2.f) ((E4.a) this.f431U).get(), (s2.c) ((J1) this.f432V).get(), (InterfaceC1744d) ((E4.a) this.f429S).get(), (InterfaceC1790c) ((E4.a) this.f433W).get());
    }

    public int h() {
        int h6;
        AbstractC0294o.a();
        v0.e.g(((u0) this.f431U) != null, "The ImageReader is not initialized.");
        u0 u0Var = (u0) this.f431U;
        synchronized (u0Var.f279S) {
            h6 = u0Var.f282V.h() - u0Var.f280T;
        }
        return h6;
    }

    public U.c i(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f430T) {
            try {
                for (U.c cVar : ((HashMap) this.f432V).keySet()) {
                    if (interfaceC0695u.equals(cVar.f3115T)) {
                        return cVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public File k() {
        Context context = (Activity) this.f431U;
        if (context == null) {
            context = (Context) this.f430T;
        }
        return new File(context.getCacheDir(), "share_plus");
    }

    public boolean l(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f430T) {
            try {
                U.c i5 = i(interfaceC0695u);
                if (i5 == null) {
                    return false;
                }
                Iterator it = ((Set) ((HashMap) this.f432V).get(i5)).iterator();
                while (it.hasNext()) {
                    U.b bVar = (U.b) ((HashMap) this.f431U).get((U.a) it.next());
                    bVar.getClass();
                    if (!bVar.e().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(InterfaceC0021i0 interfaceC0021i0) {
        AbstractC0294o.a();
        if (((p) this.f430T) == null) {
            B5.a.h("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC0021i0);
            interfaceC0021i0.close();
            return;
        }
        if (((Integer) interfaceC0021i0.g().b().f1006a.get(((p) this.f430T).f457h)) == null) {
            B5.a.h("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            interfaceC0021i0.close();
            return;
        }
        AbstractC0294o.a();
        c cVar = (c) this.f432V;
        Objects.requireNonNull(cVar);
        cVar.f406a.accept(new d((p) this.f430T, interfaceC0021i0));
        p pVar = (p) this.f430T;
        this.f430T = null;
        if (pVar.f459k != -1) {
            int i5 = 100;
            if (pVar.f459k != 100) {
                pVar.f459k = 100;
                r rVar = pVar.f456g;
                AbstractC0294o.a();
                if (!rVar.f468g) {
                    f fVar = rVar.f462a;
                    fVar.f415b.execute(new u(fVar, i5));
                }
            }
        }
        r rVar2 = pVar.f456g;
        AbstractC0294o.a();
        if (rVar2.f468g) {
            return;
        }
        if (!rVar2.f469h) {
            AbstractC0294o.a();
            if (!rVar2.f468g && !rVar2.f469h) {
                rVar2.f469h = true;
            }
        }
        rVar2.f466e.b(null);
    }

    public void n(p pVar) {
        AbstractC0294o.a();
        v0.e.g(pVar.f458i.size() == 1, "only one capture stage is supported.");
        v0.e.g(h() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f430T = pVar;
        H.l.a(pVar.j, new C0009c0(6, this, pVar, false), AbstractC0329u.a());
    }

    public void o(U.b bVar) {
        InterfaceC0695u interfaceC0695u;
        synchronized (this.f430T) {
            try {
                synchronized (bVar.f3110S) {
                    interfaceC0695u = bVar.f3111T;
                }
                I.g gVar = bVar.f3112U;
                U.a aVar = new U.a(interfaceC0695u, I.g.s(gVar.f2087j0, gVar.f2088k0));
                U.c i5 = i(interfaceC0695u);
                Set hashSet = i5 != null ? (Set) ((HashMap) this.f432V).get(i5) : new HashSet();
                hashSet.add(aVar);
                ((HashMap) this.f431U).put(aVar, bVar);
                if (i5 == null) {
                    U.c cVar = new U.c(interfaceC0695u, this);
                    ((HashMap) this.f432V).put(cVar, hashSet);
                    interfaceC0695u.getLifecycle().a(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p(e eVar) {
        boolean z2;
        AbstractC0294o.a();
        p pVar = (p) this.f430T;
        if (pVar != null) {
            if (pVar.f450a == eVar.f412a) {
                r rVar = pVar.f456g;
                AbstractC0294o.a();
                if (rVar.f468g) {
                    return;
                }
                f fVar = rVar.f462a;
                AbstractC0294o.a();
                int i5 = fVar.f414a;
                if (i5 > 0) {
                    z2 = true;
                    fVar.f414a = i5 - 1;
                } else {
                    z2 = false;
                }
                C0015f0 c0015f0 = eVar.f413b;
                if (!z2) {
                    AbstractC0294o.a();
                    fVar.f415b.execute(new RunnableC0008c(10, fVar, c0015f0));
                }
                rVar.a();
                rVar.f466e.d(c0015f0);
                if (z2) {
                    t tVar = rVar.f463b;
                    tVar.getClass();
                    AbstractC0294o.a();
                    B5.a.b("TakePictureManager", "Add a new request for retrying.");
                    tVar.f473S.addFirst(fVar);
                    tVar.c();
                }
            }
        }
    }

    public void q(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f430T) {
            try {
                if (l(interfaceC0695u)) {
                    if (((ArrayDeque) this.f429S).isEmpty()) {
                        ((ArrayDeque) this.f429S).push(interfaceC0695u);
                    } else {
                        C1610n c1610n = (C1610n) this.f433W;
                        if (c1610n == null || c1610n.f11189a != 2) {
                            InterfaceC0695u interfaceC0695u2 = (InterfaceC0695u) ((ArrayDeque) this.f429S).peek();
                            if (!interfaceC0695u.equals(interfaceC0695u2)) {
                                t(interfaceC0695u2);
                                ((ArrayDeque) this.f429S).remove(interfaceC0695u);
                                ((ArrayDeque) this.f429S).push(interfaceC0695u);
                            }
                        }
                    }
                    v(interfaceC0695u);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f430T) {
            try {
                ((ArrayDeque) this.f429S).remove(interfaceC0695u);
                t(interfaceC0695u);
                if (!((ArrayDeque) this.f429S).isEmpty()) {
                    v((InterfaceC0695u) ((ArrayDeque) this.f429S).peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(Map map) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList<? extends Parcelable> arrayList3;
        String str;
        String str2;
        MethodChannel.Result result;
        boolean z2;
        File k6 = k();
        File[] listFiles = k6.listFiles();
        if (k6.exists() && listFiles != null && listFiles.length != 0) {
            for (File file : listFiles) {
                file.delete();
            }
            k6.delete();
        }
        String str3 = (String) map.get(ViewHierarchyConstants.TEXT_KEY);
        String str4 = (String) map.get("uri");
        String str5 = (String) map.get("subject");
        String str6 = (String) map.get(Constants.GP_IAP_TITLE);
        List list = (List) map.get("paths");
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        List list2 = (List) map.get("mimeTypes");
        if (list2 != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof String) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        Context context = (Context) this.f430T;
        if (arrayList != null) {
            arrayList3 = new ArrayList<>(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file2 = new File((String) it.next());
                try {
                    String canonicalPath = file2.getCanonicalPath();
                    kotlin.jvm.internal.l.c(canonicalPath);
                    String canonicalPath2 = k().getCanonicalPath();
                    kotlin.jvm.internal.l.e(canonicalPath2, "getCanonicalPath(...)");
                    z2 = a5.o.o(canonicalPath, canonicalPath2);
                } catch (IOException unused) {
                    z2 = false;
                }
                if (z2) {
                    throw new IOException(AbstractC0020i.j("Shared file can not be located in '", k().getCanonicalPath(), "'"));
                }
                File k7 = k();
                if (!k7.exists()) {
                    k7.mkdirs();
                }
                File file3 = new File(k7, file2.getName());
                if (!file2.exists()) {
                    throw new P4.b(file2, null, "The source file doesn't exist.");
                }
                if (file3.exists() && !file3.delete()) {
                    throw new P4.b(file2, file3, "Tried to overwrite the destination, but failed to delete it.");
                }
                if (!file2.isDirectory()) {
                    File parentFile = file3.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            N2.a(fileInputStream, fileOutputStream);
                            fileOutputStream.close();
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                O2.a(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            O2.a(fileInputStream, th3);
                            throw th4;
                        }
                    }
                } else if (!file3.mkdirs()) {
                    throw new P4.c(file2, file3, "Failed to create target directory.");
                }
                Context context2 = (Activity) this.f431U;
                if (context2 == null) {
                    context2 = context;
                }
                arrayList3.add(l0.c.getUriForFile(context2, (String) ((F4.l) this.f429S).getValue(), file3));
            }
        } else {
            arrayList3 = null;
        }
        Intent intent = new Intent();
        if (arrayList3 == null) {
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/plain");
            if (str4 != null) {
                str3 = str4;
            }
            intent.putExtra("android.intent.extra.TEXT", str3);
            if (!(str5 == null || a5.o.h(str5))) {
                intent.putExtra("android.intent.extra.SUBJECT", str5);
            }
            if (!(str6 == null || a5.o.h(str6))) {
                intent.putExtra("android.intent.extra.TITLE", str6);
            }
        } else {
            if (arrayList3.isEmpty()) {
                throw new IOException("Error sharing files: No files found");
            }
            str = "*/*";
            if (arrayList3.size() == 1) {
                str = arrayList2 == null || arrayList2.isEmpty() ? "*/*" : (String) G4.k.m(arrayList2);
                intent.setAction("android.intent.action.SEND");
                intent.setType(str);
                intent.putExtra("android.intent.extra.STREAM", (Parcelable) G4.k.m(arrayList3));
            } else {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    if (arrayList2.size() == 1) {
                        str = (String) G4.k.m(arrayList2);
                    } else {
                        str2 = (String) G4.k.m(arrayList2);
                        int d4 = G4.l.d(arrayList2);
                        if (1 <= d4) {
                            int i5 = 1;
                            while (true) {
                                if (!kotlin.jvm.internal.l.a(str2, arrayList2.get(i5))) {
                                    if (!j(str2).equals(j((String) arrayList2.get(i5)))) {
                                        break;
                                    } else {
                                        str2 = j((String) arrayList2.get(i5)).concat("/*");
                                    }
                                }
                                if (i5 == d4) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        intent.setType(str2);
                        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList3);
                    }
                }
                str2 = str;
                intent.setType(str2);
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList3);
            }
            if (!(str3 == null || a5.o.h(str3))) {
                intent.putExtra("android.intent.extra.TEXT", str3);
            }
            if (!(str5 == null || a5.o.h(str5))) {
                intent.putExtra("android.intent.extra.SUBJECT", str5);
            }
            if (!(str6 == null || a5.o.h(str6))) {
                intent.putExtra("android.intent.extra.TITLE", str6);
            }
            intent.addFlags(1);
        }
        Intent createChooser = Intent.createChooser(intent, str6, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((F4.l) this.f433W).getValue()).intValue() | 134217728).getIntentSender());
        if (arrayList3 != null) {
            Context context3 = (Activity) this.f431U;
            if (context3 == null) {
                context3 = context;
            }
            List<ResolveInfo> queryIntentActivities = context3.getPackageManager().queryIntentActivities(createChooser, 65536);
            kotlin.jvm.internal.l.e(queryIntentActivities, "queryIntentActivities(...)");
            Iterator<T> it2 = queryIntentActivities.iterator();
            while (it2.hasNext()) {
                String str7 = ((ResolveInfo) it2.next()).activityInfo.packageName;
                Iterator<T> it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Uri uri = (Uri) it3.next();
                    Context context4 = (Activity) this.f431U;
                    if (context4 == null) {
                        context4 = context;
                    }
                    context4.grantUriPermission(str7, uri, 3);
                }
            }
        }
        kotlin.jvm.internal.l.c(createChooser);
        Activity activity = (Activity) this.f431U;
        if (activity != null) {
            activity.startActivityForResult(createChooser, 22643);
            return;
        }
        createChooser.addFlags(268435456);
        C1736c c1736c = (C1736c) this.f432V;
        if (c1736c.f11752T.compareAndSet(false, true) && (result = c1736c.f11751S) != null) {
            result.success("dev.fluttercommunity.plus/share/unavailable");
            c1736c.f11751S = null;
        }
        context.startActivity(createChooser);
    }

    public void t(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f430T) {
            try {
                U.c i5 = i(interfaceC0695u);
                if (i5 == null) {
                    return;
                }
                Iterator it = ((Set) ((HashMap) this.f432V).get(i5)).iterator();
                while (it.hasNext()) {
                    U.b bVar = (U.b) ((HashMap) this.f431U).get((U.a) it.next());
                    bVar.getClass();
                    bVar.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u() {
        InterfaceC0695u interfaceC0695u;
        synchronized (this.f430T) {
            Iterator it = ((HashMap) this.f431U).keySet().iterator();
            while (it.hasNext()) {
                U.b bVar = (U.b) ((HashMap) this.f431U).get((U.a) it.next());
                synchronized (bVar.f3110S) {
                    I.g gVar = bVar.f3112U;
                    gVar.y((ArrayList) gVar.v());
                }
                synchronized (bVar.f3110S) {
                    interfaceC0695u = bVar.f3111T;
                }
                r(interfaceC0695u);
            }
        }
    }

    public void v(InterfaceC0695u interfaceC0695u) {
        synchronized (this.f430T) {
            try {
                Iterator it = ((Set) ((HashMap) this.f432V).get(i(interfaceC0695u))).iterator();
                while (it.hasNext()) {
                    U.b bVar = (U.b) ((HashMap) this.f431U).get((U.a) it.next());
                    bVar.getClass();
                    if (!bVar.e().isEmpty()) {
                        bVar.o();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
