package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import com.squareup.picasso.a;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: o, reason: collision with root package name */
    static final Handler f25915o = new a(Looper.getMainLooper());

    /* renamed from: p, reason: collision with root package name */
    static volatile p f25916p = null;

    /* renamed from: a, reason: collision with root package name */
    private final g f25917a;

    /* renamed from: b, reason: collision with root package name */
    private final c f25918b;

    /* renamed from: c, reason: collision with root package name */
    private final List f25919c;

    /* renamed from: d, reason: collision with root package name */
    final Context f25920d;

    /* renamed from: e, reason: collision with root package name */
    final com.squareup.picasso.f f25921e;

    /* renamed from: f, reason: collision with root package name */
    final u7.a f25922f;

    /* renamed from: g, reason: collision with root package name */
    final v f25923g;

    /* renamed from: h, reason: collision with root package name */
    final Map f25924h;

    /* renamed from: i, reason: collision with root package name */
    final Map f25925i;

    /* renamed from: j, reason: collision with root package name */
    final ReferenceQueue f25926j;

    /* renamed from: k, reason: collision with root package name */
    final Bitmap.Config f25927k;

    /* renamed from: l, reason: collision with root package name */
    boolean f25928l;

    /* renamed from: m, reason: collision with root package name */
    volatile boolean f25929m;

    /* renamed from: n, reason: collision with root package name */
    boolean f25930n;

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 3) {
                com.squareup.picasso.a aVar = (com.squareup.picasso.a) message.obj;
                if (aVar.g().f25929m) {
                    w.t("Main", "canceled", aVar.f25817b.d(), "target got garbage collected");
                }
                aVar.f25816a.a(aVar.k());
                return;
            }
            int i11 = 0;
            if (i10 == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i11 < size) {
                    com.squareup.picasso.c cVar = (com.squareup.picasso.c) list.get(i11);
                    cVar.f25838b.b(cVar);
                    i11++;
                }
                return;
            }
            if (i10 != 13) {
                throw new AssertionError("Unknown handler message received: " + message.what);
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            while (i11 < size2) {
                com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) list2.get(i11);
                aVar2.f25816a.j(aVar2);
                i11++;
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Context f25931a;

        /* renamed from: b, reason: collision with root package name */
        private u7.b f25932b;

        /* renamed from: c, reason: collision with root package name */
        private ExecutorService f25933c;

        /* renamed from: d, reason: collision with root package name */
        private u7.a f25934d;

        /* renamed from: e, reason: collision with root package name */
        private g f25935e;

        /* renamed from: f, reason: collision with root package name */
        private List f25936f;

        /* renamed from: g, reason: collision with root package name */
        private Bitmap.Config f25937g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f25938h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f25939i;

        public b(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.f25931a = context.getApplicationContext();
        }

        public p a() {
            Context context = this.f25931a;
            if (this.f25932b == null) {
                this.f25932b = new o(context);
            }
            if (this.f25934d == null) {
                this.f25934d = new i(context);
            }
            if (this.f25933c == null) {
                this.f25933c = new q();
            }
            if (this.f25935e == null) {
                this.f25935e = g.f25953a;
            }
            v vVar = new v(this.f25934d);
            return new p(context, new com.squareup.picasso.f(context, this.f25933c, p.f25915o, this.f25932b, this.f25934d, vVar), this.f25934d, null, this.f25935e, this.f25936f, vVar, this.f25937g, this.f25938h, this.f25939i);
        }
    }

    private static class c extends Thread {

        /* renamed from: a, reason: collision with root package name */
        private final ReferenceQueue f25940a;

        /* renamed from: b, reason: collision with root package name */
        private final Handler f25941b;

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Exception f25942a;

            a(Exception exc) {
                this.f25942a = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(this.f25942a);
            }
        }

        c(ReferenceQueue referenceQueue, Handler handler) {
            this.f25940a = referenceQueue;
            this.f25941b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a.C0182a c0182a = (a.C0182a) this.f25940a.remove(1000L);
                    Message obtainMessage = this.f25941b.obtainMessage();
                    if (c0182a != null) {
                        obtainMessage.what = 3;
                        obtainMessage.obj = c0182a.f25828a;
                        this.f25941b.sendMessage(obtainMessage);
                    } else {
                        obtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e10) {
                    this.f25941b.post(new a(e10));
                    return;
                }
            }
        }
    }

    public interface d {
    }

    public enum e {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);


        /* renamed from: a, reason: collision with root package name */
        final int f25948a;

        e(int i10) {
            this.f25948a = i10;
        }
    }

    public enum f {
        LOW,
        NORMAL,
        HIGH
    }

    public interface g {

        /* renamed from: a, reason: collision with root package name */
        public static final g f25953a = new a();

        static class a implements g {
            a() {
            }

            @Override // com.squareup.picasso.p.g
            public r a(r rVar) {
                return rVar;
            }
        }

        r a(r rVar);
    }

    p(Context context, com.squareup.picasso.f fVar, u7.a aVar, d dVar, g gVar, List list, v vVar, Bitmap.Config config, boolean z10, boolean z11) {
        this.f25920d = context;
        this.f25921e = fVar;
        this.f25922f = aVar;
        this.f25917a = gVar;
        this.f25927k = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new u(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new com.squareup.picasso.d(context));
        arrayList.add(new k(context));
        arrayList.add(new com.squareup.picasso.e(context));
        arrayList.add(new com.squareup.picasso.b(context));
        arrayList.add(new com.squareup.picasso.g(context));
        arrayList.add(new n(fVar.f25863d, vVar));
        this.f25919c = Collections.unmodifiableList(arrayList);
        this.f25923g = vVar;
        this.f25924h = new WeakHashMap();
        this.f25925i = new WeakHashMap();
        this.f25928l = z10;
        this.f25929m = z11;
        ReferenceQueue referenceQueue = new ReferenceQueue();
        this.f25926j = referenceQueue;
        c cVar = new c(referenceQueue, f25915o);
        this.f25918b = cVar;
        cVar.start();
    }

    private void c(Bitmap bitmap, e eVar, com.squareup.picasso.a aVar, Exception exc) {
        String d10;
        String message;
        String str;
        if (aVar.l()) {
            return;
        }
        if (!aVar.m()) {
            this.f25924h.remove(aVar.k());
        }
        if (bitmap == null) {
            aVar.c(exc);
            if (!this.f25929m) {
                return;
            }
            d10 = aVar.f25817b.d();
            message = exc.getMessage();
            str = "errored";
        } else {
            if (eVar == null) {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
            aVar.b(bitmap, eVar);
            if (!this.f25929m) {
                return;
            }
            d10 = aVar.f25817b.d();
            message = "from " + eVar;
            str = "completed";
        }
        w.t("Main", str, d10, message);
    }

    public static p e() {
        if (f25916p == null) {
            synchronized (p.class) {
                try {
                    if (f25916p == null) {
                        Context context = PicassoProvider.f25815a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        f25916p = new b(context).a();
                    }
                } finally {
                }
            }
        }
        return f25916p;
    }

    void a(Object obj) {
        w.c();
        com.squareup.picasso.a aVar = (com.squareup.picasso.a) this.f25924h.remove(obj);
        if (aVar != null) {
            aVar.a();
            this.f25921e.c(aVar);
        }
        if (obj instanceof ImageView) {
            android.support.v4.media.session.b.a(this.f25925i.remove((ImageView) obj));
        }
    }

    void b(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a h10 = cVar.h();
        List i10 = cVar.i();
        boolean z10 = (i10 == null || i10.isEmpty()) ? false : true;
        if (h10 != null || z10) {
            Uri uri = cVar.j().f25959d;
            Exception k10 = cVar.k();
            Bitmap s10 = cVar.s();
            e o10 = cVar.o();
            if (h10 != null) {
                c(s10, o10, h10, k10);
            }
            if (z10) {
                int size = i10.size();
                for (int i11 = 0; i11 < size; i11++) {
                    c(s10, o10, (com.squareup.picasso.a) i10.get(i11), k10);
                }
            }
        }
    }

    void d(com.squareup.picasso.a aVar) {
        Object k10 = aVar.k();
        if (k10 != null && this.f25924h.get(k10) != aVar) {
            a(k10);
            this.f25924h.put(k10, aVar);
        }
        k(aVar);
    }

    List f() {
        return this.f25919c;
    }

    public s g(Uri uri) {
        return new s(this, uri, 0);
    }

    public s h(File file) {
        return file == null ? new s(this, null, 0) : g(Uri.fromFile(file));
    }

    Bitmap i(String str) {
        Bitmap bitmap = this.f25922f.get(str);
        v vVar = this.f25923g;
        if (bitmap != null) {
            vVar.d();
        } else {
            vVar.e();
        }
        return bitmap;
    }

    void j(com.squareup.picasso.a aVar) {
        Bitmap i10 = l.a(aVar.f25820e) ? i(aVar.d()) : null;
        if (i10 == null) {
            d(aVar);
            if (this.f25929m) {
                w.s("Main", "resumed", aVar.f25817b.d());
                return;
            }
            return;
        }
        e eVar = e.MEMORY;
        c(i10, eVar, aVar, null);
        if (this.f25929m) {
            w.t("Main", "completed", aVar.f25817b.d(), "from " + eVar);
        }
    }

    void k(com.squareup.picasso.a aVar) {
        this.f25921e.h(aVar);
    }

    r l(r rVar) {
        r a10 = this.f25917a.a(rVar);
        if (a10 != null) {
            return a10;
        }
        throw new IllegalStateException("Request transformer " + this.f25917a.getClass().getCanonicalName() + " returned null for " + rVar);
    }
}
