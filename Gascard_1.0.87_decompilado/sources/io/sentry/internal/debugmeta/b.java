package io.sentry.internal.debugmeta;

import A2.f;
import B.C0006d;
import B.E;
import B.L0;
import B.RunnableC0004c;
import B.t0;
import B0.H;
import G5.i;
import H.C;
import H.C0071e;
import H.C0079i;
import H.C0085l;
import H.C0087m;
import H.F0;
import H.G0;
import H.InterfaceC0106w;
import H.J0;
import H.M0;
import H.P0;
import H.Q0;
import H.T0;
import H.U;
import H.W0;
import H.Z0;
import K.c;
import L0.M;
import L0.N;
import L2.k;
import L2.w;
import M1.Y;
import M2.o;
import O2.AbstractC0369v5;
import O2.J7;
import O2.R5;
import P.l;
import P.m;
import P2.R4;
import P5.AbstractC0603x;
import R4.q;
import S3.x;
import S5.d;
import U1.L;
import U3.e;
import U3.g;
import U3.s;
import W2.A;
import W2.z;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.view.View;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.lifecycle.InterfaceC0722u;
import androidx.lifecycle.a0;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.libraries.barhopper.RecognitionOptions;
import g5.C1013g;
import g5.InterfaceC1012f;
import g5.InterfaceC1014h;
import io.sentry.ILogger;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.hints.j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import m0.AbstractC1394c;
import n1.h;
import o5.C1519h;
import o5.C1523l;
import org.json.JSONException;
import org.json.JSONObject;
import p4.C1546a;
import q2.C1560d;
import q2.C1567k;
import s0.C1656n;
import s0.C1657o;
import s5.C1686n;
import t1.n;
import t2.AbstractC1711g;
import t2.C1710f;
import u.F;
import u.I;
import u.j0;
import u2.C1811j;
import u2.p;
import v2.v;
import w5.EnumC1877a;
import x2.C1886b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements IDebugMetaLoader, p, c, InterfaceC1014h, d, Y {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9932H;

    /* renamed from: L, reason: collision with root package name */
    public Object f9933L;

    /* renamed from: M, reason: collision with root package name */
    public Object f9934M;

    public /* synthetic */ b(int i6, Object obj) {
        this.f9932H = i6;
        this.f9934M = null;
        this.f9933L = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b b(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e5) {
                e = e5;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e6) {
            e = e6;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new b(fileChannel, 8, fileLock);
        } catch (IOException e7) {
            e = e7;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e8) {
            e = e8;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e9) {
            e = e9;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static String f(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public U3.p A(Z3.a aVar) {
        U3.p pVar;
        U3.p fVar;
        String str;
        Type type = aVar.f5348b;
        Class cls = aVar.f5347a;
        HashMap hashMap = (HashMap) this.f9933L;
        if (hashMap.get(type) == null) {
            if (hashMap.get(cls) == null) {
                U3.p pVar2 = null;
                if (EnumSet.class.isAssignableFrom(cls)) {
                    pVar = new Q3.c(19, type);
                } else if (cls == EnumMap.class) {
                    pVar = new f(16, type);
                } else {
                    pVar = null;
                }
                if (pVar != null) {
                    return pVar;
                }
                x e5 = U3.d.e((ArrayList) this.f9934M);
                if (!Modifier.isAbstract(cls.getModifiers())) {
                    try {
                        Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                        x xVar = x.ALLOW;
                        int i6 = 1;
                        if (e5 != xVar && (!s.f4481a.a(null, declaredConstructor) || (e5 == x.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                            fVar = new U3.f("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.", i6);
                        } else {
                            if (e5 == xVar) {
                                R5 r52 = X3.c.f5175a;
                                try {
                                    declaredConstructor.setAccessible(true);
                                    str = null;
                                } catch (Exception e6) {
                                    str = "Failed making constructor '" + X3.c.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e6.getMessage();
                                }
                                if (str != null) {
                                    fVar = new g(str);
                                }
                            }
                            fVar = new f(17, declaredConstructor);
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    if (fVar == null) {
                        return fVar;
                    }
                    int i7 = 0;
                    int i8 = 7;
                    if (Collection.class.isAssignableFrom(cls)) {
                        if (SortedSet.class.isAssignableFrom(cls)) {
                            pVar2 = new j(i8);
                        } else if (Set.class.isAssignableFrom(cls)) {
                            pVar2 = new Object();
                        } else if (Queue.class.isAssignableFrom(cls)) {
                            pVar2 = new Object();
                        } else {
                            pVar2 = new h(i8);
                        }
                    } else if (Map.class.isAssignableFrom(cls)) {
                        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                            pVar2 = new Object();
                        } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                            pVar2 = new C1546a(i8);
                        } else {
                            int i9 = 8;
                            if (SortedMap.class.isAssignableFrom(cls)) {
                                pVar2 = new F3.f(i9);
                            } else {
                                if (type instanceof ParameterizedType) {
                                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                                    Objects.requireNonNull(type2);
                                    Type a6 = U3.d.a(type2);
                                    Class g6 = U3.d.g(a6);
                                    a6.hashCode();
                                    if (!String.class.isAssignableFrom(g6)) {
                                        pVar2 = new Object();
                                    }
                                }
                                pVar2 = new j(i9);
                            }
                        }
                    }
                    if (pVar2 != null) {
                        return pVar2;
                    }
                    String f2 = f(cls);
                    if (f2 != null) {
                        return new e(f2);
                    }
                    if (e5 == x.ALLOW) {
                        return new Q3.c(18, cls);
                    }
                    return new U3.f("Unable to create instance of " + cls + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.", i7);
                }
                fVar = null;
                if (fVar == null) {
                }
            } else {
                throw new ClassCastException();
            }
        } else {
            throw new ClassCastException();
        }
    }

    public F0 B() {
        F0 f02 = new F0();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f9934M).entrySet()) {
            T0 t0 = (T0) entry.getValue();
            if (t0.f1233f && t0.f1232e) {
                String str = (String) entry.getKey();
                f02.a(t0.f1228a);
                arrayList.add(str);
            }
        }
        E1.x.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + ((String) this.f9933L));
        return f02;
    }

    @Override // K.c
    public void C(Throwable th) {
        switch (this.f9932H) {
            case 18:
                int i6 = ((l) this.f9933L).f3374f;
                if (i6 == 2 && (th instanceof CancellationException)) {
                    E1.x.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    return;
                }
                E1.x.n("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + AbstractC0369v5.a(i6), th);
                return;
            default:
                int i7 = ((l) this.f9933L).f3374f;
                if (i7 == 2 && (th instanceof CancellationException)) {
                    E1.x.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    return;
                }
                E1.x.n("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + AbstractC0369v5.a(i7), th);
                return;
        }
    }

    public F0 D() {
        F0 f02 = new F0();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f9934M).entrySet()) {
            T0 t0 = (T0) entry.getValue();
            if (t0.f1232e) {
                f02.a(t0.f1228a);
                arrayList.add((String) entry.getKey());
            }
        }
        E1.x.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + ((String) this.f9933L));
        return f02;
    }

    public Collection E() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f9934M).entrySet()) {
            if (((T0) entry.getValue()).f1232e) {
                arrayList.add(((T0) entry.getValue()).f1228a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public Collection F() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.f9934M).entrySet()) {
            if (((T0) entry.getValue()).f1232e) {
                arrayList.add(((T0) entry.getValue()).f1229b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public CameraPosition G() {
        try {
            V2.g gVar = (V2.g) this.f9933L;
            Parcel n6 = gVar.n(gVar.o(), 1);
            CameraPosition cameraPosition = (CameraPosition) o.a(n6, CameraPosition.CREATOR);
            n6.recycle();
            return cameraPosition;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public File H() {
        if (((File) this.f9933L) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f9933L) == null) {
                        t3.f fVar = (t3.f) this.f9934M;
                        fVar.a();
                        this.f9933L = new File(fVar.f13051a.getFilesDir(), "PersistedInstallation." + ((t3.f) this.f9934M).f() + ".json");
                    }
                } finally {
                }
            }
        }
        return (File) this.f9933L;
    }

    public f I() {
        H2.a aVar;
        try {
            V2.g gVar = (V2.g) this.f9933L;
            Parcel n6 = gVar.n(gVar.o(), 26);
            IBinder readStrongBinder = n6.readStrongBinder();
            if (readStrongBinder == null) {
                aVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
                if (queryLocalInterface instanceof V2.b) {
                    aVar = (V2.b) queryLocalInterface;
                } else {
                    aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.internal.IProjectionDelegate", 4);
                }
            }
            n6.recycle();
            return new f(15, aVar);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public A.j J() {
        H2.a aVar;
        try {
            if (((A.j) this.f9934M) == null) {
                V2.g gVar = (V2.g) this.f9933L;
                Parcel n6 = gVar.n(gVar.o(), 25);
                IBinder readStrongBinder = n6.readStrongBinder();
                if (readStrongBinder == null) {
                    aVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof V2.c) {
                        aVar = (V2.c) queryLocalInterface;
                    } else {
                        aVar = new H2.a(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 4);
                    }
                }
                n6.recycle();
                this.f9934M = new A.j(19, aVar);
            }
            return (A.j) this.f9934M;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public void K(J3.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f1569a);
            jSONObject.put("Status", aVar.f1570b.ordinal());
            jSONObject.put("AuthToken", aVar.f1571c);
            jSONObject.put("RefreshToken", aVar.f1572d);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f1574f);
            jSONObject.put("ExpiresInSecs", aVar.f1573e);
            jSONObject.put("FisError", aVar.f1575g);
            t3.f fVar = (t3.f) this.f9934M;
            fVar.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", fVar.f13051a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(H())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public boolean L(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f9934M;
        if (!linkedHashMap.containsKey(str)) {
            return false;
        }
        return ((T0) linkedHashMap.get(str)).f1232e;
    }

    public void M(String str) {
        R4.s sVar = (R4.s) this.f9933L;
        sVar.f3989a = false;
        sVar.f3990b = null;
        ((q) this.f9934M).a(str);
    }

    public void N(Map map) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0004c(this, 23, map));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, n.H0] */
    public J3.a O() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(H());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        J3.c cVar = J3.c.ATTEMPT_MIGRATION;
        int optInt = jSONObject.optInt("Status", cVar.ordinal());
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i6 = J3.a.f1568h;
        ?? obj = new Object();
        obj.f11852Y = 0L;
        obj.o(cVar);
        obj.f11851X = 0L;
        obj.f11847H = optString;
        obj.o(J3.c.values()[optInt]);
        obj.f11849M = optString2;
        obj.f11850Q = optString3;
        obj.f11852Y = Long.valueOf(optLong);
        obj.f11851X = Long.valueOf(optLong2);
        obj.f11853Z = optString4;
        return obj.c();
    }

    public void P() {
        try {
            ((FileLock) this.f9934M).release();
            ((FileChannel) this.f9933L).close();
        } catch (IOException e5) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e5);
        }
    }

    public void Q(boolean z3) {
        try {
            V2.g gVar = (V2.g) this.f9933L;
            Parcel o6 = gVar.o();
            int i6 = o.f2110a;
            o6.writeInt(z3 ? 1 : 0);
            gVar.r(o6, 18);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public void R(String str, G0 g02, W0 w02, C0085l c0085l, List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f9934M;
        if (!linkedHashMap.containsKey(str)) {
            return;
        }
        T0 t0 = new T0(g02, w02, c0085l, list);
        T0 t02 = (T0) linkedHashMap.get(str);
        t0.f1232e = t02.f1232e;
        t0.f1233f = t02.f1233f;
        linkedHashMap.put(str, t0);
    }

    @Override // M1.Y
    public void a(Bundle bundle, n nVar) {
        L l4 = (L) this.f9933L;
        U1.s sVar = (U1.s) this.f9934M;
        l4.getClass();
        i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        l4.q(sVar, bundle, nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:19:0x0050, B:23:0x005d, B:24:0x005f, B:30:0x006c, B:33:0x0084, B:36:0x00af, B:37:0x0129, B:41:0x00d2, B:44:0x0075, B:45:0x0076, B:26:0x0060, B:28:0x0066), top: B:18:0x0050, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:19:0x0050, B:23:0x005d, B:24:0x005f, B:30:0x006c, B:33:0x0084, B:36:0x00af, B:37:0x0129, B:41:0x00d2, B:44:0x0075, B:45:0x0076, B:26:0x0060, B:28:0x0066), top: B:18:0x0050, inners: #1 }] */
    @Override // u2.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void accept(Object obj, Object obj2) {
        L2.g gVar;
        L2.g gVar2;
        s2.d dVar;
        b3.j jVar = (b3.j) obj2;
        L2.h hVar = (L2.h) obj;
        C0006d c0006d = (C0006d) this.f9933L;
        LocationRequest locationRequest = (LocationRequest) this.f9934M;
        hVar.getClass();
        u2.l m6 = c0006d.m();
        C1811j c1811j = (C1811j) m6.f13538c;
        Objects.requireNonNull(c1811j);
        s2.d[] h6 = hVar.h();
        boolean z3 = false;
        if (h6 != null) {
            int i6 = 0;
            while (true) {
                if (i6 < h6.length) {
                    dVar = h6[i6];
                    if ("location_updates_with_callback".equals(dVar.f12772H)) {
                        break;
                    } else {
                        i6++;
                    }
                } else {
                    dVar = null;
                    break;
                }
            }
            if (dVar != null && dVar.b() >= 1) {
                z3 = true;
            }
        }
        synchronized (hVar.f1883z) {
            try {
                L2.g gVar3 = (L2.g) hVar.f1883z.get(c1811j);
                if (gVar3 != null && !z3) {
                    C0006d c0006d2 = gVar3.f1880f;
                    synchronized (c0006d2) {
                        u2.l lVar = (u2.l) c0006d2.f236L;
                        if (lVar != m6) {
                            lVar.f13537b = null;
                            lVar.f13538c = null;
                            c0006d2.f236L = m6;
                        }
                    }
                    gVar = gVar3;
                    gVar3 = null;
                    if (!z3) {
                        w wVar = (w) hVar.q();
                        String str = c1811j.f13535b + "@" + System.identityHashCode(c1811j.f13534a);
                        if (gVar3 == null) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar3;
                        }
                        L2.j jVar2 = new L2.j(2, gVar2, gVar, null, str);
                        L2.e eVar = new L2.e(null, jVar);
                        Parcel o6 = wVar.o();
                        L2.b.b(o6, jVar2);
                        L2.b.b(o6, locationRequest);
                        o6.writeStrongBinder(eVar);
                        wVar.r(o6, 88);
                    } else {
                        L2.g gVar4 = gVar;
                        w wVar2 = (w) hVar.q();
                        L2.l lVar2 = new L2.l(1, new k(locationRequest, null, false, false, false, false, Long.MAX_VALUE), null, gVar4, null, new L2.c(jVar, gVar4), c1811j.f13535b + "@" + System.identityHashCode(c1811j.f13534a));
                        Parcel o7 = wVar2.o();
                        L2.b.b(o7, lVar2);
                        wVar2.r(o7, 59);
                    }
                }
                L2.g gVar5 = new L2.g(c0006d);
                hVar.f1883z.put(c1811j, gVar5);
                gVar = gVar5;
                if (!z3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        switch (this.f9932H) {
            case 18:
                m mVar = (m) obj;
                mVar.getClass();
                P.c cVar = (P.c) ((C1567k) this.f9934M).f12438L;
                if (cVar.f3331e.get()) {
                    mVar.close();
                    return;
                }
                RunnableC0004c runnableC0004c = new RunnableC0004c(cVar, 18, mVar);
                Objects.requireNonNull(mVar);
                cVar.b(runnableC0004c, new A.d(20, mVar));
                return;
            default:
                m mVar2 = (m) obj;
                mVar2.getClass();
                Q.e eVar = (Q.e) ((C0079i) this.f9934M).f1326H;
                if (eVar.f3848g.get()) {
                    mVar2.close();
                    return;
                }
                RunnableC0004c runnableC0004c2 = new RunnableC0004c(eVar, 22, mVar2);
                Objects.requireNonNull(mVar2);
                eVar.b(runnableC0004c2, new A.d(20, mVar2));
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [M2.l] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public z d(A a6) {
        ?? r32;
        try {
            V2.g gVar = (V2.g) this.f9933L;
            Parcel o6 = gVar.o();
            o.c(o6, a6);
            Parcel n6 = gVar.n(o6, 13);
            IBinder readStrongBinder = n6.readStrongBinder();
            int i6 = M2.k.f2109f;
            if (readStrongBinder == null) {
                r32 = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
                if (queryLocalInterface instanceof M2.l) {
                    r32 = (M2.l) queryLocalInterface;
                } else {
                    r32 = new H2.a(readStrongBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate", 4);
                }
            }
            n6.recycle();
            if (r32 == 0) {
                return null;
            }
            return new z(r32);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public L.j e(int i6, C c6, ArrayList arrayList, ArrayList arrayList2, InterfaceC0106w interfaceC0106w, Range range, boolean z3) {
        int i7;
        Rect rect;
        Size size;
        boolean z4;
        boolean z6;
        Size size2;
        boolean z7;
        Size size3;
        i.f("cameraInfoInternal", c6);
        i.f("cameraConfig", interfaceC0106w);
        i.f("targetFrameRate", range);
        ArrayList arrayList3 = new ArrayList();
        String d6 = c6.d();
        i.e("getCameraId(...)", d6);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            C0085l c0085l = l02.f151h;
            if (c0085l != null) {
                F f2 = (F) this.f9934M;
                if (f2 != null) {
                    int A6 = l02.f150g.A();
                    Iterator it2 = it;
                    C0085l c0085l2 = l02.f151h;
                    if (c0085l2 != null) {
                        size2 = c0085l2.f1338a;
                    } else {
                        size2 = null;
                    }
                    if (size2 != null) {
                        J0 j = l02.f150g.j();
                        j0 j0Var = (j0) f2.f13133b.get(d6);
                        if (j0Var != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        AbstractC1394c.a("No such camera id in supported combination list: ".concat(d6), z7);
                        C0087m l4 = j0Var.l(A6);
                        M0 m02 = M0.CAPTURE_SESSION_TABLES;
                        J0 j02 = P0.f1203e;
                        P0 b6 = O2.G0.b(A6, size2, l4, i6, m02, j);
                        int A7 = l02.f150g.A();
                        C0085l c0085l3 = l02.f151h;
                        if (c0085l3 != null) {
                            size3 = c0085l3.f1338a;
                        } else {
                            size3 = null;
                        }
                        i.c(size3);
                        E e5 = c0085l.f1340c;
                        ArrayList H6 = T.e.H(l02);
                        U u6 = c0085l.f1343f;
                        String str = d6;
                        int intValue = ((Integer) l02.f150g.h(W0.f1250y, 0)).intValue();
                        Range range2 = (Range) l02.f150g.h(W0.f1251z, C0085l.f1337h);
                        if (range2 != null) {
                            Boolean bool = (Boolean) l02.f150g.h(W0.f1237A, Boolean.FALSE);
                            Objects.requireNonNull(bool);
                            C0071e c0071e = new C0071e(b6, A7, size3, e5, H6, u6, intValue, range2, bool.booleanValue());
                            arrayList3.add(c0071e);
                            linkedHashMap2.put(c0071e, l02);
                            linkedHashMap.put(l02, c0085l);
                            d6 = str;
                            it = it2;
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
                    }
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            } else {
                throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
            }
        }
        Pair pair = new Pair(linkedHashMap, linkedHashMap2);
        Object obj = pair.second;
        i.e("second", obj);
        Map map = (Map) obj;
        HashMap v6 = L.g.v(arrayList, (Z0) interfaceC0106w.h(InterfaceC0106w.f1372b, Z0.f1269a), (I) this.f9933L, range);
        String d7 = c6.d();
        i.e("getCameraId(...)", d7);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            try {
                rect = c6.l();
            } catch (NullPointerException unused) {
                rect = null;
            }
            if (rect != null) {
                size = I.i.f(rect);
            } else {
                size = null;
            }
            C1567k c1567k = new C1567k(c6, size);
            Iterator it3 = arrayList.iterator();
            boolean z8 = false;
            while (it3.hasNext()) {
                L0 l03 = (L0) it3.next();
                Object obj2 = v6.get(l03);
                if (obj2 != null) {
                    L.f fVar = (L.f) obj2;
                    HashMap hashMap = v6;
                    W0 n6 = l03.n(c6, fVar.f1711a, fVar.f1712b);
                    i.e("mergeConfigs(...)", n6);
                    linkedHashMap4.put(n6, l03);
                    linkedHashMap5.put(n6, c1567k.u(n6));
                    if ((l03 instanceof t0) || (l03 instanceof T.e)) {
                        if (n6.D() == 2) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    }
                    v6 = hashMap;
                } else {
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            F f6 = (F) this.f9934M;
            if (f6 != null) {
                ArrayList arrayList4 = new ArrayList(map.keySet());
                Iterator it4 = arrayList.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (L.g.z((L0) it4.next())) {
                            z4 = true;
                            break;
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                }
                AbstractC1394c.a("No new use cases to be bound.", !linkedHashMap5.isEmpty());
                j0 j0Var2 = (j0) f6.f13133b.get(d7);
                if (j0Var2 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                AbstractC1394c.a("No such camera id in supported combination list: ".concat(d7), z6);
                Q0 j6 = j0Var2.j(i6, arrayList4, linkedHashMap5, z8, z4, z3);
                HashMap hashMap2 = j6.f1212a;
                HashMap hashMap3 = j6.f1213b;
                i7 = j6.f1214c;
                for (Map.Entry entry : linkedHashMap4.entrySet()) {
                    Object value = entry.getValue();
                    Object obj3 = hashMap2.get(entry.getKey());
                    if (obj3 != null) {
                        linkedHashMap3.put(value, obj3);
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                for (Map.Entry entry2 : hashMap3.entrySet()) {
                    if (map.containsKey(entry2.getKey())) {
                        Object obj4 = map.get(entry2.getKey());
                        if (obj4 != null) {
                            linkedHashMap3.put(obj4, entry2.getValue());
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        } else {
            i7 = Integer.MAX_VALUE;
        }
        Object obj5 = pair.first;
        i.e("first", obj5);
        LinkedHashMap linkedHashMap6 = new LinkedHashMap((Map) obj5);
        linkedHashMap6.putAll(linkedHashMap3);
        return new L.j(linkedHashMap6, i7);
    }

    public void g(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.g(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void h(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.Y y2 = (B0.Y) this.f9933L;
        H h6 = y2.f475v.f400Q;
        B0.C c7 = y2.f477x;
        if (c7 != null) {
            c7.p().f467n.h(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void i(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.i(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void j(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.j(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1  */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, G5.o] */
    @Override // S5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(S5.e eVar, v5.e eVar2) {
        S5.j jVar;
        EnumC1877a enumC1877a;
        int i6;
        Throwable th;
        T5.k kVar;
        b bVar;
        S5.e eVar3;
        d dVar;
        S5.m mVar;
        int i7;
        C1523l c1523l;
        switch (this.f9932H) {
            case 23:
                if (eVar2 instanceof S5.j) {
                    jVar = (S5.j) eVar2;
                    int i8 = jVar.f4107X;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        jVar.f4107X = i8 - Integer.MIN_VALUE;
                        Object obj = jVar.f4106Q;
                        enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                        i6 = jVar.f4107X;
                        if (i6 == 0) {
                            if (i6 != 1) {
                                if (i6 == 2) {
                                    J7.b(obj);
                                    return C1686n.f12852a;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kVar = jVar.f4111b0;
                            eVar3 = jVar.f4110a0;
                            bVar = jVar.f4109Z;
                            try {
                                J7.b(obj);
                            } catch (Throwable th2) {
                                th = th2;
                                kVar.j();
                                throw th;
                            }
                        } else {
                            J7.b(obj);
                            v5.j jVar2 = jVar.f14082L;
                            i.c(jVar2);
                            T5.k kVar2 = new T5.k(eVar, jVar2);
                            try {
                                C1656n c1656n = (C1656n) this.f9933L;
                                jVar.f4109Z = this;
                                jVar.f4110a0 = eVar;
                                jVar.f4111b0 = kVar2;
                                jVar.f4107X = 1;
                                if (c1656n.invoke(kVar2, jVar) != enumC1877a) {
                                    bVar = this;
                                    eVar3 = eVar;
                                    kVar = kVar2;
                                } else {
                                    return enumC1877a;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                kVar = kVar2;
                                kVar.j();
                                throw th;
                            }
                        }
                        kVar.j();
                        dVar = (d) bVar.f9934M;
                        jVar.f4109Z = null;
                        jVar.f4110a0 = null;
                        jVar.f4111b0 = null;
                        jVar.f4107X = 2;
                        if (dVar.k(eVar3, jVar) == enumC1877a) {
                            return enumC1877a;
                        }
                        return C1686n.f12852a;
                    }
                }
                jVar = new S5.j(this, eVar2);
                Object obj2 = jVar.f4106Q;
                enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = jVar.f4107X;
                if (i6 == 0) {
                }
                kVar.j();
                dVar = (d) bVar.f9934M;
                jVar.f4109Z = null;
                jVar.f4110a0 = null;
                jVar.f4111b0 = null;
                jVar.f4107X = 2;
                if (dVar.k(eVar3, jVar) == enumC1877a) {
                }
                return C1686n.f12852a;
            case 24:
                Object k6 = ((b) this.f9933L).k(new S5.l((G5.o) new Object(), eVar, (C1519h) this.f9934M), eVar2);
                if (k6 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k6;
            default:
                if (eVar2 instanceof S5.m) {
                    mVar = (S5.m) eVar2;
                    int i9 = mVar.f4122X;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        mVar.f4122X = i9 - Integer.MIN_VALUE;
                        Object obj3 = mVar.f4121Q;
                        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                        i7 = mVar.f4122X;
                        if (i7 == 0) {
                            if (i7 == 1) {
                                c1523l = mVar.f4124Z;
                                try {
                                    J7.b(obj3);
                                } catch (T5.a e5) {
                                    e = e5;
                                    if (e.f4261H != c1523l) {
                                        v5.j jVar3 = mVar.f14082L;
                                        i.c(jVar3);
                                        AbstractC0603x.b(jVar3);
                                        return C1686n.f12852a;
                                    }
                                    throw e;
                                }
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj3);
                            b bVar2 = (b) this.f9933L;
                            C1523l c1523l2 = new C1523l((C1657o) this.f9934M, eVar);
                            try {
                                mVar.f4124Z = c1523l2;
                                mVar.f4122X = 1;
                                if (bVar2.k(c1523l2, mVar) == enumC1877a2) {
                                    return enumC1877a2;
                                }
                            } catch (T5.a e6) {
                                e = e6;
                                c1523l = c1523l2;
                                if (e.f4261H != c1523l) {
                                }
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                mVar = new S5.m(this, eVar2);
                Object obj32 = mVar.f4121Q;
                EnumC1877a enumC1877a22 = EnumC1877a.COROUTINE_SUSPENDED;
                i7 = mVar.f4122X;
                if (i7 == 0) {
                }
                return C1686n.f12852a;
        }
    }

    public void l(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.l(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void m(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.m(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // g5.InterfaceC1014h
    public void n(Object obj, C1013g c1013g) {
        this.f9933L = c1013g;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    public List o() {
        ILogger iLogger = (ILogger) this.f9933L;
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = ((ClassLoader) this.f9934M).getResources("sentry-debug-meta.properties");
            while (resources.hasMoreElements()) {
                URL nextElement = resources.nextElement();
                try {
                    InputStream openStream = nextElement.openStream();
                    try {
                        Properties properties = new Properties();
                        properties.load(openStream);
                        arrayList.add(properties);
                        iLogger.r(SentryLevel.INFO, "Debug Meta Data Properties loaded from %s", nextElement);
                        if (openStream != null) {
                            openStream.close();
                        }
                    } catch (Throwable th) {
                        if (openStream != null) {
                            try {
                                openStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                        break;
                    }
                } catch (RuntimeException e5) {
                    iLogger.C(SentryLevel.ERROR, e5, "%s file is malformed.", nextElement);
                }
            }
        } catch (IOException e6) {
            iLogger.C(SentryLevel.ERROR, e6, "Failed to load %s", "sentry-debug-meta.properties");
        }
        if (arrayList.isEmpty()) {
            iLogger.r(SentryLevel.INFO, "No %s file was found.", "sentry-debug-meta.properties");
            return null;
        }
        return arrayList;
    }

    @Override // g5.InterfaceC1014h
    public void onCancel() {
        this.f9933L = null;
    }

    public void p(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.Y y2 = (B0.Y) this.f9933L;
        H h6 = y2.f475v.f400Q;
        B0.C c7 = y2.f477x;
        if (c7 != null) {
            c7.p().f467n.p(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void q(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.q(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void r(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.r(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void s(B0.C c6, Bundle bundle, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.s(c6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void t(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.t(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public String toString() {
        switch (this.f9932H) {
            case 5:
                StringBuilder sb = new StringBuilder(RecognitionOptions.ITF);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((InterfaceC0722u) this.f9933L).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 29:
                return ((HashMap) this.f9933L).toString();
            default:
                return super.toString();
        }
    }

    public void u(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.u(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void v(B0.C c6, View view, boolean z3) {
        i.f("f", c6);
        i.f("v", view);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.v(c6, view, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void w(B0.C c6, boolean z3) {
        i.f("f", c6);
        B0.C c7 = ((B0.Y) this.f9933L).f477x;
        if (c7 != null) {
            c7.p().f467n.w(c6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9934M).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void x(String str, PrintWriter printWriter) {
        boolean z3;
        E0.c cVar = (E0.c) this.f9934M;
        if (cVar.f785d.f5262M > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            int i6 = 0;
            while (true) {
                Y.l lVar = cVar.f785d;
                if (i6 < lVar.f5262M) {
                    E0.a aVar = (E0.a) lVar.f5261L[i6];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(cVar.f785d.f5260H[i6]);
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    printWriter.print(str2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    printWriter.println((Object) null);
                    printWriter.print(str2);
                    printWriter.print("mLoader=");
                    printWriter.println(aVar.f779l);
                    C1560d c1560d = aVar.f779l;
                    String str3 = str2 + "  ";
                    c1560d.getClass();
                    printWriter.print(str3);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(c1560d.f12419a);
                    if (c1560d.f12420b || c1560d.f12423e) {
                        printWriter.print(str3);
                        printWriter.print("mStarted=");
                        printWriter.print(c1560d.f12420b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(c1560d.f12423e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (c1560d.f12421c || c1560d.f12422d) {
                        printWriter.print(str3);
                        printWriter.print("mAbandoned=");
                        printWriter.print(c1560d.f12421c);
                        printWriter.print(" mReset=");
                        printWriter.println(c1560d.f12422d);
                    }
                    if (c1560d.f12425g != null) {
                        printWriter.print(str3);
                        printWriter.print("mTask=");
                        printWriter.print(c1560d.f12425g);
                        printWriter.print(" waiting=");
                        c1560d.f12425g.getClass();
                        printWriter.println(false);
                    }
                    if (c1560d.f12426h != null) {
                        printWriter.print(str3);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(c1560d.f12426h);
                        printWriter.print(" waiting=");
                        c1560d.f12426h.getClass();
                        printWriter.println(false);
                    }
                    if (aVar.f781n != null) {
                        printWriter.print(str2);
                        printWriter.print("mCallbacks=");
                        printWriter.println(aVar.f781n);
                        E0.b bVar = aVar.f781n;
                        bVar.getClass();
                        printWriter.print(str2 + "  ");
                        printWriter.print("mDeliveredData=");
                        printWriter.println(bVar.f783b);
                    }
                    printWriter.print(str2);
                    printWriter.print("mData=");
                    C1560d c1560d2 = aVar.f779l;
                    Object d6 = aVar.d();
                    c1560d2.getClass();
                    StringBuilder sb = new StringBuilder(64);
                    if (d6 == null) {
                        sb.append("null");
                    } else {
                        Class<?> cls = d6.getClass();
                        sb.append(cls.getSimpleName());
                        sb.append("{");
                        sb.append(Integer.toHexString(System.identityHashCode(cls)));
                        sb.append("}");
                    }
                    printWriter.println(sb.toString());
                    printWriter.print(str2);
                    printWriter.print("mStarted=");
                    if (aVar.f5982c > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    printWriter.println(z3);
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a8, code lost:
    
        r0 = new C4.b[]{r7, r5}[1].f727b;
        r2 = r23 - r0.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b5, code lost:
    
        if (r6 >= r2) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b7, code lost:
    
        r22[r4 + r6] = 0;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01bf, code lost:
    
        java.lang.System.arraycopy(r0, 0, r22, r4 + r2, r0.length);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01c5, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(int[] iArr, int i6) {
        C4.b bVar;
        C4.b bVar2;
        C4.b bVar3;
        C4.a aVar = (C4.a) this.f9933L;
        if (i6 != 0) {
            int length = iArr.length - i6;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.f9934M;
                int i7 = 1;
                int i8 = 0;
                if (i6 >= arrayList.size()) {
                    C4.b bVar4 = (C4.b) arrayList.get(arrayList.size() - 1);
                    int size = arrayList.size();
                    while (size <= i6) {
                        int[] iArr2 = {i7, aVar.f720a[(size - 1) + aVar.f725f]};
                        if (iArr2[i8] == 0) {
                            int i9 = i7;
                            while (i9 < 2 && iArr2[i9] == 0) {
                                i9++;
                            }
                            if (i9 == 2) {
                                iArr2 = new int[]{i8};
                            } else {
                                int i10 = 2 - i9;
                                int[] iArr3 = new int[i10];
                                System.arraycopy(iArr2, i9, iArr3, i8, i10);
                                iArr2 = iArr3;
                            }
                        }
                        C4.a aVar2 = bVar4.f726a;
                        if (aVar2.equals(aVar)) {
                            int[] iArr4 = bVar4.f727b;
                            if (iArr4[i8] == 0 || iArr2[i8] == 0) {
                                bVar4 = aVar2.f722c;
                            } else {
                                int length2 = iArr4.length;
                                int length3 = iArr2.length;
                                int[] iArr5 = new int[(length2 + length3) - i7];
                                for (int i11 = i8; i11 < length2; i11++) {
                                    int i12 = iArr4[i11];
                                    int i13 = 0;
                                    while (i13 < length3) {
                                        int i14 = i11 + i13;
                                        int i15 = i13;
                                        iArr5[i14] = iArr5[i14] ^ aVar2.a(i12, iArr2[i15]);
                                        i13 = i15 + 1;
                                    }
                                }
                                bVar4 = new C4.b(aVar2, iArr5);
                            }
                            arrayList.add(bVar4);
                            size++;
                            i7 = 1;
                            i8 = 0;
                        } else {
                            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                        }
                    }
                }
                C4.b bVar5 = (C4.b) arrayList.get(i6);
                int[] iArr6 = new int[length];
                System.arraycopy(iArr, 0, iArr6, 0, length);
                if (length != 0) {
                    if (length > 1 && iArr6[0] == 0) {
                        int i16 = 1;
                        while (i16 < length && iArr6[i16] == 0) {
                            i16++;
                        }
                        if (i16 == length) {
                            iArr6 = new int[]{0};
                        } else {
                            int i17 = length - i16;
                            int[] iArr7 = new int[i17];
                            System.arraycopy(iArr6, i16, iArr7, 0, i17);
                            iArr6 = iArr7;
                        }
                    }
                    if (i6 >= 0) {
                        int length4 = iArr6.length;
                        int[] iArr8 = new int[length4 + i6];
                        for (int i18 = 0; i18 < length4; i18++) {
                            iArr8[i18] = aVar.a(iArr6[i18], 1);
                        }
                        C4.b bVar6 = new C4.b(aVar, iArr8);
                        C4.a aVar3 = bVar5.f726a;
                        int[] iArr9 = bVar5.f727b;
                        boolean equals = aVar.equals(aVar3);
                        C4.b bVar7 = aVar.f722c;
                        if (equals) {
                            if (iArr9[0] != 0) {
                                if (iArr9[(iArr9.length - 1) - bVar5.b()] != 0) {
                                    int i19 = aVar.f720a[(aVar.f723d - aVar.f721b[r6]) - 1];
                                    C4.b bVar8 = bVar7;
                                    while (true) {
                                        int[] iArr10 = bVar6.f727b;
                                        if (bVar6.b() < bVar5.b() || iArr10[0] == 0) {
                                            break;
                                        }
                                        int b6 = bVar6.b() - bVar5.b();
                                        int a6 = aVar.a(iArr10[(iArr10.length - 1) - bVar6.b()], i19);
                                        C4.a aVar4 = bVar5.f726a;
                                        if (b6 >= 0) {
                                            if (a6 == 0) {
                                                bVar2 = aVar4.f722c;
                                                bVar = bVar5;
                                            } else {
                                                int length5 = iArr9.length;
                                                int[] iArr11 = new int[length5 + b6];
                                                int i20 = 0;
                                                while (i20 < length5) {
                                                    iArr11[i20] = aVar4.a(iArr9[i20], a6);
                                                    i20++;
                                                    bVar5 = bVar5;
                                                }
                                                bVar = bVar5;
                                                bVar2 = new C4.b(aVar4, iArr11);
                                            }
                                            if (b6 >= 0) {
                                                if (a6 == 0) {
                                                    bVar3 = bVar7;
                                                } else {
                                                    int[] iArr12 = new int[b6 + 1];
                                                    iArr12[0] = a6;
                                                    bVar3 = new C4.b(aVar, iArr12);
                                                }
                                                bVar8 = bVar8.a(bVar3);
                                                bVar6 = bVar6.a(bVar2);
                                                bVar5 = bVar;
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        } else {
                                            throw new IllegalArgumentException();
                                        }
                                    }
                                } else {
                                    throw new ArithmeticException();
                                }
                            } else {
                                throw new IllegalArgumentException("Divide by 0");
                            }
                        } else {
                            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IllegalArgumentException("No data bytes provided");
            }
        } else {
            throw new IllegalArgumentException("No error correction bytes");
        }
    }

    public View z(int i6, int i7, int i8, int i9) {
        int i10;
        M m6 = (M) this.f9934M;
        N n6 = (N) this.f9933L;
        int J6 = n6.J();
        int r6 = n6.r();
        if (i7 > i6) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        View view = null;
        while (i6 != i7) {
            View I4 = n6.I(i6);
            int y2 = n6.y(I4);
            int M6 = n6.M(I4);
            m6.f1781b = J6;
            m6.f1782c = r6;
            m6.f1783d = y2;
            m6.f1784e = M6;
            if (i8 != 0) {
                m6.f1780a = i8;
                if (m6.a()) {
                    return I4;
                }
            }
            if (i9 != 0) {
                m6.f1780a = i9;
                if (m6.a()) {
                    view = I4;
                }
            }
            i6 += i10;
        }
        return view;
    }

    public /* synthetic */ b(int i6, boolean z3) {
        this.f9932H = i6;
    }

    public /* synthetic */ b(Object obj, int i6, Object obj2) {
        this.f9932H = i6;
        this.f9933L = obj;
        this.f9934M = obj2;
    }

    public /* synthetic */ b(Object obj, l lVar, int i6) {
        this.f9932H = i6;
        this.f9934M = obj;
        this.f9933L = lVar;
    }

    public b(V2.g gVar) {
        this.f9932H = 28;
        new HashMap();
        new HashMap();
        v.g(gVar);
        this.f9933L = gVar;
    }

    public b(Context context) {
        this.f9932H = 17;
        this.f9934M = new AtomicLong(-1L);
        this.f9933L = new AbstractC1711g(context, null, C1886b.f14042k, new v2.n("mlkit:vision"), C1710f.f13021c);
    }

    public b(C1567k c1567k) {
        this.f9932H = 19;
        this.f9934M = new Object();
        this.f9933L = c1567k;
        R4.b();
    }

    public b(InterfaceC1012f interfaceC1012f) {
        this.f9932H = 21;
        i.f("binaryMessenger", interfaceC1012f);
        e3.m mVar = new e3.m(interfaceC1012f, "dev.steenbakker.mobile_scanner/scanner/event");
        this.f9934M = mVar;
        mVar.U(this);
    }

    public b(B0.Y y2) {
        this.f9932H = 3;
        this.f9933L = y2;
        this.f9934M = new CopyOnWriteArrayList();
    }

    public b(ILogger iLogger) {
        this.f9932H = 0;
        ClassLoader classLoader = b.class.getClassLoader();
        this.f9933L = iLogger;
        this.f9934M = io.sentry.util.a.d(classLoader);
    }

    public b(C4.a aVar) {
        this.f9932H = 4;
        this.f9933L = aVar;
        ArrayList arrayList = new ArrayList();
        this.f9934M = arrayList;
        arrayList.add(new C4.b(aVar, new int[]{1}));
    }

    public b(int i6) {
        this.f9932H = i6;
        switch (i6) {
            case 26:
                this.f9933L = new ReentrantLock();
                this.f9934M = new LinkedHashMap();
                return;
            default:
                this.f9933L = (ImageCaptureFailedForSpecificCombinationQuirk) M.a.f1955a.b(ImageCaptureFailedForSpecificCombinationQuirk.class);
                this.f9934M = (PreviewGreenTintQuirk) M.a.f1955a.b(PreviewGreenTintQuirk.class);
                return;
        }
    }

    public b(InterfaceC0722u interfaceC0722u, a0 a0Var) {
        this.f9932H = 5;
        this.f9933L = interfaceC0722u;
        C1567k c1567k = new C1567k(a0Var, E0.c.f784f);
        String canonicalName = E0.c.class.getCanonicalName();
        if (canonicalName != null) {
            this.f9934M = (E0.c) c1567k.n(E0.c.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public b(String str) {
        this.f9932H = 7;
        this.f9934M = new LinkedHashMap();
        this.f9933L = str;
    }

    public b(t3.f fVar) {
        this.f9932H = 9;
        this.f9934M = fVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [L0.M, java.lang.Object] */
    public b(N n6) {
        this.f9932H = 11;
        this.f9933L = n6;
        ?? obj = new Object();
        obj.f1780a = 0;
        this.f9934M = obj;
    }

    public b(Animator animator) {
        this.f9932H = 2;
        this.f9933L = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9934M = animatorSet;
        animatorSet.play(animator);
    }
}
