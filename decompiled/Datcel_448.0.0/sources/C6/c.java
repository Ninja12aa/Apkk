package C6;

import B.j;
import C0.L;
import N1.C0142c;
import N1.C0145f;
import N1.C0146g;
import N1.C0147h;
import N1.C0151l;
import N1.F;
import N1.RunnableC0141b;
import N1.X;
import O6.B;
import android.animation.ValueAnimator;
import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.A;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import b0.C0420d;
import b5.i;
import b5.m;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.storage.v;
import com.gprinter.utils.SerialPortControl;
import com.linn.datcel.R;
import e5.n;
import e5.q;
import e5.s;
import e5.w;
import e5.x;
import e7.C0689a;
import g5.C0764g;
import g5.C0771n;
import g5.E;
import i7.C0829l;
import i7.InterfaceC0828k;
import i7.JobServiceEngineC0830m;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import l0.DialogInterfaceOnCancelListenerC0958q;
import o0.C1022c;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import q.C1120k;
import q.C1136s0;
import s3.k;
import t.C;
import u3.C1283b;
import v6.C1396b;
import v6.RunnableC1395a;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1148a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1149b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f1148a = i9;
        this.f1149b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        JobWorkItem dequeueWork;
        Intent intent;
        C0829l c0829l;
        while (true) {
            io.flutter.plugins.firebase.messaging.a aVar = (io.flutter.plugins.firebase.messaging.a) ((k) this.f1149b).f16023d;
            JobServiceEngineC0830m jobServiceEngineC0830m = aVar.f12870a;
            InterfaceC0828k interfaceC0828k = null;
            if (jobServiceEngineC0830m != null) {
                synchronized (jobServiceEngineC0830m.f12635b) {
                    JobParameters jobParameters = jobServiceEngineC0830m.f12636c;
                    if (jobParameters != null) {
                        try {
                            dequeueWork = jobParameters.dequeueWork();
                        } catch (SecurityException e9) {
                            Log.e("JobServiceEngineImpl", "Failed to run mParams.dequeueWork()!", e9);
                        }
                        if (dequeueWork != null) {
                            intent = dequeueWork.getIntent();
                            intent.setExtrasClassLoader(jobServiceEngineC0830m.f12634a.getClassLoader());
                            c0829l = new C0829l(jobServiceEngineC0830m, dequeueWork);
                            if (c0829l != null) {
                                interfaceC0828k = c0829l;
                                if (interfaceC0828k != null) {
                                    ((Handler) ((k) this.f1149b).f16022c).post(new c(this, 17));
                                    return;
                                }
                                io.flutter.plugins.firebase.messaging.a aVar2 = (io.flutter.plugins.firebase.messaging.a) ((k) this.f1149b).f16023d;
                                Intent intent2 = interfaceC0828k.getIntent();
                                FlutterFirebaseMessagingBackgroundService flutterFirebaseMessagingBackgroundService = (FlutterFirebaseMessagingBackgroundService) aVar2;
                                flutterFirebaseMessagingBackgroundService.getClass();
                                FlutterFirebaseMessagingBackgroundService.f12866v.getClass();
                                if (E2.e.f2049a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("callback_handle", 0L) != 0) {
                                    List list = FlutterFirebaseMessagingBackgroundService.f12865u;
                                    synchronized (list) {
                                        try {
                                            if (((AtomicBoolean) FlutterFirebaseMessagingBackgroundService.f12866v.f14912b).get()) {
                                                CountDownLatch countDownLatch = new CountDownLatch(1);
                                                new Handler(flutterFirebaseMessagingBackgroundService.getMainLooper()).post(new Z4.d(17, intent2, countDownLatch));
                                                try {
                                                    countDownLatch.await();
                                                } catch (InterruptedException e10) {
                                                    Log.i("FLTFireMsgService", "Exception waiting to execute Dart callback", e10);
                                                }
                                            } else {
                                                Log.i("FLTFireMsgService", "Service has not yet started, messages will be queued.");
                                                list.add(intent2);
                                            }
                                        } finally {
                                        }
                                    }
                                } else {
                                    Log.w("FLTFireMsgService", "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered.");
                                }
                                interfaceC0828k.a();
                            }
                        }
                    }
                }
                c0829l = null;
                if (c0829l != null) {
                }
            }
            synchronized (aVar.f12874e) {
                try {
                    if (aVar.f12874e.size() > 0) {
                        interfaceC0828k = (InterfaceC0828k) aVar.f12874e.remove(0);
                    }
                } finally {
                }
            }
            if (interfaceC0828k != null) {
            }
        }
    }

    private final void b() {
        p5.c cVar = (p5.c) this.f1149b;
        cVar.getClass();
        try {
            try {
                Socket d4 = cVar.d();
                synchronized (cVar) {
                    cVar.f14950b = d4;
                    if (cVar.f14949a == 5) {
                        try {
                            cVar.f14950b.close();
                            cVar.f14950b = null;
                            return;
                        } catch (IOException e9) {
                            throw new RuntimeException(e9);
                        }
                    }
                    DataInputStream dataInputStream = new DataInputStream(d4.getInputStream());
                    OutputStream outputStream = d4.getOutputStream();
                    outputStream.write(cVar.f14956h.f());
                    byte[] bArr = new byte[PipesIterator.DEFAULT_QUEUE_SIZE];
                    ArrayList arrayList = new ArrayList();
                    boolean z8 = false;
                    int i9 = 0;
                    while (!z8) {
                        int read = dataInputStream.read();
                        if (read == -1) {
                            throw new p5.d("Connection closed before handshake was complete");
                        }
                        byte b9 = (byte) read;
                        bArr[i9] = b9;
                        int i10 = i9 + 1;
                        if (b9 == 10 && bArr[i9 - 1] == 13) {
                            String str = new String(bArr, p5.c.m);
                            if (str.trim().equals(StringUtils.EMPTY)) {
                                z8 = true;
                            } else {
                                arrayList.add(str.trim());
                            }
                            bArr = new byte[PipesIterator.DEFAULT_QUEUE_SIZE];
                            i9 = 0;
                        } else {
                            if (i10 == 1000) {
                                throw new p5.d("Unexpected long line in handshake: " + new String(bArr, p5.c.m));
                            }
                            i9 = i10;
                        }
                    }
                    C1022c c1022c = cVar.f14956h;
                    String str2 = (String) arrayList.get(0);
                    c1022c.getClass();
                    C1022c.m(str2);
                    arrayList.remove(0);
                    HashMap hashMap = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String[] split = ((String) it.next()).split(": ", 2);
                        String str3 = split[0];
                        Locale locale = Locale.US;
                        hashMap.put(str3.toLowerCase(locale), split[1].toLowerCase(locale));
                    }
                    cVar.f14956h.getClass();
                    C1022c.l(hashMap);
                    p5.g gVar = cVar.f14955g;
                    gVar.getClass();
                    gVar.f14972f = Channels.newChannel(outputStream);
                    cVar.f14954f.f14961a = dataInputStream;
                    cVar.f14949a = 3;
                    cVar.f14955g.f14973g.start();
                    m mVar = cVar.f14951c;
                    ((x) mVar.f9452c).f11672i.execute(new w(mVar, 0));
                    cVar.f14954f.c();
                }
            } finally {
                cVar.a();
            }
        } catch (p5.d e10) {
            cVar.f14951c.U(e10);
        } catch (Throwable th) {
            cVar.f14951c.U(new p5.d("error while connecting: " + th.getMessage(), th));
        }
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [W0.l, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i9;
        boolean z8;
        Object obj;
        C1120k c1120k;
        int i10 = 2;
        int i11 = 3;
        int i12 = 0;
        int i13 = 1;
        switch (this.f1148a) {
            case 0:
                e eVar = (e) this.f1149b;
                L l = eVar.f1167K;
                if (l == null) {
                    return;
                }
                if (l.o() != eVar.f1179f) {
                    eVar.f();
                }
                L l8 = eVar.f1167K;
                l8.Y();
                int i14 = l8.f673e0.f965e;
                Handler handler = eVar.P;
                if (i14 == 2) {
                    handler.postDelayed(this, 200L);
                    return;
                } else {
                    if (i14 != 3) {
                        return;
                    }
                    if (eVar.f1167K.z()) {
                        handler.postDelayed(this, 500L);
                        return;
                    } else {
                        handler.postDelayed(this, 1000L);
                        return;
                    }
                }
            case 1:
                C0151l c0151l = (C0151l) this.f1149b;
                int i15 = c0151l.f4604A;
                ValueAnimator valueAnimator = c0151l.f4629z;
                if (i15 != 1) {
                    i9 = 2;
                    if (i15 != 2) {
                        return;
                    }
                } else {
                    i9 = 2;
                    valueAnimator.cancel();
                }
                c0151l.f4604A = 3;
                float[] fArr = new float[i9];
                fArr[0] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fArr[1] = 0.0f;
                valueAnimator.setFloatValues(fArr);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.f1149b;
                F f9 = recyclerView.f9227U;
                if (f9 != null) {
                    C0147h c0147h = (C0147h) f9;
                    ArrayList arrayList = c0147h.f4583h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0147h.f4585j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0147h.f4586k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0147h.f4584i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            long j9 = c0147h.f4426d;
                            if (hasNext) {
                                X x8 = (X) it.next();
                                View view = x8.f4492a;
                                ViewPropertyAnimator animate = view.animate();
                                c0147h.f4590q.add(x8);
                                animate.setDuration(j9).alpha(0.0f).setListener(new C0142c(c0147h, x8, animate, view)).start();
                            } else {
                                arrayList.clear();
                                if (!isEmpty2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    c0147h.m.add(arrayList5);
                                    arrayList2.clear();
                                    RunnableC0141b runnableC0141b = new RunnableC0141b(c0147h, arrayList5, 0);
                                    if (isEmpty) {
                                        runnableC0141b.run();
                                    } else {
                                        View view2 = ((C0146g) arrayList5.get(0)).f4570a.f4492a;
                                        WeakHashMap weakHashMap = U.L.f6624a;
                                        view2.postOnAnimationDelayed(runnableC0141b, j9);
                                    }
                                }
                                if (!isEmpty3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    c0147h.f4587n.add(arrayList6);
                                    arrayList3.clear();
                                    RunnableC0141b runnableC0141b2 = new RunnableC0141b(c0147h, arrayList6, 1);
                                    if (isEmpty) {
                                        runnableC0141b2.run();
                                    } else {
                                        View view3 = ((C0145f) arrayList6.get(0)).f4558a.f4492a;
                                        WeakHashMap weakHashMap2 = U.L.f6624a;
                                        view3.postOnAnimationDelayed(runnableC0141b2, j9);
                                    }
                                }
                                if (!isEmpty4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    c0147h.l.add(arrayList7);
                                    arrayList4.clear();
                                    RunnableC0141b runnableC0141b3 = new RunnableC0141b(c0147h, arrayList7, 2);
                                    if (isEmpty && isEmpty2 && isEmpty3) {
                                        runnableC0141b3.run();
                                    } else {
                                        if (isEmpty) {
                                            j9 = 0;
                                        }
                                        long max = Math.max(!isEmpty2 ? c0147h.f4427e : 0L, !isEmpty3 ? c0147h.f4428f : 0L) + j9;
                                        View view4 = ((X) arrayList7.get(0)).f4492a;
                                        WeakHashMap weakHashMap3 = U.L.f6624a;
                                        view4.postOnAnimationDelayed(runnableC0141b3, max);
                                    }
                                }
                            }
                        }
                    }
                    z8 = false;
                } else {
                    z8 = false;
                }
                recyclerView.f9259v0 = z8;
                return;
            case 3:
                ((StaggeredGridLayoutManager) this.f1149b).y0();
                return;
            case 4:
                N3.a aVar = (N3.a) this.f1149b;
                synchronized (aVar.f4705a) {
                    try {
                        if (aVar.b()) {
                            Log.e("WakeLock", String.valueOf(aVar.f4714j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            aVar.d();
                            if (aVar.b()) {
                                aVar.f4707c = 1;
                                aVar.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 5:
                B b9 = (B) this.f1149b;
                b9.f5047c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) b9.f5049e;
                C0420d c0420d = bottomSheetBehavior.f10271M;
                if (c0420d != null && c0420d.f()) {
                    b9.e(b9.f5046b);
                    return;
                } else {
                    if (bottomSheetBehavior.f10270L == 2) {
                        bottomSheetBehavior.C(b9.f5046b);
                        return;
                    }
                    return;
                }
            case 6:
                this.f1149b.e();
                return;
            case 7:
                X.d dVar = (X.d) this.f1149b;
                if (dVar.f7307B) {
                    boolean z9 = dVar.f7322z;
                    X.a aVar2 = dVar.f7310a;
                    if (z9) {
                        dVar.f7322z = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar2.f7300e = currentAnimationTimeMillis;
                        aVar2.f7302g = -1L;
                        aVar2.f7301f = currentAnimationTimeMillis;
                        aVar2.f7303h = 0.5f;
                    }
                    if ((aVar2.f7302g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar2.f7302g + aVar2.f7304i) || !dVar.e()) {
                        dVar.f7307B = false;
                        return;
                    }
                    boolean z10 = dVar.f7306A;
                    ListView listView = dVar.f7312c;
                    if (z10) {
                        dVar.f7306A = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (aVar2.f7301f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a2 = aVar2.a(currentAnimationTimeMillis2);
                    long j10 = currentAnimationTimeMillis2 - aVar2.f7301f;
                    aVar2.f7301f = currentAnimationTimeMillis2;
                    dVar.f7309D.scrollListBy((int) (j10 * ((a2 * 4.0f) + ((-4.0f) * a2 * a2)) * aVar2.f7299d));
                    WeakHashMap weakHashMap4 = U.L.f6624a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f1149b;
                Iterator it2 = firebaseAuth.f10925d.iterator();
                while (it2.hasNext()) {
                    ((C0689a) it2.next()).a(firebaseAuth);
                }
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                a8.d dVar2 = (a8.d) this.f1149b;
                if (dVar2.f8484a != null && dVar2.f8486c && dVar2.f8487d && dVar2.f8488e) {
                    dVar2.a();
                    return;
                }
                return;
            case 10:
                synchronized (((A) this.f1149b).f9037a) {
                    obj = ((A) this.f1149b).f9042f;
                    ((A) this.f1149b).f9042f = A.f9036k;
                }
                ((A) this.f1149b).j(obj);
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                ((C0420d) this.f1149b).n(0);
                return;
            case 12:
                C0771n c0771n = ((i) this.f1149b).f9442d;
                k kVar = c0771n.f12235i;
                if (kVar.N()) {
                    kVar.t("Purging writes", null, new Object[0]);
                }
                E e9 = c0771n.f12238n;
                e9.getClass();
                c0771n.m((List) e9.f12143g.e(new v(e9, i13)));
                c0771n.a(C0764g.f12192d, -25);
                s sVar = c0771n.f12229c;
                HashMap hashMap = sVar.f11643n;
                Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    ((q) it3.next()).f11620c.g("write_canceled", null);
                }
                ArrayList arrayList8 = sVar.m;
                Iterator it4 = arrayList8.iterator();
                while (it4.hasNext()) {
                    ((n) it4.next()).f11610d.g("write_canceled", null);
                }
                hashMap.clear();
                arrayList8.clear();
                if (!sVar.a()) {
                    sVar.f11631G = false;
                }
                sVar.b();
                return;
            case 13:
                ((com.google.android.gms.common.api.internal.A) this.f1149b).a();
                return;
            case 14:
                com.google.android.gms.common.api.internal.A a4 = (com.google.android.gms.common.api.internal.A) ((Y6.f) this.f1149b).f8065b;
                a4.f9987b.disconnect(a4.f9987b.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 15:
                ((I) this.f1149b).f10018k.c(new C1283b(4));
                return;
            case 16:
                s sVar2 = (s) this.f1149b;
                sVar2.f11629E = null;
                sVar2.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (!sVar2.d() || currentTimeMillis <= sVar2.f11630F + 60000) {
                    sVar2.b();
                    return;
                } else {
                    sVar2.c("connection_idle");
                    return;
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                ((io.flutter.plugins.firebase.messaging.a) ((k) ((c) this.f1149b).f1149b).f16023d).c();
                return;
            case 18:
                a();
                return;
            case 19:
                DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q = (DialogInterfaceOnCancelListenerC0958q) this.f1149b;
                dialogInterfaceOnCancelListenerC0958q.f13932n0.onDismiss(dialogInterfaceOnCancelListenerC0958q.f13940v0);
                return;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) this.f1149b;
                if (abstractComponentCallbacksC0965x.f13987X != null) {
                    abstractComponentCallbacksC0965x.n().getClass();
                    return;
                }
                return;
            case 21:
                ((C0930M) this.f1149b).z(true);
                return;
            case 22:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f1149b).f10534c.f14090t;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 23:
                E4.g gVar = u2.i.f16520a;
                if (gVar != null) {
                    gVar.e();
                    try {
                        Thread.sleep(2000L);
                    } catch (InterruptedException unused) {
                    }
                }
                H1.E e10 = (H1.E) this.f1149b;
                int d4 = j.d(1);
                if (d4 == 0) {
                    v6.c cVar = new v6.c(e10);
                    u2.i.f16520a = cVar;
                    AbstractC1422b.b("c", 5, "try to open connect printer");
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    cVar.f17145c = defaultAdapter;
                    if (defaultAdapter == null) {
                        throw new RuntimeException("The device does not support Bluetooth！");
                    }
                    if (defaultAdapter.isDiscovering()) {
                        cVar.f17145c.cancelDiscovery();
                    }
                    if (!cVar.f17145c.isEnabled()) {
                        AbstractC1422b.b("c", 5, "Bluetooth is not turned on...");
                        cVar.t();
                        return;
                    }
                    Y6.f fVar = cVar.f17150u;
                    if (fVar != null) {
                        try {
                            E2.e.B(new RunnableC1395a(cVar, i12));
                        } catch (IOException unused2) {
                            cVar.t();
                            return;
                        }
                    }
                    if (!BluetoothAdapter.checkBluetoothAddress(cVar.f17149t)) {
                        new RuntimeException("Bluetooth address is invalid");
                        cVar.t();
                        return;
                    }
                    BluetoothDevice remoteDevice = cVar.f17145c.getRemoteDevice(cVar.f17149t);
                    cVar.f17146d = remoteDevice;
                    cVar.f17155z.f2522e = remoteDevice.getName();
                    BluetoothSocket createInsecureRfcommSocketToServiceRecord = cVar.f17146d.createInsecureRfcommSocketToServiceRecord(v6.c.f17143B);
                    cVar.f17147e = createInsecureRfcommSocketToServiceRecord;
                    createInsecureRfcommSocketToServiceRecord.connect();
                    cVar.f2062a = cVar.f17147e.getInputStream();
                    cVar.f2063b = cVar.f17147e.getOutputStream();
                    if (fVar != null) {
                        int i16 = cVar.f17151v;
                        if (i16 == 0) {
                            E2.e.B(new RunnableC1395a(cVar, i13));
                            if (cVar.s(1) != -1) {
                                cVar.u(1);
                            } else if (cVar.s(3) != -1) {
                                cVar.u(3);
                            } else if (cVar.s(2) != -1) {
                                cVar.u(2);
                            } else if (cVar.s(4) != -1) {
                                cVar.u(4);
                            } else {
                                cVar.t();
                            }
                        } else {
                            cVar.u(i16);
                        }
                    }
                    C1396b c1396b = new C1396b(cVar, i12);
                    cVar.f17153x = c1396b;
                    c1396b.start();
                    return;
                }
                if (d4 == 2) {
                    v6.m mVar = new v6.m(e10);
                    u2.i.f16520a = mVar;
                    mVar.u();
                    return;
                }
                if (d4 != 3) {
                    if (d4 != 4) {
                        return;
                    }
                    v6.i iVar = new v6.i(e10);
                    u2.i.f16520a = iVar;
                    synchronized (iVar) {
                        try {
                            try {
                                try {
                                    if (iVar.f17182u != null) {
                                        E2.e.B(new v6.h(iVar, i12));
                                    }
                                    File file = new File((String) null);
                                    if (file.exists()) {
                                        SerialPortControl serialPortControl = new SerialPortControl(file);
                                        iVar.f17177c = serialPortControl;
                                        FileInputStream fileInputStream = serialPortControl.f11413a;
                                        iVar.f2062a = fileInputStream;
                                        FileOutputStream fileOutputStream = serialPortControl.f11414b;
                                        iVar.f2063b = fileOutputStream;
                                        if (fileInputStream != null && fileOutputStream != null) {
                                            if (iVar.f17182u != null) {
                                                int i17 = iVar.f17181t;
                                                if (i17 == 0) {
                                                    E2.e.B(new v6.h(iVar, i13));
                                                    iVar.s();
                                                } else {
                                                    iVar.u(i17);
                                                }
                                            }
                                            iVar.f17179e = true;
                                            C1396b c1396b2 = new C1396b(iVar, i10);
                                            iVar.f17184w = c1396b2;
                                            c1396b2.start();
                                            return;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } catch (Exception e11) {
                                if (iVar.f17182u != null) {
                                    E2.e.B(new v6.h(iVar, i11));
                                }
                                Log.e("i", "OS File error" + e11.getMessage());
                            }
                        } catch (IOException unused3) {
                            if (iVar.f17182u != null) {
                                E2.e.B(new v6.h(iVar, i11));
                            }
                        }
                        return;
                    }
                }
                v6.g gVar2 = new v6.g(e10);
                u2.i.f16520a = gVar2;
                Y6.f fVar2 = gVar2.f17168t;
                if (fVar2 != null) {
                    try {
                        E2.e.B(new v6.d(gVar2, i12));
                    } catch (UnknownHostException e12) {
                        AbstractC1422b.b("g", 5, "Socket conn fail:" + e12.getMessage());
                        if (gVar2.f17168t != null) {
                            E2.e.B(new v6.d(gVar2, i11));
                            return;
                        }
                        return;
                    } catch (IOException e13) {
                        AbstractC1422b.b("g", 5, "Socket conn fail:" + e13.getMessage());
                        e13.printStackTrace();
                        if (gVar2.f17168t != null) {
                            E2.e.B(new v6.d(gVar2, i11));
                            return;
                        }
                        return;
                    }
                }
                gVar2.f17164c = new Socket();
                gVar2.f17165d = InetAddress.getByName(null);
                gVar2.f17164c.connect(new InetSocketAddress(gVar2.f17165d, 0), PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
                AbstractC1422b.b("g", 5, "Socket conn success...");
                gVar2.f2062a = gVar2.f17164c.getInputStream();
                gVar2.f2063b = gVar2.f17164c.getOutputStream();
                if (fVar2 != null && gVar2.f17167f == 0) {
                    E2.e.B(new v6.d(gVar2, i13));
                    gVar2.s();
                    gVar2.u(gVar2.f17167f);
                }
                C1396b c1396b3 = new C1396b(gVar2, i13);
                gVar2.f17170v = c1396b3;
                c1396b3.start();
                v6.f fVar3 = new v6.f(gVar2);
                gVar2.f17169u = fVar3;
                fVar3.start();
                return;
            case 24:
                b();
                return;
            case 25:
                p5.g gVar3 = (p5.g) this.f1149b;
                gVar3.getClass();
                while (!gVar3.f14969c && !Thread.interrupted()) {
                    try {
                        gVar3.f14972f.write((ByteBuffer) gVar3.f14967a.take());
                    } catch (IOException e14) {
                        p5.d dVar3 = new p5.d("IO Exception", e14);
                        p5.c cVar2 = gVar3.f14971e;
                        cVar2.f14951c.U(dVar3);
                        if (cVar2.f14949a == 3) {
                            cVar2.a();
                        }
                        cVar2.b();
                        return;
                    } catch (InterruptedException unused4) {
                        return;
                    }
                }
                while (i12 < gVar3.f14967a.size()) {
                    gVar3.f14972f.write((ByteBuffer) gVar3.f14967a.take());
                    i12++;
                }
                return;
            case 26:
                C1136s0 c1136s0 = (C1136s0) this.f1149b;
                c1136s0.f15374y = null;
                c1136s0.drawableStateChanged();
                return;
            case 27:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f1149b;
                if (searchView$SearchAutoComplete.f8668f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f8668f = false;
                    return;
                }
                return;
            case 28:
                ActionMenuView actionMenuView = ((Toolbar) this.f1149b).f8735a;
                if (actionMenuView == null || (c1120k = actionMenuView.f8645G) == null) {
                    return;
                }
                c1120k.l();
                return;
            default:
                C c3 = (C) this.f1149b;
                Context q4 = c3.q();
                if (q4 == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                } else {
                    c3.f16076C0.f(1);
                    c3.f16076C0.e(q4.getString(R.string.fingerprint_dialog_touch_sensor));
                    return;
                }
        }
    }

    public c(Y6.f fVar) {
        this.f1148a = 14;
        Objects.requireNonNull(fVar);
        this.f1149b = fVar;
    }

    public c(com.google.android.gms.common.api.internal.A a2) {
        this.f1148a = 13;
        Objects.requireNonNull(a2);
        this.f1149b = a2;
    }

    public c(I i9) {
        this.f1148a = 15;
        Objects.requireNonNull(i9);
        this.f1149b = i9;
    }
}
