package q2;

import B.A;
import B.AbstractC0025m0;
import B.C0018j;
import B.C0036y;
import B.EnumC0037z;
import B.InterfaceC0007d0;
import B.InterfaceC0019j0;
import B.RunnableC0004c;
import B0.AbstractC0050m;
import B0.RunnableC0053p;
import E1.x;
import H.C;
import H.C0075g;
import H.C0079i;
import H.E;
import H.EnumC0098s;
import H.EnumC0100t;
import H.InterfaceC0076g0;
import H.InterfaceC0104v;
import H.W0;
import L0.AbstractC0114a;
import L0.C0115b;
import M1.S;
import O2.AbstractC0161a6;
import O2.AbstractC0291n6;
import O2.H5;
import O2.K0;
import O2.M0;
import O2.O0;
import O2.P0;
import O3.AbstractC0417e;
import O3.C0421i;
import O3.r;
import O3.y;
import P2.C0450e;
import U1.s;
import U1.t;
import V4.F;
import V4.u;
import android.accounts.Account;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.core.graphics.drawable.IconCompat;
import androidx.lifecycle.AbstractC0718p;
import androidx.lifecycle.P;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.recyclerview.widget.RecyclerView;
import b2.q;
import b3.o;
import c0.AbstractC0746E;
import c0.C0764m;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.internal.auth.AbstractC0792e;
import com.google.android.gms.internal.auth.C0784a;
import com.google.android.gms.internal.auth.G0;
import com.google.android.gms.internal.auth.H0;
import com.google.android.gms.internal.auth.I0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.firebase.messaging.FirebaseMessagingService;
import d2.InterfaceC0907b;
import g2.InterfaceC1005b;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.view.FlutterCallbackInformation;
import io.sentry.protocol.User;
import java.io.ByteArrayOutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.Key;
import java.security.KeyStore;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import m0.AbstractC1394c;
import o0.C1492b;
import org.json.JSONException;
import org.json.JSONObject;
import p4.C1546a;
import t5.AbstractC1729h;
import t5.AbstractC1735n;
import u2.p;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1567k implements a0.k, B3.a, S, K.c, InterfaceC0907b, p {

    /* renamed from: X, reason: collision with root package name */
    public static C1567k f12435X;

    /* renamed from: Y, reason: collision with root package name */
    public static C1567k f12436Y;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12437H;

    /* renamed from: L, reason: collision with root package name */
    public Object f12438L;

    /* renamed from: M, reason: collision with root package name */
    public Object f12439M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f12440Q;

    public /* synthetic */ C1567k(int i6) {
        this.f12437H = i6;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [a5.d, java.lang.Object] */
    public static C1567k B() {
        if (f12436Y == null) {
            Object obj = new Object();
            U4.a aVar = new U4.a(0);
            aVar.f4489b = 0;
            ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(aVar);
            FlutterJNI flutterJNI = new FlutterJNI();
            ?? obj2 = new Object();
            obj2.f5511a = false;
            obj2.f5512b = false;
            obj2.f5516f = flutterJNI;
            obj2.f5517g = newCachedThreadPool;
            C1567k c1567k = new C1567k(18);
            c1567k.f12438L = obj2;
            c1567k.f12439M = obj;
            c1567k.f12440Q = newCachedThreadPool;
            f12436Y = c1567k;
        }
        return f12436Y;
    }

    public static void H(List list, Size size, boolean z3) {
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
        if (z3) {
            list.addAll(arrayList);
        }
    }

    public static void I(List list, Size size, boolean z3) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            Size size2 = (Size) list.get(i6);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z3) {
            list.addAll(arrayList);
        }
    }

    public static synchronized C1567k J(Context context) {
        C1567k c1567k;
        synchronized (C1567k.class) {
            Context applicationContext = context.getApplicationContext();
            synchronized (C1567k.class) {
                c1567k = f12435X;
                if (c1567k == null) {
                    c1567k = new C1567k(applicationContext);
                    f12435X = c1567k;
                }
            }
            return c1567k;
        }
        return c1567k;
    }

    public static ArrayList t(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(I.b.f1435a);
        arrayList2.add(I.b.f1437c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (I.b.a((Rational) it2.next(), size)) {
                            break;
                        }
                    } else {
                        arrayList2.add(rational);
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static Rational v(int i6, boolean z3) {
        if (i6 == -1) {
            return null;
        }
        if (i6 != 0) {
            if (i6 != 1) {
                x.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i6);
                return null;
            }
            if (z3) {
                return I.b.f1437c;
            }
            return I.b.f1438d;
        }
        if (z3) {
            return I.b.f1435a;
        }
        return I.b.f1436b;
    }

    public static HashMap y(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = t(arrayList).iterator();
        while (it.hasNext()) {
            hashMap.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : hashMap.keySet()) {
                if (I.b.a(rational, size)) {
                    ((List) hashMap.get(rational)).add(size);
                }
            }
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v2, types: [c0.j, c0.E] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A() {
        r rVar;
        IconCompat d6;
        if (((Q3.c) this.f12440Q).o("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f12439M;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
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
        String x6 = ((Q3.c) this.f12440Q).x("gcm.n.image");
        if (!TextUtils.isEmpty(x6)) {
            try {
                rVar = new r(new URL(x6));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + x6);
            }
            if (rVar != null) {
                ExecutorService executorService = (ExecutorService) this.f12438L;
                b3.j jVar = new b3.j();
                rVar.f3255L = executorService.submit(new RunnableC0004c(rVar, 16, jVar));
                rVar.f3256M = jVar.f6233a;
            }
            C0421i a6 = AbstractC0417e.a((FirebaseMessagingService) this.f12439M, (Q3.c) this.f12440Q);
            C0764m c0764m = (C0764m) a6.f3235a;
            if (rVar != null) {
                try {
                    o oVar = rVar.f3256M;
                    v.g(oVar);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    Bitmap bitmap = (Bitmap) AbstractC0291n6.b(oVar, 5L);
                    c0764m.d(bitmap);
                    ?? abstractC0746E = new AbstractC0746E();
                    if (bitmap == null) {
                        d6 = null;
                    } else {
                        d6 = IconCompat.d(bitmap);
                    }
                    abstractC0746E.f6351e = d6;
                    abstractC0746E.f6352f = null;
                    abstractC0746E.f6353g = true;
                    c0764m.f(abstractC0746E);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    rVar.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e5) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e5.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    rVar.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.f12439M).getSystemService("notification")).notify((String) a6.f3236b, 0, ((C0764m) a6.f3235a).a());
            return true;
        }
        rVar = null;
        if (rVar != null) {
        }
        C0421i a62 = AbstractC0417e.a((FirebaseMessagingService) this.f12439M, (Q3.c) this.f12440Q);
        C0764m c0764m2 = (C0764m) a62.f3235a;
        if (rVar != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.f12439M).getSystemService("notification")).notify((String) a62.f3236b, 0, ((C0764m) a62.f3235a).a());
        return true;
    }

    @Override // K.c
    public void C(Throwable th) {
        Object obj;
        L4.a aVar = (L4.a) this.f12438L;
        A.d dVar = new A.d(27, aVar);
        if (M0.b()) {
            dVar.run();
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AbstractC1394c.f("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new RunnableC0004c(dVar, 10, countDownLatch)));
            try {
                if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                    throw new IllegalStateException("Timeout to wait main thread execution");
                }
            } catch (InterruptedException e5) {
                throw new RuntimeException(e5);
            }
        }
        A a6 = (A) aVar.f1923g;
        if (a6 != null) {
            synchronized (a6.f63b) {
                try {
                    a6.f66e.removeCallbacksAndMessages("retry_token");
                    int ordinal = a6.f75o.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal == 2 || ordinal == 3) {
                                a6.f75o = EnumC0037z.SHUTDOWN;
                                A.a(a6.f77q);
                                a6.f76p = AbstractC0161a6.a(new C0036y(0, a6));
                            }
                            obj = a6.f76p;
                        } else {
                            throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                        }
                    } else {
                        a6.f75o = EnumC0037z.SHUTDOWN;
                        obj = K.k.f1612M;
                    }
                } finally {
                }
            }
        } else {
            obj = K.k.f1612M;
        }
        G5.i.c(obj);
        synchronized (aVar.f1918b) {
            aVar.f1920d = null;
            aVar.f1921e = obj;
            ((HashMap) aVar.f1924h).clear();
            ((HashSet) aVar.f1925i).clear();
        }
        aVar.f1923g = null;
        aVar.f1917a = null;
    }

    public void D(KeyEvent keyEvent) {
        InputConnection inputConnection;
        HashSet hashSet = (HashSet) this.f12439M;
        F f2 = (F) this.f12440Q;
        if (f2 != null) {
            io.flutter.plugin.editing.l lVar = ((u) f2).h0;
            boolean z3 = false;
            if (lVar.f7866b.isAcceptingText() && (inputConnection = lVar.j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.d) {
                    io.flutter.plugin.editing.d dVar = (io.flutter.plugin.editing.d) inputConnection;
                    io.flutter.plugin.editing.g gVar = dVar.f7828d;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            z3 = dVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            z3 = dVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            z3 = dVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            z3 = dVar.e(false, keyEvent.isShiftPressed());
                        } else {
                            if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                                EditorInfo editorInfo = dVar.f7829e;
                                if ((editorInfo.inputType & 131072) == 0) {
                                    dVar.performEditorAction(editorInfo.imeOptions & 255);
                                    z3 = true;
                                }
                            }
                            int selectionStart = Selection.getSelectionStart(gVar);
                            int selectionEnd = Selection.getSelectionEnd(gVar);
                            int unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                int min = Math.min(selectionStart, selectionEnd);
                                int max = Math.max(selectionStart, selectionEnd);
                                dVar.beginBatchEdit();
                                if (min != max) {
                                    gVar.delete(min, max);
                                }
                                gVar.insert(min, (CharSequence) String.valueOf((char) unicodeChar));
                                int i6 = min + 1;
                                dVar.setSelection(i6, i6);
                                dVar.endBatchEdit();
                                z3 = true;
                            }
                        }
                    }
                } else {
                    z3 = inputConnection.sendKeyEvent(keyEvent);
                }
            }
            if (!z3) {
                hashSet.add(keyEvent);
                ((u) f2).getRootView().dispatchKeyEvent(keyEvent);
                if (hashSet.remove(keyEvent)) {
                    Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
                }
            }
        }
    }

    public void E(Activity activity, W0.j jVar) {
        WeakHashMap weakHashMap = (WeakHashMap) this.f12440Q;
        G5.i.f("activity", activity);
        ReentrantLock reentrantLock = (ReentrantLock) this.f12439M;
        reentrantLock.lock();
        try {
            if (jVar.equals((W0.j) weakHashMap.get(activity))) {
                return;
            }
            reentrantLock.unlock();
            Iterator it = ((Z0.k) ((Q3.c) this.f12438L).f3867L).f5319b.iterator();
            while (it.hasNext()) {
                Z0.j jVar2 = (Z0.j) it.next();
                if (jVar2.f5313a.equals(activity)) {
                    jVar2.f5315c = jVar;
                    jVar2.f5314b.accept(jVar);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public void F(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC0114a abstractC0114a = (AbstractC0114a) arrayList.get(i6);
            abstractC0114a.getClass();
            D3.b bVar = (D3.b) this.f12438L;
            Object[] objArr = (Object[]) bVar.f748b;
            G5.i.f("instance", abstractC0114a);
            int i7 = bVar.f747a;
            for (int i8 = 0; i8 < i7; i8++) {
                if (objArr[i8] == abstractC0114a) {
                    throw new IllegalStateException("Already in the pool!");
                }
            }
            int i9 = bVar.f747a;
            if (i9 < objArr.length) {
                objArr[i9] = abstractC0114a;
                bVar.f747a = i9 + 1;
            }
        }
        arrayList.clear();
    }

    public void G(String str) {
        if (str != null) {
            this.f12438L = str;
            return;
        }
        throw new NullPointerException("Null backendName");
    }

    public synchronized void K() {
        C1558b c1558b = (C1558b) this.f12438L;
        ReentrantLock reentrantLock = c1558b.f12414a;
        reentrantLock.lock();
        try {
            c1558b.f12415b.edit().clear().apply();
            reentrantLock.unlock();
            this.f12439M = null;
            this.f12440Q = null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // M1.S
    public void a(t1.n nVar) {
        String str;
        U1.o oVar = (U1.o) this.f12439M;
        U1.v d6 = oVar.d();
        s sVar = oVar.d().f4404Z;
        if (nVar != null) {
            str = nVar.getMessage();
        } else {
            str = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("Caught exception");
        if (str != null) {
            arrayList.add(str);
        }
        d6.c(new U1.u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), null));
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        Account account = (Account) this.f12438L;
        String str = (String) this.f12439M;
        Bundle bundle = (Bundle) this.f12440Q;
        H0 h0 = (H0) ((G0) obj).q();
        I0 i02 = new I0((b3.j) obj2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(h0.f1416g);
        int i6 = AbstractC0792e.f6602a;
        obtain.writeStrongBinder(i02);
        AbstractC0792e.b(obtain, account);
        obtain.writeString(str);
        AbstractC0792e.b(obtain, bundle);
        h0.r(obtain, 1);
    }

    @Override // B3.a
    public /* bridge */ /* synthetic */ B3.a b(Class cls, A3.d dVar) {
        ((HashMap) this.f12438L).put(cls, dVar);
        ((HashMap) this.f12439M).remove(cls);
        return this;
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        L4.a aVar = (L4.a) this.f12438L;
        aVar.f1923g = (A) this.f12439M;
        aVar.f1917a = K0.a((Context) this.f12440Q);
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        RunnableC0053p runnableC0053p = new RunnableC0053p(3, this);
        J.a a6 = O0.a();
        a0.n nVar = iVar.f5386c;
        if (nVar != null) {
            nVar.a(runnableC0053p, a6);
        }
        ((J.b) this.f12440Q).f1508H.set(iVar);
        return "HandlerScheduledFuture-" + ((Callable) this.f12439M).toString();
    }

    @Override // M1.S
    public void e(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.f12438L;
        U1.o oVar = (U1.o) this.f12439M;
        if (jSONObject != null) {
            try {
                string = jSONObject.getString(User.JsonKeys.ID);
            } catch (JSONException e5) {
                U1.v d6 = oVar.d();
                s sVar = oVar.d().f4404Z;
                String message = e5.getMessage();
                ArrayList arrayList = new ArrayList();
                arrayList.add("Caught exception");
                if (message != null) {
                    arrayList.add(message);
                }
                d6.c(new U1.u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), null));
                return;
            }
        } else {
            string = null;
        }
        bundle.putString("com.facebook.platform.extra.USER_ID", string);
        oVar.l((s) this.f12440Q, bundle);
    }

    public K3.b f() {
        if ("".isEmpty()) {
            return new K3.b((String) this.f12438L, ((Long) this.f12439M).longValue(), (K3.f) this.f12440Q);
        }
        throw new IllegalStateException("Missing required properties:".concat(""));
    }

    public b2.i g() {
        String str;
        if (((String) this.f12438L) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((Y1.d) this.f12440Q) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new b2.i((String) this.f12438L, (byte[]) this.f12439M, (Y1.d) this.f12440Q);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        return new q(new F3.f(12), new C1546a(11), (InterfaceC1005b) ((C0079i) this.f12438L).get(), (L4.a) ((n.H0) this.f12439M).get(), (y) ((y) this.f12440Q).get());
    }

    public void h(P.l lVar, Map.Entry entry) {
        E e5;
        P.l lVar2 = (P.l) entry.getValue();
        x.a("SurfaceProcessorNode", "     -> outputEdge = " + lVar2);
        Size size = lVar.f3375g.f1338a;
        Rect rect = ((R.b) entry.getKey()).f3886d;
        C0018j c0018j = null;
        if (lVar.f3371c) {
            e5 = (E) this.f12439M;
        } else {
            e5 = null;
        }
        C0018j c0018j2 = new C0018j(size, rect, e5, ((R.b) entry.getKey()).f3888f, ((R.b) entry.getKey()).f3889g);
        int i6 = ((R.b) entry.getKey()).f3885c;
        lVar2.getClass();
        M0.a();
        lVar2.a();
        AbstractC1394c.f("Consumer can only be linked once.", !lVar2.j);
        lVar2.j = true;
        P.k kVar = lVar2.f3379l;
        K.b g6 = K.i.g(kVar.c(), new P.i(lVar2, kVar, i6, c0018j2, c0018j), O0.d());
        g6.a(new K.h(g6, 0, new io.sentry.internal.debugmeta.b(this, lVar2, 18)), O0.d());
    }

    public Object i() {
        Object removeLast;
        synchronized (this.f12439M) {
            removeLast = ((ArrayDeque) this.f12438L).removeLast();
        }
        return removeLast;
    }

    public void j(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = (HashMap) this.f12438L;
        D3.h hVar = new D3.h(byteArrayOutputStream, hashMap, (HashMap) this.f12439M, (A3.d) this.f12440Q);
        if (obj == null) {
            return;
        }
        A3.d dVar = (A3.d) hashMap.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, hVar);
        } else {
            throw new RuntimeException("No encoder for " + obj.getClass());
        }
    }

    public byte[] k(byte[] bArr) {
        int q6 = q();
        byte[] bArr2 = new byte[q6];
        ((SecureRandom) this.f12439M).nextBytes(bArr2);
        AlgorithmParameterSpec s6 = s(bArr2);
        Cipher cipher = (Cipher) this.f12438L;
        cipher.init(1, (Key) this.f12440Q, s6);
        byte[] doFinal = cipher.doFinal(bArr);
        byte[] bArr3 = new byte[doFinal.length + q6];
        System.arraycopy(bArr2, 0, bArr3, 0, q6);
        System.arraycopy(doFinal, 0, bArr3, q6, doFinal.length);
        return bArr3;
    }

    public void l(InterfaceC0019j0 interfaceC0019j0) {
        InterfaceC0104v interfaceC0104v;
        InterfaceC0007d0 k6 = interfaceC0019j0.k();
        Object obj = null;
        if (k6 instanceof L.c) {
            interfaceC0104v = ((L.c) k6).f1707a;
        } else {
            interfaceC0104v = null;
        }
        if (interfaceC0104v == null || ((interfaceC0104v.m() != EnumC0098s.LOCKED_FOCUSED && interfaceC0104v.m() != EnumC0098s.PASSIVE_FOCUSED) || interfaceC0104v.g() != H.r.CONVERGED || interfaceC0104v.j() != EnumC0100t.CONVERGED)) {
            ((C1492b) this.f12440Q).getClass();
            interfaceC0019j0.close();
            return;
        }
        synchronized (this.f12439M) {
            try {
                if (((ArrayDeque) this.f12438L).size() >= 3) {
                    obj = i();
                }
                ((ArrayDeque) this.f12438L).addFirst(interfaceC0019j0);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((C1492b) this.f12440Q) != null && obj != null) {
            ((InterfaceC0019j0) obj).close();
        }
    }

    public int m(int i6, int i7) {
        ArrayList arrayList = (ArrayList) this.f12440Q;
        int size = arrayList.size();
        while (i7 < size) {
            ((AbstractC0114a) arrayList.get(i7)).getClass();
            i7++;
        }
        return i6;
    }

    public V n(Class cls, String str) {
        V a6;
        T t6;
        Y y2 = (Y) this.f12439M;
        G5.i.f("key", str);
        a0 a0Var = (a0) this.f12438L;
        a0Var.getClass();
        LinkedHashMap linkedHashMap = a0Var.f6037a;
        V v6 = (V) linkedHashMap.get(str);
        if (cls.isInstance(v6)) {
            if (y2 instanceof T) {
                t6 = (T) y2;
            } else {
                t6 = null;
            }
            if (t6 != null) {
                G5.i.c(v6);
                AbstractC0718p abstractC0718p = t6.f6025Q;
                if (abstractC0718p != null) {
                    M0.e eVar = t6.f6026X;
                    G5.i.c(eVar);
                    P.a(v6, eVar, abstractC0718p);
                }
            }
            G5.i.d("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get", v6);
            return v6;
        }
        D0.b bVar = new D0.b((AbstractC0050m) this.f12440Q);
        ((LinkedHashMap) bVar.f602a).put(W.f6033b, str);
        try {
            a6 = y2.o(cls, bVar);
        } catch (AbstractMethodError unused) {
            a6 = y2.a(cls);
        }
        G5.i.f("viewModel", a6);
        V v7 = (V) linkedHashMap.put(str, a6);
        if (v7 != null) {
            v7.b();
        }
        return a6;
    }

    public String o() {
        return "VGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    }

    public Cipher p() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    public int q() {
        return 16;
    }

    public void r(C1081j c1081j) {
        try {
            V2.h hVar = (V2.h) this.f12439M;
            U2.j jVar = new U2.j(this, c1081j);
            Parcel o6 = hVar.o();
            M2.o.d(o6, jVar);
            hVar.r(o6, 9);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public AlgorithmParameterSpec s(byte[] bArr) {
        return new IvParameterSpec(bArr);
    }

    public String toString() {
        switch (this.f12437H) {
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0115b) this.f12439M).toString() + ", hidden list:" + ((ArrayList) this.f12440Q).size();
            case 21:
                StringBuilder sb = new StringBuilder("DartCallback( bundle path: ");
                sb.append((String) this.f12439M);
                sb.append(", library path: ");
                FlutterCallbackInformation flutterCallbackInformation = (FlutterCallbackInformation) this.f12440Q;
                sb.append(flutterCallbackInformation.callbackLibraryPath);
                sb.append(", function: ");
                return AbstractC0025m0.o(sb, flutterCallbackInformation.callbackName, " )");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ce, code lost:
    
        if (O.a.a(r4) < (r5.getHeight() * r5.getWidth())) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList u(W0 w02) {
        ArrayList arrayList;
        Size[] sizeArr;
        List asList;
        boolean z3;
        Rational rational;
        C c6 = (C) this.f12438L;
        InterfaceC0076g0 interfaceC0076g0 = (InterfaceC0076g0) w02;
        List list = (List) interfaceC0076g0.h(InterfaceC0076g0.f1324s, null);
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return arrayList;
        }
        S.b bVar = (S.b) interfaceC0076g0.h(InterfaceC0076g0.f1323r, null);
        List<Pair> list2 = (List) interfaceC0076g0.h(InterfaceC0076g0.f1322q, null);
        int A6 = w02.A();
        if (list2 != null) {
            for (Pair pair : list2) {
                if (((Integer) pair.first).intValue() == A6) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
        }
        sizeArr = null;
        if (sizeArr == null) {
            asList = null;
        } else {
            asList = Arrays.asList(sizeArr);
        }
        if (asList == null) {
            asList = c6.k(A6);
        }
        ArrayList arrayList2 = new ArrayList(asList);
        Collections.sort(arrayList2, new I.c(true));
        if (arrayList2.isEmpty()) {
            x.m("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + A6 + ".");
        }
        if (bVar == null) {
            L.k kVar = (L.k) this.f12440Q;
            kVar.getClass();
            if (arrayList2.isEmpty()) {
                return arrayList2;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            Collections.sort(arrayList3, new I.c(true));
            ArrayList arrayList4 = new ArrayList();
            InterfaceC0076g0 interfaceC0076g02 = (InterfaceC0076g0) w02;
            Size size = (Size) interfaceC0076g02.h(InterfaceC0076g0.f1321p, null);
            Size size2 = (Size) arrayList3.get(0);
            if (size != null) {
            }
            size = size2;
            Size a6 = kVar.a(interfaceC0076g02);
            Size size3 = O.a.f2274b;
            int a7 = O.a.a(size3);
            if (O.a.a(size) < a7) {
                size3 = O.a.f2273a;
            } else if (a6 != null) {
                if (a6.getHeight() * a6.getWidth() < a7) {
                    size3 = a6;
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Size size4 = (Size) it.next();
                if (O.a.a(size4) <= size.getHeight() * size.getWidth()) {
                    if (size4.getHeight() * size4.getWidth() >= O.a.a(size3) && !arrayList4.contains(size4)) {
                        arrayList4.add(size4);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                C0075g c0075g = InterfaceC0076g0.j;
                if (interfaceC0076g02.d(c0075g)) {
                    rational = v(((Integer) interfaceC0076g02.b(c0075g)).intValue(), kVar.f1740d);
                } else {
                    Size a8 = kVar.a(interfaceC0076g02);
                    if (a8 != null) {
                        Iterator it2 = t(arrayList4).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Rational rational2 = (Rational) it2.next();
                                if (I.b.a(rational2, a8)) {
                                    rational = rational2;
                                    break;
                                }
                            } else {
                                rational = new Rational(a8.getWidth(), a8.getHeight());
                                break;
                            }
                        }
                    } else {
                        rational = null;
                    }
                }
                if (a6 == null) {
                    a6 = (Size) interfaceC0076g02.h(InterfaceC0076g0.f1320o, null);
                }
                ArrayList arrayList5 = new ArrayList();
                new HashMap();
                if (rational == null) {
                    arrayList5.addAll(arrayList4);
                    if (a6 != null) {
                        H(arrayList5, a6, true);
                        return arrayList5;
                    }
                } else {
                    HashMap y2 = y(arrayList4);
                    if (a6 != null) {
                        Iterator it3 = y2.keySet().iterator();
                        while (it3.hasNext()) {
                            H((List) y2.get((Rational) it3.next()), a6, true);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(y2.keySet());
                    Collections.sort(arrayList6, new I.a(rational, kVar.f1739c));
                    Iterator it4 = arrayList6.iterator();
                    while (it4.hasNext()) {
                        for (Size size5 : (List) y2.get((Rational) it4.next())) {
                            if (!arrayList5.contains(size5)) {
                                arrayList5.add(size5);
                            }
                        }
                    }
                }
                return arrayList5;
            }
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size3 + "\nmaxSize = " + size + "\ninitial size list: " + arrayList3);
        }
        Size size6 = (Size) ((InterfaceC0076g0) w02).h(InterfaceC0076g0.f1321p, null);
        interfaceC0076g0.l();
        if (!((Boolean) w02.h(W0.f1239C, Boolean.FALSE)).booleanValue()) {
            w02.A();
        }
        x.a("SupportedOutputSizesCollector", "useCaseConfig = " + w02 + ", candidateSizes = " + arrayList2);
        S.b bVar2 = (S.b) interfaceC0076g0.b(InterfaceC0076g0.f1323r);
        Rational rational3 = (Rational) this.f12439M;
        S.a aVar = bVar2.f4044a;
        HashMap y6 = y(arrayList2);
        if (rational3 == null || rational3.getNumerator() >= rational3.getDenominator()) {
            z3 = true;
        } else {
            z3 = false;
        }
        aVar.getClass();
        Rational v6 = v(0, z3);
        ArrayList arrayList7 = new ArrayList(y6.keySet());
        Collections.sort(arrayList7, new I.a(v6, rational3));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            Rational rational4 = (Rational) it5.next();
            linkedHashMap.put(rational4, (List) y6.get(rational4));
        }
        if (size6 != null) {
            Size size7 = O.a.f2273a;
            int height = size6.getHeight() * size6.getWidth();
            Iterator it6 = linkedHashMap.keySet().iterator();
            while (it6.hasNext()) {
                List<Size> list3 = (List) linkedHashMap.get((Rational) it6.next());
                ArrayList arrayList8 = new ArrayList();
                for (Size size8 : list3) {
                    if (O.a.a(size8) <= height) {
                        arrayList8.add(size8);
                    }
                }
                list3.clear();
                list3.addAll(arrayList8);
            }
        }
        S.c cVar = bVar2.f4045b;
        if (cVar != null) {
            Iterator it7 = linkedHashMap.keySet().iterator();
            while (it7.hasNext()) {
                List list4 = (List) linkedHashMap.get((Rational) it7.next());
                if (!list4.isEmpty()) {
                    int i6 = cVar.f4048b;
                    if (!cVar.equals(S.c.f4046c)) {
                        Size size9 = cVar.f4047a;
                        if (i6 != 0) {
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        if (i6 == 4) {
                                            I(list4, size9, false);
                                        }
                                    } else {
                                        I(list4, size9, true);
                                    }
                                } else {
                                    H(list4, size9, false);
                                }
                            } else {
                                H(list4, size9, true);
                            }
                        } else {
                            boolean contains = list4.contains(size9);
                            list4.clear();
                            if (contains) {
                                list4.add(size9);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it8 = linkedHashMap.values().iterator();
        while (it8.hasNext()) {
            for (Size size10 : (List) it8.next()) {
                if (!arrayList9.contains(size10)) {
                    arrayList9.add(size10);
                }
            }
        }
        return arrayList9;
    }

    public View w(int i6) {
        return ((RecyclerView) ((Q3.c) this.f12438L).f3867L).getChildAt(i6);
    }

    public int x() {
        return ((RecyclerView) ((Q3.c) this.f12438L).f3867L).getChildCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [V4.D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [R4.s, java.lang.Object] */
    public boolean z(KeyEvent keyEvent) {
        V4.E[] eArr = (V4.E[]) this.f12438L;
        if (((HashSet) this.f12439M).remove(keyEvent)) {
            return false;
        }
        if (eArr.length > 0) {
            ?? obj = new Object();
            obj.f4677d = this;
            obj.f4675b = ((V4.E[]) this.f12438L).length;
            obj.f4674a = false;
            obj.f4676c = keyEvent;
            for (com.it_nomads.fluttersecurestorage.ciphers.c cVar : eArr) {
                ?? obj2 = new Object();
                obj2.f3990b = obj;
                obj2.f3989a = false;
                cVar.B(keyEvent, obj2);
            }
            return true;
        }
        D(keyEvent);
        return true;
    }

    public /* synthetic */ C1567k(C0784a c0784a, Account account, String str, Bundle bundle) {
        this.f12437H = 28;
        this.f12438L = account;
        this.f12439M = str;
        this.f12440Q = bundle;
    }

    public /* synthetic */ C1567k(Object obj, Object obj2, Object obj3, int i6) {
        this.f12437H = i6;
        this.f12438L = obj;
        this.f12439M = obj2;
        this.f12440Q = obj3;
    }

    public C1567k() {
        this.f12437H = 12;
        this.f12438L = new HashMap();
        this.f12439M = new HashMap();
        this.f12440Q = C0450e.f3538c;
    }

    public C1567k(U2.f fVar, V2.h hVar) {
        this.f12437H = 17;
        this.f12439M = hVar;
        v.g(fVar);
        this.f12438L = fVar;
    }

    public C1567k(Context context) {
        String d6;
        this.f12437H = 0;
        C1558b a6 = C1558b.a(context);
        this.f12438L = a6;
        this.f12439M = a6.b();
        String d7 = a6.d("defaultGoogleSignInAccount");
        GoogleSignInOptions googleSignInOptions = null;
        if (!TextUtils.isEmpty(d7) && (d6 = a6.d(C1558b.f("googleSignInOptions", d7))) != null) {
            try {
                googleSignInOptions = GoogleSignInOptions.b(d6);
            } catch (JSONException unused) {
            }
        }
        this.f12440Q = googleSignInOptions;
    }

    public C1567k(V0.a aVar, Context context) {
        this.f12437H = 29;
        this.f12439M = new SecureRandom();
        String o6 = o();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSecureKeyStorage", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String string = sharedPreferences.getString(o6, null);
        this.f12438L = p();
        if (string != null) {
            try {
                this.f12440Q = aVar.a0(Base64.decode(string, 0));
                return;
            } catch (Exception e5) {
                Log.e("StorageCipher18Impl", "unwrap key failed", e5);
            }
        }
        byte[] bArr = new byte[16];
        ((SecureRandom) this.f12439M).nextBytes(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f12440Q = secretKeySpec;
        aVar.getClass();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) aVar.f4558L;
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate != null) {
            PublicKey publicKey = certificate.getPublicKey();
            if (publicKey != null) {
                Cipher U6 = aVar.U();
                U6.init(3, publicKey, aVar.S());
                edit.putString(o6, Base64.encodeToString(U6.wrap(secretKeySpec), 0));
                edit.apply();
                return;
            }
            throw new Exception(AbstractC0025m0.C("No key found under alias: ", str));
        }
        throw new Exception(AbstractC0025m0.C("No certificate found under alias: ", str));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [L5.e, L5.d] */
    public C1567k(List list) {
        ArrayList arrayList;
        this.f12437H = 16;
        String uuid = UUID.randomUUID().toString();
        G5.i.e("randomUUID().toString()", uuid);
        ?? dVar = new L5.d(43, RecognitionOptions.ITF, 1);
        J5.d dVar2 = J5.e.f1592H;
        try {
            int a6 = P0.a(dVar);
            Iterable aVar = new L5.a('a', 'z');
            L5.a aVar2 = new L5.a('A', 'Z');
            if (aVar instanceof Collection) {
                arrayList = AbstractC1729h.t((Collection) aVar, aVar2);
            } else {
                ArrayList arrayList2 = new ArrayList();
                AbstractC1735n.h(aVar, arrayList2);
                AbstractC1735n.h(aVar2, arrayList2);
                arrayList = arrayList2;
            }
            ArrayList u6 = AbstractC1729h.u(AbstractC1729h.u(AbstractC1729h.u(AbstractC1729h.u(AbstractC1729h.t(arrayList, new L5.a('0', '9')), '-'), '.'), '_'), '~');
            ArrayList arrayList3 = new ArrayList(a6);
            for (int i6 = 0; i6 < a6; i6++) {
                J5.d dVar3 = J5.e.f1592H;
                if (!u6.isEmpty()) {
                    Character ch = (Character) u6.get(dVar3.c(u6.size()));
                    ch.getClass();
                    arrayList3.add(ch);
                } else {
                    throw new NoSuchElementException("Collection is empty.");
                }
            }
            String q6 = AbstractC1729h.q(arrayList3, "", null, null, null, 62);
            G5.i.f("codeVerifier", q6);
            if ((uuid.length() == 0 ? false : !(uuid.indexOf(32, 0) >= 0)) && H5.b(q6)) {
                HashSet hashSet = list != null ? new HashSet(list) : new HashSet();
                hashSet.add("openid");
                Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
                G5.i.e("unmodifiableSet(permissions)", unmodifiableSet);
                this.f12438L = unmodifiableSet;
                this.f12439M = uuid;
                this.f12440Q = q6;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (IllegalArgumentException e5) {
            throw new NoSuchElementException(e5.getMessage());
        }
    }

    public C1567k(a0 a0Var, Y y2, AbstractC0050m abstractC0050m) {
        this.f12437H = 24;
        G5.i.f("store", a0Var);
        G5.i.f("defaultCreationExtras", abstractC0050m);
        this.f12438L = a0Var;
        this.f12439M = y2;
        this.f12440Q = abstractC0050m;
    }

    public C1567k(Q3.c cVar) {
        this.f12437H = 7;
        this.f12438L = cVar;
        this.f12439M = new C0115b();
        this.f12440Q = new ArrayList();
    }

    public C1567k(C1492b c1492b) {
        this.f12437H = 8;
        this.f12439M = new Object();
        this.f12438L = new ArrayDeque(3);
        this.f12440Q = c1492b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1567k(a0 a0Var, Y y2) {
        this(a0Var, y2, D0.a.f738b);
        this.f12437H = 24;
        G5.i.f("store", a0Var);
    }

    public C1567k(FirebaseMessagingService firebaseMessagingService, Q3.c cVar, ExecutorService executorService) {
        this.f12437H = 9;
        this.f12438L = executorService;
        this.f12439M = firebaseMessagingService;
        this.f12440Q = cVar;
    }

    public C1567k(n1.h hVar) {
        this.f12437H = 6;
        this.f12438L = new D3.b(30, 9);
        this.f12439M = new ArrayList();
        this.f12440Q = new ArrayList();
    }

    public C1567k(C c6, Size size) {
        Rational rational;
        this.f12437H = 5;
        this.f12438L = c6;
        c6.b();
        c6.c();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List k6 = c6.k(RecognitionOptions.QR_CODE);
            if (k6.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(k6, new I.c(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.f12439M = rational;
        this.f12440Q = new L.k(c6, rational);
    }

    public C1567k(E e5, P.c cVar) {
        this.f12437H = 11;
        this.f12439M = e5;
        this.f12438L = cVar;
    }

    public C1567k(F f2) {
        this.f12437H = 20;
        this.f12439M = new HashSet();
        this.f12440Q = f2;
        u uVar = (u) f2;
        this.f12438L = new V4.E[]{new V4.C(uVar.getBinaryMessenger()), new V0.a(new Q3.c(uVar.getBinaryMessenger()))};
        new A2.f(uVar.getBinaryMessenger()).f35L = this;
    }

    public C1567k(J.b bVar, Handler handler, Callable callable) {
        this.f12437H = 3;
        this.f12440Q = bVar;
        this.f12438L = handler;
        this.f12439M = callable;
    }

    public C1567k(Matcher matcher, String str) {
        this.f12437H = 10;
        this.f12438L = matcher;
        this.f12439M = str;
    }

    public C1567k(Q3.c cVar, byte b6) {
        this.f12437H = 22;
        this.f12438L = cVar;
        this.f12439M = new ReentrantLock();
        this.f12440Q = new WeakHashMap();
    }
}
