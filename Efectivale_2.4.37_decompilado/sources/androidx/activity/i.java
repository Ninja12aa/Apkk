package androidx.activity;

import g5.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f534a;

    /* renamed from: b, reason: collision with root package name */
    private final Function0 f535b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f536c;

    /* renamed from: d, reason: collision with root package name */
    private int f537d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f538e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f539f;

    /* renamed from: g, reason: collision with root package name */
    private final List f540g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f541h;

    public i(Executor executor, Function0 function0) {
        s5.h.f(executor, "executor");
        s5.h.f(function0, "reportFullyDrawn");
        this.f534a = executor;
        this.f535b = function0;
        this.f536c = new Object();
        this.f540g = new ArrayList();
        this.f541h = new Runnable() { // from class: androidx.activity.h
            @Override // java.lang.Runnable
            public final void run() {
                i.d(i.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(i iVar) {
        s5.h.f(iVar, "this$0");
        synchronized (iVar.f536c) {
            try {
                iVar.f538e = false;
                if (iVar.f537d == 0 && !iVar.f539f) {
                    iVar.f535b.invoke();
                    iVar.b();
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f536c) {
            try {
                this.f539f = true;
                Iterator it = this.f540g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f540g.clear();
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z6;
        synchronized (this.f536c) {
            z6 = this.f539f;
        }
        return z6;
    }
}
