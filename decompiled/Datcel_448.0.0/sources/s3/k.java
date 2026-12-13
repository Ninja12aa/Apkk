package s3;

import C0.C0030x;
import C4.o;
import D4.B;
import E0.C0039d;
import E0.x;
import H1.C;
import H1.H;
import I.C0065n;
import I.C0066o;
import I.C0068q;
import J2.M;
import J5.AbstractC0127e;
import J5.u;
import L0.w;
import N4.N;
import N4.X;
import N4.Y;
import N4.Z;
import N4.f0;
import N4.g0;
import N4.r0;
import S0.a0;
import U.L;
import X4.AbstractC0315o;
import X4.C0302b;
import X4.C0316p;
import Y4.C0329g;
import Z6.p;
import a1.C0355g;
import a1.I;
import a1.t;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.LocationManager;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.r;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.D;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.messaging.FirebaseMessagingService;
import d3.C0652a;
import d6.C0659c;
import g0.C0731d;
import g0.C0742o;
import g0.C0745r;
import g0.C0748u;
import g0.InterfaceC0741n;
import g0.v;
import g5.C0759b;
import g5.C0764g;
import h0.C0777a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.FlutterCallbackInformation;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import k.C0887G;
import m5.InterfaceC0992a;
import o0.C1022c;
import o4.AbstractC1032b;
import o5.s;
import org.apache.tika.metadata.TikaCoreProperties;
import org.json.JSONException;
import org.json.JSONObject;
import r2.AbstractC1195i;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class k implements p, C, M4.a, M, W.h, Continuation, Z6.d, InterfaceC0992a {

    /* renamed from: e, reason: collision with root package name */
    public static k f16018e;

    /* renamed from: f, reason: collision with root package name */
    public static k f16019f;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16020a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16021b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16022c;

    /* renamed from: d, reason: collision with root package name */
    public Object f16023d;

    public /* synthetic */ k(int i9) {
        this.f16020a = i9;
    }

    public static final k A(g0 g0Var) {
        if (g0Var.z() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        ArrayList arrayList = new ArrayList(g0Var.z());
        for (f0 f0Var : g0Var.A()) {
            f0Var.getClass();
            try {
                try {
                    C4.b a2 = com.google.crypto.tink.internal.l.f10766b.a(r.e(f0Var.A().B(), f0Var.A().C(), f0Var.A().A(), f0Var.C(), f0Var.C() == r0.RAW ? null : Integer.valueOf(f0Var.B())));
                    int ordinal = f0Var.D().ordinal();
                    if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new C4.h(a2));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            } catch (GeneralSecurityException e9) {
                throw new B6.b("Creating a protokey serialization failed", e9);
            }
        }
        return new k(g0Var, Collections.unmodifiableList(arrayList));
    }

    public static final k Q(C4.f fVar, I4.b bVar) {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) fVar.f1092b;
        try {
            N A8 = N.A(byteArrayInputStream, C0600p.a());
            byteArrayInputStream.close();
            if (A8.y().size() == 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            try {
                g0 E8 = g0.E(bVar.b(A8.y().y(), bArr), C0600p.a());
                if (E8.z() > 0) {
                    return A(E8);
                }
                throw new GeneralSecurityException("empty keyset");
            } catch (D unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static synchronized k Y(Context context) {
        k kVar;
        synchronized (k.class) {
            Context applicationContext = context.getApplicationContext();
            synchronized (k.class) {
                kVar = f16018e;
                if (kVar == null) {
                    kVar = new k(applicationContext);
                    f16018e = kVar;
                }
            }
            return kVar;
        }
        return kVar;
    }

    public static boolean u(Editable editable, KeyEvent keyEvent, boolean z8) {
        v[] vVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vVarArr = (v[]) editable.getSpans(selectionStart, selectionEnd, v.class)) != null && vVarArr.length > 0) {
                for (v vVar : vVarArr) {
                    int spanStart = editable.getSpanStart(vVar);
                    int spanEnd = editable.getSpanEnd(vVar);
                    if ((z8 && spanStart == selectionStart) || ((!z8 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public View B(int i9) {
        return ((RecyclerView) ((x) this.f16021b).f2012b).getChildAt(E(i9));
    }

    public int C() {
        return ((RecyclerView) ((x) this.f16021b).f2012b).getChildCount() - ((ArrayList) this.f16023d).size();
    }

    public long D() {
        a1.n nVar = (a1.n) this.f16023d;
        if (nVar != null) {
            return nVar.f8368d;
        }
        return -1L;
    }

    public int E(int i9) {
        if (i9 < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((x) this.f16021b).f2012b).getChildCount();
        int i10 = i9;
        while (i10 < childCount) {
            F0.l lVar = (F0.l) this.f16022c;
            int F5 = i9 - (i10 - lVar.F(i10));
            if (F5 == 0) {
                while (lVar.I(i10)) {
                    i10++;
                }
                return i10;
            }
            i10 += F5;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object F(Class cls) {
        Class cls2;
        Object obj;
        Object obj2;
        AtomicReference atomicReference = o.f1110a;
        try {
            cls2 = com.google.crypto.tink.internal.k.f10764b.a(cls);
        } catch (GeneralSecurityException unused) {
            cls2 = null;
        }
        if (cls2 == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        int i9 = C4.p.f1114a;
        g0 g0Var = (g0) this.f16021b;
        int B8 = g0Var.B();
        Iterator it = g0Var.A().iterator();
        boolean z8 = true;
        int i10 = 0;
        boolean z9 = false;
        while (true) {
            boolean hasNext = it.hasNext();
            Z z10 = Z.ENABLED;
            if (!hasNext) {
                if (i10 == 0) {
                    throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
                }
                if (!z9 && !z8) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                C4.k kVar = new C4.k();
                kVar.f1097b = new ConcurrentHashMap();
                kVar.f1098c = new ArrayList();
                kVar.f1096a = cls2;
                kVar.f1100e = L4.a.f4329b;
                if (((ConcurrentHashMap) kVar.f1097b) == null) {
                    throw new IllegalStateException("setAnnotations cannot be called after build");
                }
                kVar.f1100e = (L4.a) this.f16023d;
                for (int i11 = 0; i11 < g0Var.z(); i11++) {
                    f0 y8 = g0Var.y(i11);
                    if (y8.D().equals(z10)) {
                        try {
                            Y A8 = y8.A();
                            AtomicReference atomicReference2 = o.f1110a;
                            obj = o.c(A8.B(), A8.C(), cls2);
                        } catch (GeneralSecurityException e9) {
                            if (!e9.getMessage().contains("No key manager found for key type ") && !e9.getMessage().contains(" not supported by key manager of type ")) {
                                throw e9;
                            }
                            obj = null;
                        }
                        List list = (List) this.f16022c;
                        if (list.get(i11) != null) {
                            try {
                                obj2 = o.b(((C4.h) list.get(i11)).f1094a, cls2);
                            } catch (GeneralSecurityException unused2) {
                            }
                            if (obj2 != null && obj == null) {
                                throw new GeneralSecurityException("Unable to get primitive " + cls2 + " for key of type " + y8.A().B());
                            }
                            if (y8.B() != g0Var.B()) {
                                kVar.e(obj2, obj, y8, true);
                            } else {
                                kVar.e(obj2, obj, y8, false);
                            }
                        }
                        obj2 = null;
                        if (obj2 != null) {
                        }
                        if (y8.B() != g0Var.B()) {
                        }
                    }
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) kVar.f1097b;
                if (concurrentHashMap == null) {
                    throw new IllegalStateException("build cannot be called twice");
                }
                ArrayList arrayList = (ArrayList) kVar.f1098c;
                C4.l lVar = (C4.l) kVar.f1099d;
                L4.a aVar = (L4.a) kVar.f1100e;
                Class cls3 = (Class) kVar.f1096a;
                p2.b bVar = new p2.b(concurrentHashMap, arrayList, lVar, aVar, cls3);
                kVar.f1097b = null;
                AtomicReference atomicReference3 = o.f1110a;
                HashMap hashMap = ((q) com.google.crypto.tink.internal.k.f10764b.f10765a.get()).f10775b;
                if (!hashMap.containsKey(cls)) {
                    throw new GeneralSecurityException("No wrapper found for " + cls);
                }
                C4.n nVar = (C4.n) hashMap.get(cls);
                if (cls3.equals(nVar.a()) && nVar.a().equals(cls3)) {
                    return nVar.b(bVar);
                }
                throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
            }
            f0 f0Var = (f0) it.next();
            if (f0Var.D() == z10) {
                if (!f0Var.E()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(f0Var.B())));
                }
                if (f0Var.C() == r0.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(f0Var.B())));
                }
                if (f0Var.D() == Z.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(f0Var.B())));
                }
                if (f0Var.B() == B8) {
                    if (z9) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z9 = true;
                }
                if (f0Var.A().A() != X.ASYMMETRIC_PUBLIC) {
                    z8 = false;
                }
                i10++;
            }
        }
    }

    public View G(int i9) {
        return ((RecyclerView) ((x) this.f16021b).f2012b).getChildAt(i9);
    }

    public int H() {
        return ((RecyclerView) ((x) this.f16021b).f2012b).getChildCount();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(79:5|(2:7|(2:9|(2:10|(2:12|(3:14|15|(1:17)(0))(1:18))(1:19)))(0))(0)|20|(76:242|243|(1:24)|25|26|27|(1:29)|239|31|32|(3:214|215|(71:217|(63:219|(1:221)|35|(1:37)|38|(1:40)|41|(2:43|(1:198)(53:47|48|(1:50)|51|(1:53)(2:188|(1:193)(1:192))|(1:55)|56|(1:58)(5:176|(1:178)|179|(1:181)(1:187)|(1:183)(2:184|(1:186)))|59|(1:61)(6:158|(4:161|(2:169|170)(1:167)|168|159)|171|172|(1:174)|175)|62|(1:64)(1:157)|(1:66)|67|(37:153|154|(1:73)|74|(1:76)|77|(31:144|(1:148)|(1:81)|82|(27:139|(1:143)|(1:86)|87|(23:136|(1:138)|(1:91)|92|(1:94)|95|(1:97)|98|(3:100|(1:105)(1:103)|104)|106|(1:108)|109|(1:111)|112|(1:114)|115|(1:135)|117|(4:124|125|(1:127)(1:130)|128)|119|(1:121)|122|123)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)|69|(37:149|150|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)|71|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123))(1:213)|199|(2:208|209)|(1:207)(1:206)|48|(0)|51|(0)(0)|(0)|56|(0)(0)|59|(0)(0)|62|(0)(0)|(0)|67|(0)|69|(0)|71|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)|222|(66:224|(1:226)|35|(0)|38|(0)|41|(0)(0)|199|(1:201)|208|209|(1:204)|207|48|(0)|51|(0)(0)|(0)|56|(0)(0)|59|(0)(0)|62|(0)(0)|(0)|67|(0)|69|(0)|71|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)(1:235)|227|(3:229|(1:231)(1:233)|232)|234|35|(0)|38|(0)|41|(0)(0)|199|(0)|208|209|(0)|207|48|(0)|51|(0)(0)|(0)|56|(0)(0)|59|(0)(0)|62|(0)(0)|(0)|67|(0)|69|(0)|71|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123))|34|35|(0)|38|(0)|41|(0)(0)|199|(0)|208|209|(0)|207|48|(0)|51|(0)(0)|(0)|56|(0)(0)|59|(0)(0)|62|(0)(0)|(0)|67|(0)|69|(0)|71|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123)|22|(0)|25|26|27|(0)|239|31|32|(0)|34|35|(0)|38|(0)|41|(0)(0)|199|(0)|208|209|(0)|207|48|(0)|51|(0)(0)|(0)|56|(0)(0)|59|(0)(0)|62|(0)(0)|(0)|67|(0)|69|(0)|71|(0)|74|(0)|77|(0)|79|(0)|82|(0)|84|(0)|87|(0)|89|(0)|92|(0)|95|(0)|98|(0)|106|(0)|109|(0)|112|(0)|115|(0)|117|(0)|119|(0)|122|123) */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x020f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0210, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x00c7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x00c8, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c3, code lost:
    
        if (r0 != null) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0511 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x037e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1 A[Catch: NameNotFoundException -> 0x00c7, TRY_LEAVE, TryCatch #0 {NameNotFoundException -> 0x00c7, blocks: (B:27:0x00bb, B:29:0x00c1), top: B:26:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0498  */
    /* JADX WARN: Type inference failed for: r0v106, types: [int] */
    /* JADX WARN: Type inference failed for: r0v135 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v182 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean I() {
        u uVar;
        FirebaseMessagingService firebaseMessagingService;
        x xVar;
        Bundle bundle;
        NotificationChannel notificationChannel;
        String string;
        NotificationChannel notificationChannel2;
        NotificationChannel notificationChannel3;
        String packageName;
        PackageManager packageManager;
        String w9;
        String w10;
        String y8;
        int i9;
        int i10;
        int i11;
        String y9;
        Uri defaultUri;
        String y10;
        Intent launchIntentForPackage;
        PendingIntent activity;
        PendingIntent broadcast;
        String y11;
        Integer valueOf;
        String y12;
        Integer p9;
        Integer p10;
        Integer p11;
        Long v9;
        long[] A8;
        int[] r9;
        ?? r02;
        String y13;
        int i12;
        ApplicationInfo applicationInfo;
        if (((x) this.f16023d).n("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.f16022c;
        if (!((KeyguardManager) firebaseMessagingService2.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService2.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            return false;
                        }
                    }
                }
            }
        }
        String y14 = ((x) this.f16023d).y("gcm.n.image");
        if (!TextUtils.isEmpty(y14)) {
            try {
                uVar = new u(new URL(y14));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + y14);
            }
            if (uVar != null) {
                ExecutorService executorService = (ExecutorService) this.f16021b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                uVar.f3952b = executorService.submit(new A6.l(17, uVar, taskCompletionSource));
                uVar.f3953c = taskCompletionSource.getTask();
            }
            firebaseMessagingService = (FirebaseMessagingService) this.f16022c;
            xVar = (x) this.f16023d;
            AtomicInteger atomicInteger = AbstractC0127e.f3911a;
            applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 128);
            if (applicationInfo != null) {
                bundle = applicationInfo.metaData;
            }
            bundle = Bundle.EMPTY;
            Bundle bundle2 = bundle;
            String y15 = xVar.y("gcm.n.android_channel_id");
            if (Build.VERSION.SDK_INT >= 26) {
                if (firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 0).targetSdkVersion >= 26) {
                    NotificationManager notificationManager = (NotificationManager) firebaseMessagingService.getSystemService(NotificationManager.class);
                    if (!TextUtils.isEmpty(y15)) {
                        notificationChannel3 = notificationManager.getNotificationChannel(y15);
                        if (notificationChannel3 == null) {
                            Log.w("FirebaseMessaging", "Notification Channel requested (" + y15 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                        }
                        packageName = firebaseMessagingService.getPackageName();
                        Resources resources = firebaseMessagingService.getResources();
                        packageManager = firebaseMessagingService.getPackageManager();
                        C0068q c0068q = new C0068q(firebaseMessagingService, y15);
                        w9 = xVar.w(resources, packageName, "gcm.n.title");
                        if (!TextUtils.isEmpty(w9)) {
                            c0068q.f2984e = C0068q.b(w9);
                        }
                        w10 = xVar.w(resources, packageName, "gcm.n.body");
                        if (!TextUtils.isEmpty(w10)) {
                            c0068q.f2985f = C0068q.b(w10);
                            C0066o c0066o = new C0066o(0);
                            c0066o.f2970f = C0068q.b(w10);
                            c0068q.f(c0066o);
                        }
                        y8 = xVar.y("gcm.n.icon");
                        if (TextUtils.isEmpty(y8)) {
                            i9 = 1;
                        } else {
                            i11 = resources.getIdentifier(y8, "drawable", packageName);
                            if ((i11 != 0 && AbstractC0127e.a(resources, i11)) || ((i11 = resources.getIdentifier(y8, "mipmap", packageName)) != 0 && AbstractC0127e.a(resources, i11))) {
                                i9 = 1;
                                c0068q.f2977G.icon = i11;
                                y9 = xVar.y("gcm.n.sound2");
                                if (TextUtils.isEmpty(y9)) {
                                    y9 = xVar.y("gcm.n.sound");
                                }
                                if (!TextUtils.isEmpty(y9)) {
                                    defaultUri = null;
                                } else if ("default".equals(y9) || resources.getIdentifier(y9, "raw", packageName) == 0) {
                                    defaultUri = RingtoneManager.getDefaultUri(2);
                                } else {
                                    defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + y9);
                                }
                                if (defaultUri != null) {
                                    c0068q.e(defaultUri);
                                }
                                y10 = xVar.y("gcm.n.click_action");
                                if (TextUtils.isEmpty(y10)) {
                                    launchIntentForPackage = new Intent(y10);
                                    launchIntentForPackage.setPackage(packageName);
                                    launchIntentForPackage.setFlags(268435456);
                                } else {
                                    String y16 = xVar.y("gcm.n.link_android");
                                    if (TextUtils.isEmpty(y16)) {
                                        y16 = xVar.y("gcm.n.link");
                                    }
                                    Uri parse = !TextUtils.isEmpty(y16) ? Uri.parse(y16) : null;
                                    if (parse != null) {
                                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                                        launchIntentForPackage.setPackage(packageName);
                                        launchIntentForPackage.setData(parse);
                                    } else {
                                        launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                        if (launchIntentForPackage == null) {
                                            Log.w("FirebaseMessaging", "No activity found to launch app");
                                        }
                                    }
                                }
                                AtomicInteger atomicInteger2 = AbstractC0127e.f3911a;
                                if (launchIntentForPackage != null) {
                                    activity = null;
                                } else {
                                    launchIntentForPackage.addFlags(67108864);
                                    Bundle bundle3 = (Bundle) xVar.f2012b;
                                    Bundle bundle4 = new Bundle(bundle3);
                                    for (String str : bundle3.keySet()) {
                                        if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                                            bundle4.remove(str);
                                        }
                                    }
                                    launchIntentForPackage.putExtras(bundle4);
                                    if (xVar.n("google.c.a.e")) {
                                        launchIntentForPackage.putExtra("gcm.n.analytics_data", xVar.E());
                                    }
                                    activity = PendingIntent.getActivity(firebaseMessagingService, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
                                }
                                c0068q.f2986g = activity;
                                broadcast = xVar.n("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(xVar.E())), 1140850688);
                                if (broadcast != null) {
                                    c0068q.f2977G.deleteIntent = broadcast;
                                }
                                y11 = xVar.y("gcm.n.color");
                                if (!TextUtils.isEmpty(y11)) {
                                    try {
                                        valueOf = Integer.valueOf(Color.parseColor(y11));
                                    } catch (IllegalArgumentException unused2) {
                                        Log.w("FirebaseMessaging", "Color is invalid: " + y11 + ". Notification will use default color.");
                                    }
                                    if (valueOf != null) {
                                        c0068q.f3003z = valueOf.intValue();
                                    }
                                    c0068q.c(16, !xVar.n("gcm.n.sticky"));
                                    c0068q.f2998u = xVar.n("gcm.n.local_only");
                                    y12 = xVar.y("gcm.n.ticker");
                                    if (y12 != null) {
                                        c0068q.f2977G.tickerText = C0068q.b(y12);
                                    }
                                    p9 = xVar.p("gcm.n.notification_priority");
                                    if (p9 != null) {
                                        if (p9.intValue() < -2 || p9.intValue() > 2) {
                                            Log.w("FirebaseMessaging", "notificationPriority is invalid " + p9 + ". Skipping setting notificationPriority.");
                                        }
                                        if (p9 != null) {
                                            c0068q.f2990k = p9.intValue();
                                        }
                                        p10 = xVar.p("gcm.n.visibility");
                                        if (p10 != null) {
                                            if (p10.intValue() < -1 || p10.intValue() > i9) {
                                                Log.w("NotificationParams", "visibility is invalid: " + p10 + ". Skipping setting visibility.");
                                            }
                                            if (p10 != null) {
                                                c0068q.f2971A = p10.intValue();
                                            }
                                            p11 = xVar.p("gcm.n.notification_count");
                                            if (p11 != null) {
                                                if (p11.intValue() < 0) {
                                                    Log.w("FirebaseMessaging", "notificationCount is invalid: " + p11 + ". Skipping setting notificationCount.");
                                                }
                                                if (p11 != null) {
                                                    c0068q.f2989j = p11.intValue();
                                                }
                                                v9 = xVar.v();
                                                if (v9 != null) {
                                                    c0068q.l = true;
                                                    c0068q.f2977G.when = v9.longValue();
                                                }
                                                A8 = xVar.A();
                                                if (A8 != null) {
                                                    c0068q.f2977G.vibrate = A8;
                                                }
                                                r9 = xVar.r();
                                                if (r9 != null) {
                                                    int i13 = r9[0];
                                                    int i14 = r9[1];
                                                    int i15 = r9[2];
                                                    Notification notification = c0068q.f2977G;
                                                    notification.ledARGB = i13;
                                                    notification.ledOnMS = i14;
                                                    notification.ledOffMS = i15;
                                                    notification.flags = ((i14 == 0 || i15 == 0) ? 0 : 1) | ((-2) & notification.flags);
                                                }
                                                boolean n2 = xVar.n("gcm.n.default_sound");
                                                boolean z8 = n2;
                                                if (xVar.n("gcm.n.default_vibrate_timings")) {
                                                    z8 = (n2 ? 1 : 0) | 2;
                                                }
                                                r02 = z8;
                                                if (xVar.n("gcm.n.default_light_settings")) {
                                                    r02 = (z8 ? 1 : 0) | 4;
                                                }
                                                Notification notification2 = c0068q.f2977G;
                                                notification2.defaults = r02;
                                                if ((r02 & 4) != 0) {
                                                    notification2.flags |= 1;
                                                }
                                                y13 = xVar.y("gcm.n.tag");
                                                if (TextUtils.isEmpty(y13)) {
                                                    y13 = "FCM-Notification:" + SystemClock.uptimeMillis();
                                                }
                                                String str2 = y13;
                                                if (uVar != null) {
                                                    try {
                                                        Task task = uVar.f3953c;
                                                        com.google.android.gms.common.internal.D.g(task);
                                                        Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                                                        c0068q.d(bitmap);
                                                        C0065n c0065n = new C0065n();
                                                        c0065n.f2965e = bitmap == null ? null : IconCompat.f(bitmap);
                                                        c0065n.f2966f = null;
                                                        c0065n.f2967g = true;
                                                        c0068q.f(c0065n);
                                                    } catch (InterruptedException unused3) {
                                                        Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                                                        uVar.close();
                                                        Thread.currentThread().interrupt();
                                                    } catch (ExecutionException e9) {
                                                        Log.w("FirebaseMessaging", "Failed to download image: " + e9.getCause());
                                                    } catch (TimeoutException unused4) {
                                                        Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                                                        uVar.close();
                                                    }
                                                }
                                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                                    Log.d("FirebaseMessaging", "Showing notification");
                                                }
                                                ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str2, 0, c0068q.a());
                                                return true;
                                            }
                                            p11 = null;
                                            if (p11 != null) {
                                            }
                                            v9 = xVar.v();
                                            if (v9 != null) {
                                            }
                                            A8 = xVar.A();
                                            if (A8 != null) {
                                            }
                                            r9 = xVar.r();
                                            if (r9 != null) {
                                            }
                                            boolean n22 = xVar.n("gcm.n.default_sound");
                                            boolean z82 = n22;
                                            if (xVar.n("gcm.n.default_vibrate_timings")) {
                                            }
                                            r02 = z82;
                                            if (xVar.n("gcm.n.default_light_settings")) {
                                            }
                                            Notification notification22 = c0068q.f2977G;
                                            notification22.defaults = r02;
                                            if ((r02 & 4) != 0) {
                                            }
                                            y13 = xVar.y("gcm.n.tag");
                                            if (TextUtils.isEmpty(y13)) {
                                            }
                                            String str22 = y13;
                                            if (uVar != null) {
                                            }
                                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                            }
                                            ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str22, 0, c0068q.a());
                                            return true;
                                        }
                                        p10 = null;
                                        if (p10 != null) {
                                        }
                                        p11 = xVar.p("gcm.n.notification_count");
                                        if (p11 != null) {
                                        }
                                        p11 = null;
                                        if (p11 != null) {
                                        }
                                        v9 = xVar.v();
                                        if (v9 != null) {
                                        }
                                        A8 = xVar.A();
                                        if (A8 != null) {
                                        }
                                        r9 = xVar.r();
                                        if (r9 != null) {
                                        }
                                        boolean n222 = xVar.n("gcm.n.default_sound");
                                        boolean z822 = n222;
                                        if (xVar.n("gcm.n.default_vibrate_timings")) {
                                        }
                                        r02 = z822;
                                        if (xVar.n("gcm.n.default_light_settings")) {
                                        }
                                        Notification notification222 = c0068q.f2977G;
                                        notification222.defaults = r02;
                                        if ((r02 & 4) != 0) {
                                        }
                                        y13 = xVar.y("gcm.n.tag");
                                        if (TextUtils.isEmpty(y13)) {
                                        }
                                        String str222 = y13;
                                        if (uVar != null) {
                                        }
                                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                                        }
                                        ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str222, 0, c0068q.a());
                                        return true;
                                    }
                                    p9 = null;
                                    if (p9 != null) {
                                    }
                                    p10 = xVar.p("gcm.n.visibility");
                                    if (p10 != null) {
                                    }
                                    p10 = null;
                                    if (p10 != null) {
                                    }
                                    p11 = xVar.p("gcm.n.notification_count");
                                    if (p11 != null) {
                                    }
                                    p11 = null;
                                    if (p11 != null) {
                                    }
                                    v9 = xVar.v();
                                    if (v9 != null) {
                                    }
                                    A8 = xVar.A();
                                    if (A8 != null) {
                                    }
                                    r9 = xVar.r();
                                    if (r9 != null) {
                                    }
                                    boolean n2222 = xVar.n("gcm.n.default_sound");
                                    boolean z8222 = n2222;
                                    if (xVar.n("gcm.n.default_vibrate_timings")) {
                                    }
                                    r02 = z8222;
                                    if (xVar.n("gcm.n.default_light_settings")) {
                                    }
                                    Notification notification2222 = c0068q.f2977G;
                                    notification2222.defaults = r02;
                                    if ((r02 & 4) != 0) {
                                    }
                                    y13 = xVar.y("gcm.n.tag");
                                    if (TextUtils.isEmpty(y13)) {
                                    }
                                    String str2222 = y13;
                                    if (uVar != null) {
                                    }
                                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                                    }
                                    ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str2222, 0, c0068q.a());
                                    return true;
                                }
                                i12 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                                if (i12 != 0) {
                                    try {
                                        valueOf = Integer.valueOf(firebaseMessagingService.getColor(i12));
                                    } catch (Resources.NotFoundException unused5) {
                                        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                                    }
                                    if (valueOf != null) {
                                    }
                                    c0068q.c(16, !xVar.n("gcm.n.sticky"));
                                    c0068q.f2998u = xVar.n("gcm.n.local_only");
                                    y12 = xVar.y("gcm.n.ticker");
                                    if (y12 != null) {
                                    }
                                    p9 = xVar.p("gcm.n.notification_priority");
                                    if (p9 != null) {
                                    }
                                    p9 = null;
                                    if (p9 != null) {
                                    }
                                    p10 = xVar.p("gcm.n.visibility");
                                    if (p10 != null) {
                                    }
                                    p10 = null;
                                    if (p10 != null) {
                                    }
                                    p11 = xVar.p("gcm.n.notification_count");
                                    if (p11 != null) {
                                    }
                                    p11 = null;
                                    if (p11 != null) {
                                    }
                                    v9 = xVar.v();
                                    if (v9 != null) {
                                    }
                                    A8 = xVar.A();
                                    if (A8 != null) {
                                    }
                                    r9 = xVar.r();
                                    if (r9 != null) {
                                    }
                                    boolean n22222 = xVar.n("gcm.n.default_sound");
                                    boolean z82222 = n22222;
                                    if (xVar.n("gcm.n.default_vibrate_timings")) {
                                    }
                                    r02 = z82222;
                                    if (xVar.n("gcm.n.default_light_settings")) {
                                    }
                                    Notification notification22222 = c0068q.f2977G;
                                    notification22222.defaults = r02;
                                    if ((r02 & 4) != 0) {
                                    }
                                    y13 = xVar.y("gcm.n.tag");
                                    if (TextUtils.isEmpty(y13)) {
                                    }
                                    String str22222 = y13;
                                    if (uVar != null) {
                                    }
                                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                                    }
                                    ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str22222, 0, c0068q.a());
                                    return true;
                                }
                                valueOf = null;
                                if (valueOf != null) {
                                }
                                c0068q.c(16, !xVar.n("gcm.n.sticky"));
                                c0068q.f2998u = xVar.n("gcm.n.local_only");
                                y12 = xVar.y("gcm.n.ticker");
                                if (y12 != null) {
                                }
                                p9 = xVar.p("gcm.n.notification_priority");
                                if (p9 != null) {
                                }
                                p9 = null;
                                if (p9 != null) {
                                }
                                p10 = xVar.p("gcm.n.visibility");
                                if (p10 != null) {
                                }
                                p10 = null;
                                if (p10 != null) {
                                }
                                p11 = xVar.p("gcm.n.notification_count");
                                if (p11 != null) {
                                }
                                p11 = null;
                                if (p11 != null) {
                                }
                                v9 = xVar.v();
                                if (v9 != null) {
                                }
                                A8 = xVar.A();
                                if (A8 != null) {
                                }
                                r9 = xVar.r();
                                if (r9 != null) {
                                }
                                boolean n222222 = xVar.n("gcm.n.default_sound");
                                boolean z822222 = n222222;
                                if (xVar.n("gcm.n.default_vibrate_timings")) {
                                }
                                r02 = z822222;
                                if (xVar.n("gcm.n.default_light_settings")) {
                                }
                                Notification notification222222 = c0068q.f2977G;
                                notification222222.defaults = r02;
                                if ((r02 & 4) != 0) {
                                }
                                y13 = xVar.y("gcm.n.tag");
                                if (TextUtils.isEmpty(y13)) {
                                }
                                String str222222 = y13;
                                if (uVar != null) {
                                }
                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                }
                                ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str222222, 0, c0068q.a());
                                return true;
                            }
                            i9 = 1;
                            Log.w("FirebaseMessaging", "Icon resource " + y8 + " not found. Notification will use default icon.");
                        }
                        i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                        if (i10 != 0 || !AbstractC0127e.a(resources, i10)) {
                            i10 = packageManager.getApplicationInfo(packageName, 0).icon;
                        }
                        i11 = (i10 == 0 && AbstractC0127e.a(resources, i10)) ? i10 : 17301651;
                        c0068q.f2977G.icon = i11;
                        y9 = xVar.y("gcm.n.sound2");
                        if (TextUtils.isEmpty(y9)) {
                        }
                        if (!TextUtils.isEmpty(y9)) {
                        }
                        if (defaultUri != null) {
                        }
                        y10 = xVar.y("gcm.n.click_action");
                        if (TextUtils.isEmpty(y10)) {
                        }
                        AtomicInteger atomicInteger22 = AbstractC0127e.f3911a;
                        if (launchIntentForPackage != null) {
                        }
                        c0068q.f2986g = activity;
                        if (xVar.n("google.c.a.e")) {
                        }
                        if (broadcast != null) {
                        }
                        y11 = xVar.y("gcm.n.color");
                        if (!TextUtils.isEmpty(y11)) {
                        }
                        i12 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i12 != 0) {
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        c0068q.c(16, !xVar.n("gcm.n.sticky"));
                        c0068q.f2998u = xVar.n("gcm.n.local_only");
                        y12 = xVar.y("gcm.n.ticker");
                        if (y12 != null) {
                        }
                        p9 = xVar.p("gcm.n.notification_priority");
                        if (p9 != null) {
                        }
                        p9 = null;
                        if (p9 != null) {
                        }
                        p10 = xVar.p("gcm.n.visibility");
                        if (p10 != null) {
                        }
                        p10 = null;
                        if (p10 != null) {
                        }
                        p11 = xVar.p("gcm.n.notification_count");
                        if (p11 != null) {
                        }
                        p11 = null;
                        if (p11 != null) {
                        }
                        v9 = xVar.v();
                        if (v9 != null) {
                        }
                        A8 = xVar.A();
                        if (A8 != null) {
                        }
                        r9 = xVar.r();
                        if (r9 != null) {
                        }
                        boolean n2222222 = xVar.n("gcm.n.default_sound");
                        boolean z8222222 = n2222222;
                        if (xVar.n("gcm.n.default_vibrate_timings")) {
                        }
                        r02 = z8222222;
                        if (xVar.n("gcm.n.default_light_settings")) {
                        }
                        Notification notification2222222 = c0068q.f2977G;
                        notification2222222.defaults = r02;
                        if ((r02 & 4) != 0) {
                        }
                        y13 = xVar.y("gcm.n.tag");
                        if (TextUtils.isEmpty(y13)) {
                        }
                        String str2222222 = y13;
                        if (uVar != null) {
                        }
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                        }
                        ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str2222222, 0, c0068q.a());
                        return true;
                    }
                    y15 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(y15)) {
                        notificationChannel2 = notificationManager.getNotificationChannel(y15);
                        if (notificationChannel2 == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                        }
                        packageName = firebaseMessagingService.getPackageName();
                        Resources resources2 = firebaseMessagingService.getResources();
                        packageManager = firebaseMessagingService.getPackageManager();
                        C0068q c0068q2 = new C0068q(firebaseMessagingService, y15);
                        w9 = xVar.w(resources2, packageName, "gcm.n.title");
                        if (!TextUtils.isEmpty(w9)) {
                        }
                        w10 = xVar.w(resources2, packageName, "gcm.n.body");
                        if (!TextUtils.isEmpty(w10)) {
                        }
                        y8 = xVar.y("gcm.n.icon");
                        if (TextUtils.isEmpty(y8)) {
                        }
                        i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                        if (i10 != 0) {
                        }
                        i10 = packageManager.getApplicationInfo(packageName, 0).icon;
                        if (i10 == 0) {
                        }
                        c0068q2.f2977G.icon = i11;
                        y9 = xVar.y("gcm.n.sound2");
                        if (TextUtils.isEmpty(y9)) {
                        }
                        if (!TextUtils.isEmpty(y9)) {
                        }
                        if (defaultUri != null) {
                        }
                        y10 = xVar.y("gcm.n.click_action");
                        if (TextUtils.isEmpty(y10)) {
                        }
                        AtomicInteger atomicInteger222 = AbstractC0127e.f3911a;
                        if (launchIntentForPackage != null) {
                        }
                        c0068q2.f2986g = activity;
                        if (xVar.n("google.c.a.e")) {
                        }
                        if (broadcast != null) {
                        }
                        y11 = xVar.y("gcm.n.color");
                        if (!TextUtils.isEmpty(y11)) {
                        }
                        i12 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i12 != 0) {
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        c0068q2.c(16, !xVar.n("gcm.n.sticky"));
                        c0068q2.f2998u = xVar.n("gcm.n.local_only");
                        y12 = xVar.y("gcm.n.ticker");
                        if (y12 != null) {
                        }
                        p9 = xVar.p("gcm.n.notification_priority");
                        if (p9 != null) {
                        }
                        p9 = null;
                        if (p9 != null) {
                        }
                        p10 = xVar.p("gcm.n.visibility");
                        if (p10 != null) {
                        }
                        p10 = null;
                        if (p10 != null) {
                        }
                        p11 = xVar.p("gcm.n.notification_count");
                        if (p11 != null) {
                        }
                        p11 = null;
                        if (p11 != null) {
                        }
                        v9 = xVar.v();
                        if (v9 != null) {
                        }
                        A8 = xVar.A();
                        if (A8 != null) {
                        }
                        r9 = xVar.r();
                        if (r9 != null) {
                        }
                        boolean n22222222 = xVar.n("gcm.n.default_sound");
                        boolean z82222222 = n22222222;
                        if (xVar.n("gcm.n.default_vibrate_timings")) {
                        }
                        r02 = z82222222;
                        if (xVar.n("gcm.n.default_light_settings")) {
                        }
                        Notification notification22222222 = c0068q2.f2977G;
                        notification22222222.defaults = r02;
                        if ((r02 & 4) != 0) {
                        }
                        y13 = xVar.y("gcm.n.tag");
                        if (TextUtils.isEmpty(y13)) {
                        }
                        String str22222222 = y13;
                        if (uVar != null) {
                        }
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                        }
                        ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str22222222, 0, c0068q2.a());
                        return true;
                    }
                    Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    notificationChannel = notificationManager.getNotificationChannel("fcm_fallback_notification_channel");
                    if (notificationChannel == null) {
                        int identifier = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                        if (identifier == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService.getString(identifier);
                        }
                        notificationManager.createNotificationChannel(D3.b.c(string));
                    }
                    y15 = "fcm_fallback_notification_channel";
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources22 = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    C0068q c0068q22 = new C0068q(firebaseMessagingService, y15);
                    w9 = xVar.w(resources22, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(w9)) {
                    }
                    w10 = xVar.w(resources22, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(w10)) {
                    }
                    y8 = xVar.y("gcm.n.icon");
                    if (TextUtils.isEmpty(y8)) {
                    }
                    i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i10 != 0) {
                    }
                    i10 = packageManager.getApplicationInfo(packageName, 0).icon;
                    if (i10 == 0) {
                    }
                    c0068q22.f2977G.icon = i11;
                    y9 = xVar.y("gcm.n.sound2");
                    if (TextUtils.isEmpty(y9)) {
                    }
                    if (!TextUtils.isEmpty(y9)) {
                    }
                    if (defaultUri != null) {
                    }
                    y10 = xVar.y("gcm.n.click_action");
                    if (TextUtils.isEmpty(y10)) {
                    }
                    AtomicInteger atomicInteger2222 = AbstractC0127e.f3911a;
                    if (launchIntentForPackage != null) {
                    }
                    c0068q22.f2986g = activity;
                    if (xVar.n("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    y11 = xVar.y("gcm.n.color");
                    if (!TextUtils.isEmpty(y11)) {
                    }
                    i12 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i12 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    c0068q22.c(16, !xVar.n("gcm.n.sticky"));
                    c0068q22.f2998u = xVar.n("gcm.n.local_only");
                    y12 = xVar.y("gcm.n.ticker");
                    if (y12 != null) {
                    }
                    p9 = xVar.p("gcm.n.notification_priority");
                    if (p9 != null) {
                    }
                    p9 = null;
                    if (p9 != null) {
                    }
                    p10 = xVar.p("gcm.n.visibility");
                    if (p10 != null) {
                    }
                    p10 = null;
                    if (p10 != null) {
                    }
                    p11 = xVar.p("gcm.n.notification_count");
                    if (p11 != null) {
                    }
                    p11 = null;
                    if (p11 != null) {
                    }
                    v9 = xVar.v();
                    if (v9 != null) {
                    }
                    A8 = xVar.A();
                    if (A8 != null) {
                    }
                    r9 = xVar.r();
                    if (r9 != null) {
                    }
                    boolean n222222222 = xVar.n("gcm.n.default_sound");
                    boolean z822222222 = n222222222;
                    if (xVar.n("gcm.n.default_vibrate_timings")) {
                    }
                    r02 = z822222222;
                    if (xVar.n("gcm.n.default_light_settings")) {
                    }
                    Notification notification222222222 = c0068q22.f2977G;
                    notification222222222.defaults = r02;
                    if ((r02 & 4) != 0) {
                    }
                    y13 = xVar.y("gcm.n.tag");
                    if (TextUtils.isEmpty(y13)) {
                    }
                    String str222222222 = y13;
                    if (uVar != null) {
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                    }
                    ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str222222222, 0, c0068q22.a());
                    return true;
                }
            }
            y15 = null;
            packageName = firebaseMessagingService.getPackageName();
            Resources resources222 = firebaseMessagingService.getResources();
            packageManager = firebaseMessagingService.getPackageManager();
            C0068q c0068q222 = new C0068q(firebaseMessagingService, y15);
            w9 = xVar.w(resources222, packageName, "gcm.n.title");
            if (!TextUtils.isEmpty(w9)) {
            }
            w10 = xVar.w(resources222, packageName, "gcm.n.body");
            if (!TextUtils.isEmpty(w10)) {
            }
            y8 = xVar.y("gcm.n.icon");
            if (TextUtils.isEmpty(y8)) {
            }
            i10 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i10 != 0) {
            }
            i10 = packageManager.getApplicationInfo(packageName, 0).icon;
            if (i10 == 0) {
            }
            c0068q222.f2977G.icon = i11;
            y9 = xVar.y("gcm.n.sound2");
            if (TextUtils.isEmpty(y9)) {
            }
            if (!TextUtils.isEmpty(y9)) {
            }
            if (defaultUri != null) {
            }
            y10 = xVar.y("gcm.n.click_action");
            if (TextUtils.isEmpty(y10)) {
            }
            AtomicInteger atomicInteger22222 = AbstractC0127e.f3911a;
            if (launchIntentForPackage != null) {
            }
            c0068q222.f2986g = activity;
            if (xVar.n("google.c.a.e")) {
            }
            if (broadcast != null) {
            }
            y11 = xVar.y("gcm.n.color");
            if (!TextUtils.isEmpty(y11)) {
            }
            i12 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i12 != 0) {
            }
            valueOf = null;
            if (valueOf != null) {
            }
            c0068q222.c(16, !xVar.n("gcm.n.sticky"));
            c0068q222.f2998u = xVar.n("gcm.n.local_only");
            y12 = xVar.y("gcm.n.ticker");
            if (y12 != null) {
            }
            p9 = xVar.p("gcm.n.notification_priority");
            if (p9 != null) {
            }
            p9 = null;
            if (p9 != null) {
            }
            p10 = xVar.p("gcm.n.visibility");
            if (p10 != null) {
            }
            p10 = null;
            if (p10 != null) {
            }
            p11 = xVar.p("gcm.n.notification_count");
            if (p11 != null) {
            }
            p11 = null;
            if (p11 != null) {
            }
            v9 = xVar.v();
            if (v9 != null) {
            }
            A8 = xVar.A();
            if (A8 != null) {
            }
            r9 = xVar.r();
            if (r9 != null) {
            }
            boolean n2222222222 = xVar.n("gcm.n.default_sound");
            boolean z8222222222 = n2222222222;
            if (xVar.n("gcm.n.default_vibrate_timings")) {
            }
            r02 = z8222222222;
            if (xVar.n("gcm.n.default_light_settings")) {
            }
            Notification notification2222222222 = c0068q222.f2977G;
            notification2222222222.defaults = r02;
            if ((r02 & 4) != 0) {
            }
            y13 = xVar.y("gcm.n.tag");
            if (TextUtils.isEmpty(y13)) {
            }
            String str2222222222 = y13;
            if (uVar != null) {
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
            }
            ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str2222222222, 0, c0068q222.a());
            return true;
        }
        uVar = null;
        if (uVar != null) {
        }
        firebaseMessagingService = (FirebaseMessagingService) this.f16022c;
        xVar = (x) this.f16023d;
        AtomicInteger atomicInteger3 = AbstractC0127e.f3911a;
        applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 128);
        if (applicationInfo != null) {
        }
        bundle = Bundle.EMPTY;
        Bundle bundle22 = bundle;
        String y152 = xVar.y("gcm.n.android_channel_id");
        if (Build.VERSION.SDK_INT >= 26) {
        }
        y152 = null;
        packageName = firebaseMessagingService.getPackageName();
        Resources resources2222 = firebaseMessagingService.getResources();
        packageManager = firebaseMessagingService.getPackageManager();
        C0068q c0068q2222 = new C0068q(firebaseMessagingService, y152);
        w9 = xVar.w(resources2222, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(w9)) {
        }
        w10 = xVar.w(resources2222, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(w10)) {
        }
        y8 = xVar.y("gcm.n.icon");
        if (TextUtils.isEmpty(y8)) {
        }
        i10 = bundle22.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i10 != 0) {
        }
        i10 = packageManager.getApplicationInfo(packageName, 0).icon;
        if (i10 == 0) {
        }
        c0068q2222.f2977G.icon = i11;
        y9 = xVar.y("gcm.n.sound2");
        if (TextUtils.isEmpty(y9)) {
        }
        if (!TextUtils.isEmpty(y9)) {
        }
        if (defaultUri != null) {
        }
        y10 = xVar.y("gcm.n.click_action");
        if (TextUtils.isEmpty(y10)) {
        }
        AtomicInteger atomicInteger222222 = AbstractC0127e.f3911a;
        if (launchIntentForPackage != null) {
        }
        c0068q2222.f2986g = activity;
        if (xVar.n("google.c.a.e")) {
        }
        if (broadcast != null) {
        }
        y11 = xVar.y("gcm.n.color");
        if (!TextUtils.isEmpty(y11)) {
        }
        i12 = bundle22.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i12 != 0) {
        }
        valueOf = null;
        if (valueOf != null) {
        }
        c0068q2222.c(16, !xVar.n("gcm.n.sticky"));
        c0068q2222.f2998u = xVar.n("gcm.n.local_only");
        y12 = xVar.y("gcm.n.ticker");
        if (y12 != null) {
        }
        p9 = xVar.p("gcm.n.notification_priority");
        if (p9 != null) {
        }
        p9 = null;
        if (p9 != null) {
        }
        p10 = xVar.p("gcm.n.visibility");
        if (p10 != null) {
        }
        p10 = null;
        if (p10 != null) {
        }
        p11 = xVar.p("gcm.n.notification_count");
        if (p11 != null) {
        }
        p11 = null;
        if (p11 != null) {
        }
        v9 = xVar.v();
        if (v9 != null) {
        }
        A8 = xVar.A();
        if (A8 != null) {
        }
        r9 = xVar.r();
        if (r9 != null) {
        }
        boolean n22222222222 = xVar.n("gcm.n.default_sound");
        boolean z82222222222 = n22222222222;
        if (xVar.n("gcm.n.default_vibrate_timings")) {
        }
        r02 = z82222222222;
        if (xVar.n("gcm.n.default_light_settings")) {
        }
        Notification notification22222222222 = c0068q2222.f2977G;
        notification22222222222.defaults = r02;
        if ((r02 & 4) != 0) {
        }
        y13 = xVar.y("gcm.n.tag");
        if (TextUtils.isEmpty(y13)) {
        }
        String str22222222222 = y13;
        if (uVar != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.f16022c).getSystemService("notification")).notify(str22222222222, 0, c0068q2222.a());
        return true;
    }

    public boolean J(CharSequence charSequence, int i9, int i10, C0748u c0748u) {
        if ((c0748u.f12090c & 3) == 0) {
            C0731d c0731d = (C0731d) this.f16023d;
            C0777a b9 = c0748u.b();
            int a2 = b9.a(8);
            if (a2 != 0) {
                ((ByteBuffer) b9.f6616d).getShort(a2 + b9.f6613a);
            }
            c0731d.getClass();
            ThreadLocal threadLocal = C0731d.f12046b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i9 < i10) {
                sb.append(charSequence.charAt(i9));
                i9++;
            }
            TextPaint textPaint = c0731d.f12047a;
            String sb2 = sb.toString();
            int i11 = L.d.f4124a;
            boolean hasGlyph = textPaint.hasGlyph(sb2);
            int i12 = c0748u.f12090c & 4;
            c0748u.f12090c = hasGlyph ? i12 | 2 : i12 | 1;
        }
        return (c0748u.f12090c & 3) == 2;
    }

    public boolean K() {
        String trim;
        if (((String) this.f16023d) == null) {
            ArrayDeque arrayDeque = (ArrayDeque) this.f16022c;
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.f16023d = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.f16021b).readLine();
                this.f16023d = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f16023d = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    public void L(View view) {
        ((ArrayList) this.f16023d).add(view);
        x xVar = (x) this.f16021b;
        N1.X I8 = RecyclerView.I(view);
        if (I8 != null) {
            int i9 = I8.f4506q;
            View view2 = I8.f4492a;
            if (i9 != -1) {
                I8.f4505p = i9;
            } else {
                WeakHashMap weakHashMap = L.f6624a;
                I8.f4505p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = (RecyclerView) xVar.f2012b;
            if (recyclerView.L()) {
                I8.f4506q = 4;
                recyclerView.f9208C0.add(I8);
            } else {
                WeakHashMap weakHashMap2 = L.f6624a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public void M(A0.h hVar, Uri uri, Map map, long j9, long j10, a0 a0Var) {
        boolean z8;
        boolean z9 = true;
        a1.n nVar = new a1.n(hVar, j9, j10);
        this.f16023d = nVar;
        if (((a1.q) this.f16022c) != null) {
            return;
        }
        a1.q[] e9 = ((t) this.f16021b).e(uri, map);
        int length = e9.length;
        C1448I c1448i = AbstractC1451L.f17499b;
        AbstractC1484t.d(length, "expectedSize");
        C1447H c1447h = new C1447H(length);
        if (e9.length == 1) {
            this.f16022c = e9[0];
        } else {
            int length2 = e9.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length2) {
                    break;
                }
                a1.q qVar = e9[i9];
                try {
                } catch (EOFException unused) {
                    z8 = ((a1.q) this.f16022c) != null || nVar.f8368d == j9;
                } catch (Throwable th) {
                    if (((a1.q) this.f16022c) == null && nVar.f8368d != j9) {
                        z9 = false;
                    }
                    AbstractC1506a.i(z9);
                    nVar.f8370f = 0;
                    throw th;
                }
                if (qVar.i(nVar)) {
                    this.f16022c = qVar;
                    nVar.f8370f = 0;
                    break;
                } else {
                    c1447h.c(qVar.e());
                    z8 = ((a1.q) this.f16022c) != null || nVar.f8368d == j9;
                    AbstractC1506a.i(z8);
                    nVar.f8370f = 0;
                    i9++;
                }
            }
            if (((a1.q) this.f16022c) == null) {
                String str = "None of the available extractors (" + new p5.e(", ", 2).b(AbstractC1484t.u(AbstractC1451L.E(e9), new B(28))) + ") could read the stream.";
                uri.getClass();
                i0 f9 = c1447h.f();
                R0.e eVar = new R0.e(str, null, false, 1);
                AbstractC1451L.D(f9);
                throw eVar;
            }
        }
        ((a1.q) this.f16022c).l(a0Var);
    }

    public boolean N() {
        return B.j.d(((w) this.f16021b).f4273a) <= 0;
    }

    public String O() {
        if (!K()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.f16023d;
        this.f16023d = null;
        return str;
    }

    public Object P(CharSequence charSequence, int i9, int i10, int i11, boolean z8, InterfaceC0741n interfaceC0741n) {
        int i12;
        char c3;
        C0742o c0742o = new C0742o((C0745r) ((J5.B) this.f16022c).f3832d);
        int codePointAt = Character.codePointAt(charSequence, i9);
        boolean z9 = true;
        int i13 = 0;
        int i14 = i9;
        loop0: while (true) {
            i12 = i14;
            while (i14 < i10 && i13 < i11 && z9) {
                SparseArray sparseArray = c0742o.f12068c.f12081a;
                C0745r c0745r = sparseArray == null ? null : (C0745r) sparseArray.get(codePointAt);
                if (c0742o.f12066a == 2) {
                    if (c0745r != null) {
                        c0742o.f12068c = c0745r;
                        c0742o.f12071f++;
                    } else {
                        if (codePointAt == 65038) {
                            c0742o.a();
                        } else if (codePointAt != 65039) {
                            C0745r c0745r2 = c0742o.f12068c;
                            if (c0745r2.f12082b != null) {
                                if (c0742o.f12071f != 1) {
                                    c0742o.f12069d = c0745r2;
                                    c0742o.a();
                                } else if (c0742o.b()) {
                                    c0742o.f12069d = c0742o.f12068c;
                                    c0742o.a();
                                } else {
                                    c0742o.a();
                                }
                                c3 = 3;
                            } else {
                                c0742o.a();
                            }
                        }
                        c3 = 1;
                    }
                    c3 = 2;
                } else if (c0745r == null) {
                    c0742o.a();
                    c3 = 1;
                } else {
                    c0742o.f12066a = 2;
                    c0742o.f12068c = c0745r;
                    c0742o.f12071f = 1;
                    c3 = 2;
                }
                c0742o.f12070e = codePointAt;
                if (c3 == 1) {
                    i14 = Character.charCount(Character.codePointAt(charSequence, i12)) + i12;
                    if (i14 < i10) {
                        codePointAt = Character.codePointAt(charSequence, i14);
                    }
                } else if (c3 == 2) {
                    int charCount = Character.charCount(codePointAt) + i14;
                    if (charCount < i10) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i14 = charCount;
                } else if (c3 == 3) {
                    if (z8 || !J(charSequence, i12, i14, c0742o.f12069d.f12082b)) {
                        z9 = interfaceC0741n.l(charSequence, i12, i14, c0742o.f12069d.f12082b);
                        i13++;
                    }
                }
            }
        }
        if (c0742o.f12066a == 2 && c0742o.f12068c.f12082b != null && ((c0742o.f12071f > 1 || c0742o.b()) && i13 < i11 && z9 && (z8 || !J(charSequence, i12, i14, c0742o.f12068c.f12082b)))) {
            interfaceC0741n.l(charSequence, i12, i14, c0742o.f12068c.f12082b);
        }
        return interfaceC0741n.a();
    }

    public boolean R(int i9, int i10, int i11, int i12) {
        if (i9 < 0) {
            i9 += i11;
            i10 += 4 - ((i11 + 4) & 7);
        }
        if (i10 < 0) {
            i10 += i12;
            i9 += 4 - ((i12 + 4) & 7);
        }
        ((Z5.b) this.f16022c).f(i10, i9);
        return ((Z5.b) this.f16021b).b(i10, i9);
    }

    public int S(int i9, int i10, int i11, int i12) {
        int i13 = i9 - 2;
        int i14 = i10 - 2;
        int i15 = (R(i13, i14, i11, i12) ? 1 : 0) << 1;
        int i16 = i10 - 1;
        if (R(i13, i16, i11, i12)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        int i18 = i9 - 1;
        if (R(i18, i14, i11, i12)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (R(i18, i16, i11, i12)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (R(i18, i10, i11, i12)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (R(i9, i14, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (R(i9, i16, i11, i12)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        return R(i9, i10, i11, i12) ? i23 | 1 : i23;
    }

    public void T(V2.a aVar) {
        S0.f0 f0Var = new S0.f0(7);
        Y2.i iVar = (Y2.i) this.f16021b;
        V2.c cVar = (V2.c) this.f16022c;
        Y2.p pVar = (Y2.p) this.f16023d;
        V2.d dVar = V2.d.f7029a;
        p2.b a2 = Y2.i.a();
        a2.C(iVar.f7864a);
        a2.f14914d = dVar;
        a2.f14913c = iVar.f7865b;
        Y2.i j9 = a2.j();
        r rVar = new r();
        rVar.f10780e = new HashMap();
        rVar.f10778c = Long.valueOf(pVar.f7883a.d());
        rVar.f10779d = Long.valueOf(pVar.f7884b.d());
        rVar.f10776a = "FCM_CLIENT_EVENT_LOGGING";
        K5.e eVar = aVar.f7025a;
        C1022c c1022c = J5.w.f3959a;
        c1022c.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c1022c.d(byteArrayOutputStream, eVar);
        } catch (IOException unused) {
        }
        rVar.f10777b = new Y2.k(cVar, byteArrayOutputStream.toByteArray());
        rVar.f10781f = null;
        Y2.h d4 = rVar.d();
        C0652a c0652a = (C0652a) pVar.f7885c;
        c0652a.getClass();
        c0652a.f11436b.execute(new B2.j(c0652a, j9, f0Var, d4));
    }

    public void U(int i9) {
        if (i9 != 16 && i9 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i9 * 8)));
        }
        this.f16021b = Integer.valueOf(i9);
    }

    public String V(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        String str2 = (String) this.f16023d;
        return str2 == null ? str : AbstractC1330t.d(str2, " - ", str);
    }

    public void W(View view) {
        if (((ArrayList) this.f16023d).remove(view)) {
            x xVar = (x) this.f16021b;
            N1.X I8 = RecyclerView.I(view);
            if (I8 != null) {
                int i9 = I8.f4505p;
                RecyclerView recyclerView = (RecyclerView) xVar.f2012b;
                if (recyclerView.L()) {
                    I8.f4506q = i9;
                    recyclerView.f9208C0.add(I8);
                } else {
                    WeakHashMap weakHashMap = L.f6624a;
                    I8.f4492a.setImportantForAccessibility(i9);
                }
                I8.f4505p = 0;
            }
        }
    }

    public void X(String str) {
        String V4 = V(str, new Object[0]);
        System.currentTimeMillis();
        ((w) this.f16021b).j((String) this.f16022c, 3, V4);
    }

    public synchronized void Z() {
        b bVar = (b) this.f16021b;
        ReentrantLock reentrantLock = bVar.f15996a;
        reentrantLock.lock();
        try {
            bVar.f15997b.edit().clear().apply();
            reentrantLock.unlock();
            this.f16022c = null;
            this.f16023d = null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // m5.InterfaceC0992a
    public o5.q a(o5.l lVar, o5.q qVar, boolean z8) {
        s sVar = (s) this.f16023d;
        if (sVar == null) {
            sVar = ((l5.g) this.f16022c).k();
        }
        b5.m mVar = (b5.m) this.f16021b;
        C0759b x8 = ((C0759b) ((g5.M) mVar.f9451b).f12161a).x((C0764g) mVar.f9452c);
        s<o5.q> A8 = x8.A(C0764g.f12192d);
        o5.q qVar2 = null;
        if (A8 == null) {
            if (sVar != null) {
                A8 = x8.v(sVar);
            }
            return qVar2;
        }
        for (o5.q qVar3 : A8) {
            if ((z8 ? lVar.compare(qVar, qVar3) : lVar.compare(qVar3, qVar)) > 0) {
                if (qVar2 != null) {
                    if ((z8 ? lVar.compare(qVar2, qVar3) : lVar.compare(qVar3, qVar2)) < 0) {
                    }
                }
                qVar2 = qVar3;
            }
        }
        return qVar2;
    }

    @Override // H1.C
    public void b(C1526u c1526u, a1.s sVar, H h9) {
        this.f16022c = c1526u;
        h9.a();
        h9.b();
        I w9 = sVar.w(h9.f2547d, 5);
        this.f16023d = w9;
        w9.c((C1372o) this.f16021b);
    }

    @Override // H1.C
    public void c(C1521p c1521p) {
        long d4;
        long j9;
        AbstractC1506a.j((C1526u) this.f16022c);
        String str = AbstractC1527v.f17731a;
        C1526u c1526u = (C1526u) this.f16022c;
        synchronized (c1526u) {
            try {
                long j10 = c1526u.f17729c;
                d4 = j10 != -9223372036854775807L ? j10 + c1526u.f17728b : c1526u.d();
            } finally {
            }
        }
        C1526u c1526u2 = (C1526u) this.f16022c;
        synchronized (c1526u2) {
            j9 = c1526u2.f17728b;
        }
        if (d4 == -9223372036854775807L || j9 == -9223372036854775807L) {
            return;
        }
        C1372o c1372o = (C1372o) this.f16021b;
        if (j9 != c1372o.f16975s) {
            C1371n a2 = c1372o.a();
            a2.f16935r = j9;
            C1372o c1372o2 = new C1372o(a2);
            this.f16021b = c1372o2;
            ((I) this.f16023d).c(c1372o2);
        }
        int a4 = c1521p.a();
        ((I) this.f16023d).d(c1521p, a4, 0);
        ((I) this.f16023d).b(d4, 1, a4, 0, null);
    }

    @Override // W.h
    public Object d() {
        return null;
    }

    @Override // W.h
    public Uri e() {
        return (Uri) this.f16021b;
    }

    @Override // J2.M
    public void f(q2.m mVar) {
        R2.l lVar = (R2.l) this.f16022c;
        R2.q d4 = lVar.d();
        R2.o oVar = lVar.d().f5803t;
        String message = mVar != null ? mVar.getMessage() : null;
        ArrayList arrayList = new ArrayList();
        arrayList.add("Caught exception");
        if (message != null) {
            arrayList.add(message);
        }
        d4.c(new R2.p(oVar, 3, null, TextUtils.join(": ", arrayList), null));
    }

    @Override // J2.M
    public void g(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.f16021b;
        R2.l lVar = (R2.l) this.f16022c;
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("id");
            } catch (JSONException e9) {
                R2.q d4 = lVar.d();
                R2.o oVar = lVar.d().f5803t;
                String message = e9.getMessage();
                ArrayList arrayList = new ArrayList();
                arrayList.add("Caught exception");
                if (message != null) {
                    arrayList.add(message);
                }
                d4.c(new R2.p(oVar, 3, null, TextUtils.join(": ", arrayList), null));
                return;
            }
        } else {
            string = null;
        }
        bundle.putString("com.facebook.platform.extra.USER_ID", string);
        lVar.l((R2.o) this.f16023d, bundle);
    }

    @Override // W.h
    public ClipDescription getDescription() {
        return (ClipDescription) this.f16022c;
    }

    @Override // W.h
    public Uri i() {
        return (Uri) this.f16023d;
    }

    @Override // M4.a
    public byte[] j(byte[] bArr, int i9) {
        byte[] G8;
        if (i9 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!B2.v.a(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) O4.i.f5034b.f5036a.o("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.f16021b);
        int max = Math.max(1, (int) Math.ceil(bArr.length / 16.0d));
        if (max * 16 == bArr.length) {
            G8 = u2.i.F(bArr, (max - 1) * 16, (byte[]) this.f16022c, 0, 16);
        } else {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, (max - 1) * 16, bArr.length);
            if (copyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
            copyOf[copyOfRange.length] = Byte.MIN_VALUE;
            G8 = u2.i.G(copyOf, (byte[]) this.f16023d);
        }
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < max - 1; i10++) {
            bArr2 = cipher.doFinal(u2.i.F(bArr2, 0, bArr, i10 * 16, 16));
        }
        return Arrays.copyOf(cipher.doFinal(u2.i.G(G8, bArr2)), i9);
    }

    @Override // Z6.d
    public void k(ByteBuffer byteBuffer, Q6.g gVar) {
        Z6.j jVar = (Z6.j) this.f16023d;
        Z6.o e9 = jVar.f8209c.e(byteBuffer);
        String str = e9.f8214a;
        boolean equals = str.equals("listen");
        AtomicReference atomicReference = (AtomicReference) this.f16022c;
        Object obj = e9.f8215b;
        String str2 = jVar.f8208b;
        Z6.x xVar = jVar.f8209c;
        Z6.i iVar = (Z6.i) this.f16021b;
        if (!equals) {
            if (!str.equals("cancel")) {
                gVar.a(null);
                return;
            }
            if (((Z6.g) atomicReference.getAndSet(null)) == null) {
                gVar.a(xVar.c(null, "error", "No active stream to cancel"));
                return;
            }
            try {
                iVar.a();
                gVar.a(xVar.a(null));
                return;
            } catch (RuntimeException e10) {
                Log.e("EventChannel#" + str2, "Failed to close event stream", e10);
                gVar.a(xVar.c(null, "error", e10.getMessage()));
                return;
            }
        }
        Z6.h hVar = new Z6.h(this);
        if (((Z6.g) atomicReference.getAndSet(hVar)) != null) {
            try {
                iVar.a();
            } catch (RuntimeException e11) {
                Log.e("EventChannel#" + str2, "Failed to close existing event stream", e11);
            }
        }
        try {
            iVar.b(obj, hVar);
            gVar.a(xVar.a(null));
        } catch (RuntimeException e12) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str2, "Failed to open event stream", e12);
            gVar.a(xVar.c(null, "error", e12.getMessage()));
        }
    }

    public void l(View view, int i9, boolean z8) {
        RecyclerView recyclerView = (RecyclerView) ((x) this.f16021b).f2012b;
        int childCount = i9 < 0 ? recyclerView.getChildCount() : E(i9);
        ((F0.l) this.f16022c).J(childCount, z8);
        if (z8) {
            L(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.I(view);
    }

    public void m(View view, int i9, ViewGroup.LayoutParams layoutParams, boolean z8) {
        RecyclerView recyclerView = (RecyclerView) ((x) this.f16021b).f2012b;
        int childCount = i9 < 0 ? recyclerView.getChildCount() : E(i9);
        ((F0.l) this.f16022c).J(childCount, z8);
        if (z8) {
            L(view);
        }
        N1.X I8 = RecyclerView.I(view);
        if (I8 != null) {
            if (!I8.j() && !I8.o()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + I8 + recyclerView.y());
            }
            I8.f4501j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public D4.m n() {
        D0.n nVar;
        D4.n nVar2 = (D4.n) this.f16021b;
        if (nVar2 == null || (nVar = (D0.n) this.f16022c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (nVar2.f1482b != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        D4.j jVar = D4.j.m;
        D4.j jVar2 = nVar2.f1485e;
        if (jVar2 != jVar && ((Integer) this.f16023d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f16023d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            P4.a.a(new byte[0]);
        } else if (jVar2 == D4.j.l) {
            P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f16023d).intValue()).array());
        } else {
            if (jVar2 != D4.j.f1458k) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + ((D4.n) this.f16021b).f1485e);
            }
            P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f16023d).intValue()).array());
        }
        return new D4.m();
    }

    public D4.s o() {
        D0.n nVar;
        D4.t tVar = (D4.t) this.f16021b;
        if (tVar == null || (nVar = (D0.n) this.f16022c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (tVar.f1498b != ((P4.a) nVar.f1314b).f5316a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        D4.j jVar = D4.j.f1464s;
        D4.j jVar2 = tVar.f1499c;
        if (jVar2 != jVar && ((Integer) this.f16023d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f16023d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            P4.a.a(new byte[0]);
        } else if (jVar2 == D4.j.f1463r) {
            P4.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f16023d).intValue()).array());
        } else {
            if (jVar2 != D4.j.f1462q) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + ((D4.t) this.f16021b).f1499c);
            }
            P4.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f16023d).intValue()).array());
        }
        return new D4.s();
    }

    @Override // Z6.p
    public void onMethodCall(Z6.o oVar, Z6.q qVar) {
        HashMap hashMap;
        String str = oVar.f8214a;
        str.getClass();
        hashMap = (HashMap) this.f16023d;
        switch (str) {
            case "init":
                String str2 = (String) oVar.a("id");
                if (!hashMap.containsKey(str2)) {
                    List list = (List) oVar.a("androidAudioEffects");
                    hashMap.put(str2, new C6.e((Context) this.f16021b, (Z6.f) this.f16022c, str2, (Map) oVar.a("audioLoadConfiguration"), list, (Map) oVar.a("androidAudioOffloadPreferences"), (Boolean) oVar.a("androidOffloadSchedulingEnabled"), ((Boolean) oVar.a("useLazyPreparation")).booleanValue()));
                    ((Y6.i) qVar).c(null);
                    break;
                } else {
                    ((Y6.i) qVar).a(null, B2.v.k("Platform player ", str2, " already exists"), null);
                    break;
                }
            case "disposePlayer":
                String str3 = (String) oVar.a("id");
                C6.e eVar = (C6.e) hashMap.get(str3);
                if (eVar != null) {
                    eVar.I();
                    hashMap.remove(str3);
                }
                ((Y6.i) qVar).c(new HashMap());
                break;
            case "disposeAllPlayers":
                y();
                ((Y6.i) qVar).c(new HashMap());
                break;
            default:
                ((Y6.i) qVar).b();
                break;
        }
    }

    public J4.e p() {
        Integer num = (Integer) this.f16021b;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (((Integer) this.f16022c) == null) {
            throw new GeneralSecurityException("tag size not set");
        }
        if (((J4.d) this.f16023d) != null) {
            return new J4.e(num.intValue(), ((Integer) this.f16022c).intValue(), (J4.d) this.f16023d);
        }
        throw new GeneralSecurityException("variant not set");
    }

    public String q(String str, long j9, long j10, int i9) {
        StringBuilder sb = new StringBuilder();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f16022c;
            int size = arrayList.size();
            ArrayList arrayList2 = (ArrayList) this.f16021b;
            if (i10 >= size) {
                sb.append((String) arrayList2.get(arrayList.size()));
                return sb.toString();
            }
            sb.append((String) arrayList2.get(i10));
            if (((Integer) arrayList.get(i10)).intValue() == 1) {
                sb.append(str);
            } else {
                int intValue = ((Integer) arrayList.get(i10)).intValue();
                ArrayList arrayList3 = (ArrayList) this.f16023d;
                if (intValue == 2) {
                    sb.append(String.format(Locale.US, (String) arrayList3.get(i10), Long.valueOf(j9)));
                } else if (((Integer) arrayList.get(i10)).intValue() == 3) {
                    sb.append(String.format(Locale.US, (String) arrayList3.get(i10), Integer.valueOf(i9)));
                } else if (((Integer) arrayList.get(i10)).intValue() == 4) {
                    sb.append(String.format(Locale.US, (String) arrayList3.get(i10), Long.valueOf(j10)));
                }
            }
            i10++;
        }
    }

    public void r(long j9, C1521p c1521p) {
        if (c1521p.a() < 9) {
            return;
        }
        int k2 = c1521p.k();
        int k8 = c1521p.k();
        int x8 = c1521p.x();
        if (k2 == 434 && k8 == 1195456820 && x8 == 3) {
            ((D2.n) this.f16023d).a(j9, c1521p);
        }
    }

    public void s(a1.s sVar, H h9) {
        int i9 = 0;
        while (true) {
            I[] iArr = (I[]) this.f16022c;
            if (i9 >= iArr.length) {
                return;
            }
            h9.a();
            h9.b();
            I w9 = sVar.w(h9.f2547d, 3);
            C1372o c1372o = (C1372o) ((List) this.f16021b).get(i9);
            String str = c1372o.f16970n;
            AbstractC1506a.b("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            C1371n c1371n = new C1371n();
            h9.b();
            c1371n.f16920a = h9.f2548e;
            c1371n.l = AbstractC1341D.n("video/mp2t");
            c1371n.m = AbstractC1341D.n(str);
            c1371n.f16924e = c1372o.f16963e;
            c1371n.f16923d = c1372o.f16962d;
            c1371n.f16915J = c1372o.f16954K;
            c1371n.f16933p = c1372o.f16973q;
            B2.v.p(c1371n, w9);
            iArr[i9] = w9;
            i9++;
        }
    }

    public void t(String str, Throwable th, Object... objArr) {
        if (N()) {
            String V4 = V(str, objArr);
            if (th != null) {
                StringBuilder c3 = B.j.c(V4, "\n");
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                c3.append(stringWriter.toString());
                V4 = c3.toString();
            }
            System.currentTimeMillis();
            ((w) this.f16021b).j((String) this.f16022c, 1, V4);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        C0316p c0316p = (C0316p) task.getResult();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) ((AbstractC0315o) this.f16023d)).f7967c));
        String str = c0316p.f7563a;
        com.google.android.gms.common.internal.D.g(str);
        firebaseAuth.getClass();
        com.google.android.gms.common.internal.D.d(str);
        String str2 = (String) this.f16021b;
        com.google.android.gms.common.internal.D.d(str2);
        C0302b c0302b = (C0302b) this.f16022c;
        if (c0302b == null) {
            c0302b = new C0302b(new D.e());
        }
        String str3 = firebaseAuth.f10930i;
        if (str3 != null) {
            c0302b.f7541u = str3;
        }
        return firebaseAuth.f10926e.zza(str, str2, c0302b);
    }

    public String toString() {
        switch (this.f16020a) {
            case 1:
                return C4.p.a((g0) this.f16021b).toString();
            case 13:
                return ((F0.l) this.f16022c).toString() + ", hidden list:" + ((ArrayList) this.f16023d).size();
            case 15:
                StringBuilder sb = new StringBuilder("DartCallback( bundle path: ");
                sb.append((String) this.f16022c);
                sb.append(", library path: ");
                FlutterCallbackInformation flutterCallbackInformation = (FlutterCallbackInformation) this.f16023d;
                sb.append(flutterCallbackInformation.callbackLibraryPath);
                sb.append(", function: ");
                return B2.v.n(sb, flutterCallbackInformation.callbackName, " )");
            default:
                return super.toString();
        }
    }

    public void v(int i9) {
        N1.X I8;
        int E8 = E(i9);
        ((F0.l) this.f16022c).K(E8);
        RecyclerView recyclerView = (RecyclerView) ((x) this.f16021b).f2012b;
        View childAt = recyclerView.getChildAt(E8);
        if (childAt != null && (I8 = RecyclerView.I(childAt)) != null) {
            if (I8.j() && !I8.o()) {
                throw new IllegalArgumentException("called detach on an already detached child " + I8 + recyclerView.y());
            }
            I8.a(256);
        }
        recyclerView.detachViewFromParent(E8);
    }

    public void w(int i9, io.flutter.view.e eVar) {
        ((FlutterJNI) this.f16022c).dispatchSemanticsAction(i9, eVar);
    }

    public void x(int i9, io.flutter.view.e eVar, Serializable serializable) {
        ((FlutterJNI) this.f16022c).dispatchSemanticsAction(i9, eVar, serializable);
    }

    public void y() {
        HashMap hashMap = (HashMap) this.f16023d;
        Iterator it = new ArrayList(hashMap.values()).iterator();
        while (it.hasNext()) {
            ((C6.e) it.next()).I();
        }
        hashMap.clear();
    }

    public void z(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(V(str, new Object[0]));
        sb.append("\n");
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        sb.append(stringWriter.toString());
        String sb2 = sb.toString();
        System.currentTimeMillis();
        ((w) this.f16021b).j((String) this.f16022c, 4, sb2);
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i9) {
        this.f16020a = i9;
        this.f16021b = obj;
        this.f16022c = obj2;
        this.f16023d = obj3;
    }

    public k(Context context) {
        GoogleSignInOptions googleSignInOptions;
        String e9;
        this.f16020a = 0;
        b a2 = b.a(context);
        this.f16021b = a2;
        this.f16022c = a2.b();
        String e10 = a2.e("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(e10) && (e9 = a2.e(b.f("googleSignInOptions", e10))) != null) {
            try {
                googleSignInOptions = GoogleSignInOptions.i(e9);
            } catch (JSONException unused) {
            }
            this.f16023d = googleSignInOptions;
        }
        googleSignInOptions = null;
        this.f16023d = googleSignInOptions;
    }

    public k(AbstractC0315o abstractC0315o, String str, C0302b c0302b) {
        this.f16020a = 19;
        this.f16021b = str;
        this.f16022c = c0302b;
        this.f16023d = abstractC0315o;
    }

    public k(Context context, Z6.f fVar) {
        this.f16020a = 2;
        this.f16023d = new HashMap();
        this.f16021b = context;
        this.f16022c = fVar;
    }

    public k(Y2.i iVar, V2.c cVar, B b9, Y2.p pVar) {
        this.f16020a = 20;
        this.f16021b = iVar;
        this.f16022c = cVar;
        this.f16023d = pVar;
    }

    public k(Z5.b bVar) {
        int i9;
        int i10;
        this.f16020a = 24;
        int i11 = bVar.f8178b;
        if (i11 >= 8 && i11 <= 144 && (i9 = i11 & 1) == 0) {
            C0659c[] c0659cArr = C0659c.f11472h;
            if (i9 == 0) {
                int i12 = bVar.f8177a;
                if ((i12 & 1) == 0) {
                    C0659c[] c0659cArr2 = C0659c.f11472h;
                    for (int i13 = 0; i13 < 30; i13++) {
                        C0659c c0659c = c0659cArr2[i13];
                        int i14 = c0659c.f11474b;
                        if (i14 == i11 && (i10 = c0659c.f11475c) == i12) {
                            this.f16023d = c0659c;
                            if (i11 == i14) {
                                int i15 = c0659c.f11476d;
                                int i16 = i14 / i15;
                                int i17 = c0659c.f11477e;
                                int i18 = i10 / i17;
                                Z5.b bVar2 = new Z5.b(i18 * i17, i16 * i15);
                                for (int i19 = 0; i19 < i16; i19++) {
                                    int i20 = i19 * i15;
                                    for (int i21 = 0; i21 < i18; i21++) {
                                        int i22 = i21 * i17;
                                        for (int i23 = 0; i23 < i15; i23++) {
                                            int i24 = ((i15 + 2) * i19) + 1 + i23;
                                            int i25 = i20 + i23;
                                            for (int i26 = 0; i26 < i17; i26++) {
                                                if (bVar.b(((i17 + 2) * i21) + 1 + i26, i24)) {
                                                    bVar2.f(i22 + i26, i25);
                                                }
                                            }
                                        }
                                    }
                                }
                                this.f16021b = bVar2;
                                this.f16022c = new Z5.b(bVar2.f8177a, bVar2.f8178b);
                                return;
                            }
                            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                        }
                    }
                    throw V5.e.a();
                }
            }
            throw V5.e.a();
        }
        throw V5.e.a();
    }

    @Override // W.h
    public void h() {
    }

    public k(Uri uri, w wVar) {
        Uri parse;
        this.f16020a = 12;
        this.f16023d = uri;
        if (wVar == null) {
            parse = N5.c.f4751k;
        } else {
            parse = Uri.parse("http://" + ((String) wVar.f4274b) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + wVar.f4273a + "/v0");
        }
        this.f16021b = parse;
        Uri.Builder appendEncodedPath = parse.buildUpon().appendPath("b").appendEncodedPath(uri.getAuthority());
        String H8 = AbstractC1032b.H(uri.getPath());
        if (H8.length() > 0 && !"/".equals(H8)) {
            appendEncodedPath = appendEncodedPath.appendPath("o").appendPath(H8);
        }
        this.f16022c = appendEncodedPath.build();
    }

    public k(List list) {
        this.f16020a = 8;
        this.f16021b = list;
        this.f16022c = new I[list.size()];
        D2.n nVar = new D2.n(new C0030x(this, 13));
        this.f16023d = nVar;
        nVar.k(3);
    }

    public k(x xVar) {
        this.f16020a = 13;
        this.f16021b = xVar;
        this.f16022c = new F0.l();
        this.f16023d = new ArrayList();
    }

    public k(String str) {
        this.f16020a = 7;
        C1371n c1371n = new C1371n();
        c1371n.l = AbstractC1341D.n("video/mp2t");
        c1371n.m = AbstractC1341D.n(str);
        this.f16021b = new C1372o(c1371n);
    }

    public k(Q4.i iVar) {
        this.f16020a = 23;
        this.f16022c = new HashSet();
        this.f16023d = iVar;
        if (iVar != null) {
            iVar.b();
            this.f16021b = iVar.f5448a;
        } else {
            Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            Log.e("FirebaseDatabase", "ERROR: You must call FirebaseApp.initializeApp() before using Firebase Database.");
            Log.e("FirebaseDatabase", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            throw new RuntimeException("You need to call FirebaseApp.initializeApp() before using Firebase Database.");
        }
    }

    public k(FirebaseMessagingService firebaseMessagingService, x xVar, ExecutorService executorService) {
        this.f16020a = 11;
        this.f16021b = executorService;
        this.f16022c = firebaseMessagingService;
        this.f16023d = xVar;
    }

    public k(byte[] bArr) {
        this.f16020a = 14;
        O4.o.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f16021b = secretKeySpec;
        if (B2.v.a(1)) {
            Cipher cipher = (Cipher) O4.i.f5034b.f5036a.o("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] i9 = AbstractC1195i.i(cipher.doFinal(new byte[16]));
            this.f16022c = i9;
            this.f16023d = AbstractC1195i.i(i9);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public k(t tVar) {
        this.f16020a = 17;
        this.f16021b = tVar;
    }

    public k(Context context, LocationManager locationManager) {
        this.f16020a = 27;
        this.f16023d = new C0887G();
        this.f16021b = context;
        this.f16022c = locationManager;
    }

    public k(Q6.b bVar, FlutterJNI flutterJNI) {
        this.f16020a = 21;
        L5.c cVar = new L5.c(this);
        J5.B b9 = new J5.B((Object) bVar, "flutter/accessibility", (Object) Z6.w.f8220a, (Object) null, 16);
        this.f16021b = b9;
        b9.F(cVar);
        this.f16022c = flutterJNI;
    }

    public k(J5.B b9, C0355g c0355g, C0731d c0731d, Set set) {
        this.f16020a = 25;
        this.f16021b = c0355g;
        this.f16022c = b9;
        this.f16023d = c0731d;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            P(str, 0, str.length(), 1, true, new V7.v(str, 3));
        }
    }

    public k(Z6.j jVar, Z6.i iVar) {
        this.f16020a = 22;
        this.f16023d = jVar;
        this.f16022c = new AtomicReference(null);
        this.f16021b = iVar;
    }

    public k(io.flutter.plugins.firebase.messaging.a aVar) {
        this.f16020a = 26;
        this.f16023d = aVar;
        this.f16021b = Executors.newSingleThreadExecutor();
        this.f16022c = new Handler(Looper.getMainLooper());
    }

    public k(g0 g0Var, List list) {
        this.f16020a = 1;
        this.f16021b = g0Var;
        this.f16022c = list;
        this.f16023d = L4.a.f4329b;
    }

    public k(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f16020a = 9;
        this.f16022c = arrayDeque;
        this.f16021b = bufferedReader;
    }

    public k(AudioTrack audioTrack, C0039d c0039d) {
        this.f16020a = 5;
        this.f16021b = audioTrack;
        this.f16022c = c0039d;
        this.f16023d = new AudioRouting.OnRoutingChangedListener() { // from class: E0.v
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                AudioDeviceInfo routedDevice;
                s3.k kVar = s3.k.this;
                if (((v) kVar.f16023d) == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                    return;
                }
                ((C0039d) kVar.f16022c).b(routedDevice);
            }
        };
        audioTrack.addOnRoutingChangedListener((E0.v) this.f16023d, new Handler(Looper.myLooper()));
    }
}
