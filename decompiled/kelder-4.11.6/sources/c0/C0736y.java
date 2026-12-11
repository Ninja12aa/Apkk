package c0;

import D.RunnableC0092l0;
import D.W0;
import D.Y;
import V.J;
import V.RunnableC0201q;
import X2.AbstractC0329u;
import X2.K3;
import a0.AbstractC0599a;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.LruCache;
import android.util.Range;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import d0.AbstractC1271a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import u.AbstractC1781v;

/* renamed from: c0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0736y implements InterfaceC0723l {

    /* renamed from: E, reason: collision with root package name */
    public static final Range f6490E = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: C, reason: collision with root package name */
    public ScheduledFuture f6493C;

    /* renamed from: D, reason: collision with root package name */
    public int f6494D;

    /* renamed from: a, reason: collision with root package name */
    public final String f6495a;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6497c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaFormat f6498d;

    /* renamed from: e, reason: collision with root package name */
    public final MediaCodec f6499e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0722k f6500f;

    /* renamed from: g, reason: collision with root package name */
    public final K3.e f6501g;

    /* renamed from: h, reason: collision with root package name */
    public final G.k f6502h;

    /* renamed from: i, reason: collision with root package name */
    public final ListenableFuture f6503i;
    public final androidx.concurrent.futures.k j;

    /* renamed from: p, reason: collision with root package name */
    public final W0 f6509p;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6496b = new Object();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayDeque f6504k = new ArrayDeque();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayDeque f6505l = new ArrayDeque();

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f6506m = new HashSet();

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f6507n = new HashSet();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayDeque f6508o = new ArrayDeque();

    /* renamed from: q, reason: collision with root package name */
    public final I3.a f6510q = new I3.a(17);

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0724m f6511r = InterfaceC0724m.f6448H;

    /* renamed from: s, reason: collision with root package name */
    public Executor f6512s = AbstractC0329u.a();

    /* renamed from: t, reason: collision with root package name */
    public Range f6513t = f6490E;

    /* renamed from: u, reason: collision with root package name */
    public long f6514u = 0;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6515v = false;

    /* renamed from: w, reason: collision with root package name */
    public Long f6516w = null;

    /* renamed from: x, reason: collision with root package name */
    public ScheduledFuture f6517x = null;

    /* renamed from: y, reason: collision with root package name */
    public C0734w f6518y = null;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6519z = false;

    /* renamed from: A, reason: collision with root package name */
    public boolean f6491A = false;

    /* renamed from: B, reason: collision with root package name */
    public boolean f6492B = false;

    public C0736y(Executor executor, InterfaceC0725n interfaceC0725n) {
        executor.getClass();
        interfaceC0725n.getClass();
        LruCache lruCache = AbstractC1271a.f8442a;
        try {
            MediaCodec createEncoderByType = MediaCodec.createEncoderByType(interfaceC0725n.c());
            this.f6499e = createEncoderByType;
            MediaCodecInfo codecInfo = createEncoderByType.getCodecInfo();
            this.f6502h = new G.k(executor);
            MediaFormat b2 = interfaceC0725n.b();
            this.f6498d = b2;
            W0 a3 = interfaceC0725n.a();
            this.f6509p = a3;
            if (interfaceC0725n instanceof C0713b) {
                this.f6495a = "AudioEncoder";
                this.f6497c = false;
                this.f6500f = new C0732u(this);
                C0712a c0712a = new C0712a(codecInfo, interfaceC0725n.c());
                Objects.requireNonNull(((MediaCodecInfo.CodecCapabilities) c0712a.f2277S).getAudioCapabilities());
                this.f6501g = c0712a;
            } else {
                if (!(interfaceC0725n instanceof C0715d)) {
                    throw new C0708A("Unknown encoder config type");
                }
                this.f6495a = "VideoEncoder";
                this.f6497c = true;
                this.f6500f = new C0735x(this);
                C0711D c0711d = new C0711D(codecInfo, interfaceC0725n.c());
                if (b2.containsKey("bitrate")) {
                    int integer = b2.getInteger("bitrate");
                    int intValue = c0711d.f6404T.getBitrateRange().clamp(Integer.valueOf(integer)).intValue();
                    if (integer != intValue) {
                        b2.setInteger("bitrate", intValue);
                        B5.a.b("VideoEncoder", "updated bitrate from " + integer + " to " + intValue);
                    }
                }
                this.f6501g = c0711d;
            }
            B5.a.b(this.f6495a, "mInputTimebase = " + a3);
            B5.a.b(this.f6495a, "mMediaFormat = " + b2);
            try {
                h();
                AtomicReference atomicReference = new AtomicReference();
                this.f6503i = H.l.f(K3.a(new C0717f(atomicReference, 3)));
                androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) atomicReference.get();
                kVar.getClass();
                this.j = kVar;
                i(1);
            } catch (MediaCodec.CodecException e6) {
                throw new C0708A(e6);
            }
        } catch (IOException | IllegalArgumentException e7) {
            throw new C0708A(e7);
        }
    }

    public final ListenableFuture a() {
        switch (AbstractC1781v.j(this.f6494D)) {
            case 0:
                return new H.n(1, new IllegalStateException("Encoder is not started yet."));
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                AtomicReference atomicReference = new AtomicReference();
                androidx.concurrent.futures.n a3 = K3.a(new C0717f(atomicReference, 2));
                androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) atomicReference.get();
                kVar.getClass();
                this.f6505l.offer(kVar);
                kVar.a(new J(10, this, kVar), this.f6502h);
                c();
                return a3;
            case 7:
                return new H.n(1, new IllegalStateException("Encoder is in error state."));
            case 8:
                return new H.n(1, new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(this.f6494D)));
        }
    }

    public final void b(int i5, String str, Throwable th) {
        switch (AbstractC1781v.j(this.f6494D)) {
            case 0:
                d(i5, str, th);
                h();
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i(8);
                l(new RunnableC0726o(this, i5, str, th));
                break;
            case 7:
                B5.a.i(this.f6495a, "Get more than one error: " + str + "(" + i5 + ")", th);
                break;
        }
    }

    public final void c() {
        while (true) {
            ArrayDeque arrayDeque = this.f6505l;
            if (arrayDeque.isEmpty()) {
                return;
            }
            ArrayDeque arrayDeque2 = this.f6504k;
            if (arrayDeque2.isEmpty()) {
                return;
            }
            androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) arrayDeque.poll();
            Objects.requireNonNull(kVar);
            Integer num = (Integer) arrayDeque2.poll();
            Objects.requireNonNull(num);
            try {
                C0737z c0737z = new C0737z(this.f6499e, num.intValue());
                if (kVar.b(c0737z)) {
                    this.f6506m.add(c0737z);
                    H.l.f(c0737z.f6523d).addListener(new J(8, this, c0737z), this.f6502h);
                } else {
                    c0737z.a();
                }
            } catch (MediaCodec.CodecException e6) {
                b(1, e6.getMessage(), e6);
                return;
            }
        }
    }

    public final void d(int i5, String str, Throwable th) {
        InterfaceC0724m interfaceC0724m;
        Executor executor;
        synchronized (this.f6496b) {
            interfaceC0724m = this.f6511r;
            executor = this.f6512s;
        }
        try {
            executor.execute(new RunnableC0092l0(interfaceC0724m, i5, str, th));
        } catch (RejectedExecutionException e6) {
            B5.a.d(this.f6495a, "Unable to post to the supplied executor.", e6);
        }
    }

    public final void e() {
        this.f6510q.getClass();
        this.f6502h.execute(new RunnableC0728q(this, I3.a.g(), 0));
    }

    public final void f() {
        Surface surface;
        HashSet hashSet;
        if (this.f6519z) {
            this.f6499e.stop();
            this.f6519z = false;
        }
        this.f6499e.release();
        InterfaceC0722k interfaceC0722k = this.f6500f;
        if (interfaceC0722k instanceof C0735x) {
            C0735x c0735x = (C0735x) interfaceC0722k;
            synchronized (c0735x.f6484S) {
                surface = c0735x.f6485T;
                c0735x.f6485T = null;
                hashSet = new HashSet(c0735x.f6486U);
                c0735x.f6486U.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }
        i(9);
        this.j.b(null);
    }

    public final void g() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.f6499e.setParameters(bundle);
    }

    public final void h() {
        Y y6;
        G.k kVar;
        this.f6513t = f6490E;
        this.f6514u = 0L;
        this.f6508o.clear();
        this.f6504k.clear();
        Iterator it = this.f6505l.iterator();
        while (it.hasNext()) {
            ((androidx.concurrent.futures.k) it.next()).c();
        }
        this.f6505l.clear();
        this.f6499e.reset();
        this.f6519z = false;
        this.f6491A = false;
        this.f6492B = false;
        this.f6515v = false;
        ScheduledFuture scheduledFuture = this.f6517x;
        Surface surface = null;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f6517x = null;
        }
        ScheduledFuture scheduledFuture2 = this.f6493C;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
            this.f6493C = null;
        }
        C0734w c0734w = this.f6518y;
        if (c0734w != null) {
            c0734w.j = true;
        }
        C0734w c0734w2 = new C0734w(this);
        this.f6518y = c0734w2;
        this.f6499e.setCallback(c0734w2);
        this.f6499e.configure(this.f6498d, (Surface) null, (MediaCrypto) null, 1);
        InterfaceC0722k interfaceC0722k = this.f6500f;
        if (interfaceC0722k instanceof C0735x) {
            C0735x c0735x = (C0735x) interfaceC0722k;
            c0735x.getClass();
            EncoderNotUsePersistentInputSurfaceQuirk encoderNotUsePersistentInputSurfaceQuirk = (EncoderNotUsePersistentInputSurfaceQuirk) AbstractC0599a.f5117a.c(EncoderNotUsePersistentInputSurfaceQuirk.class);
            synchronized (c0735x.f6484S) {
                try {
                    if (encoderNotUsePersistentInputSurfaceQuirk == null) {
                        if (c0735x.f6485T == null) {
                            surface = MediaCodec.createPersistentInputSurface();
                            c0735x.f6485T = surface;
                        }
                        c0735x.f6489X.f6499e.setInputSurface(c0735x.f6485T);
                    } else {
                        Surface surface2 = c0735x.f6485T;
                        if (surface2 != null) {
                            c0735x.f6486U.add(surface2);
                        }
                        surface = c0735x.f6489X.f6499e.createInputSurface();
                        c0735x.f6485T = surface;
                    }
                    y6 = c0735x.f6487V;
                    kVar = c0735x.f6488W;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (surface == null || y6 == null || kVar == null) {
                return;
            }
            try {
                kVar.execute(new J(18, y6, surface));
            } catch (RejectedExecutionException e6) {
                B5.a.d(c0735x.f6489X.f6495a, "Unable to post to the supplied executor.", e6);
            }
        }
    }

    public final void i(int i5) {
        if (this.f6494D == i5) {
            return;
        }
        B5.a.b(this.f6495a, "Transitioning encoder internal state: " + android.support.v4.media.session.a.B(this.f6494D) + " --> " + android.support.v4.media.session.a.B(i5));
        this.f6494D = i5;
    }

    public final void j() {
        B5.a.b(this.f6495a, "signalCodecStop");
        InterfaceC0722k interfaceC0722k = this.f6500f;
        if (interfaceC0722k instanceof C0732u) {
            ((C0732u) interfaceC0722k).b(false);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f6506m.iterator();
            while (it.hasNext()) {
                arrayList.add(H.l.f(((C0737z) it.next()).f6523d));
            }
            H.l.i(arrayList).addListener(new RunnableC0201q(this, 3), this.f6502h);
            return;
        }
        if (interfaceC0722k instanceof C0735x) {
            try {
                if (AbstractC0599a.f5117a.c(SignalEosOutputBufferNotComeQuirk.class) != null) {
                    C0734w c0734w = this.f6518y;
                    G.k kVar = this.f6502h;
                    ScheduledFuture scheduledFuture = this.f6493C;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f6493C = AbstractC0329u.d().schedule(new J(9, kVar, c0734w), 1000L, TimeUnit.MILLISECONDS);
                }
                this.f6499e.signalEndOfInputStream();
                this.f6492B = true;
            } catch (MediaCodec.CodecException e6) {
                b(1, e6.getMessage(), e6);
            }
        }
    }

    public final void k() {
        this.f6510q.getClass();
        this.f6502h.execute(new RunnableC0728q(this, I3.a.g(), 1));
    }

    public final void l(Runnable runnable) {
        String str = this.f6495a;
        B5.a.b(str, "stopMediaCodec");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.f6507n;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(H.l.f(((C0721j) it.next()).f6445W));
        }
        HashSet hashSet2 = this.f6506m;
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            arrayList.add(H.l.f(((C0737z) it2.next()).f6523d));
        }
        if (!arrayList.isEmpty()) {
            B5.a.b(str, "Waiting for resources to return. encoded data = " + hashSet.size() + ", input buffers = " + hashSet2.size());
        }
        H.l.i(arrayList).addListener(new RunnableC0092l0(this, arrayList, runnable, 17), this.f6502h);
    }
}
