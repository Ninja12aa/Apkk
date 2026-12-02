package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ListenerHolder {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f7107a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f7108b;

    /* renamed from: c, reason: collision with root package name */
    private volatile a f7109c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface Notifier<L> {
        void a(Object obj);

        void b();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f7110a;

        /* renamed from: b, reason: collision with root package name */
        private final String f7111b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Object obj, String str) {
            this.f7110a = obj;
            this.f7111b = str;
        }

        public String a() {
            return this.f7111b + "@" + System.identityHashCode(this.f7110a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f7110a == aVar.f7110a && this.f7111b.equals(aVar.f7111b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f7110a) * 31) + this.f7111b.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ListenerHolder(Looper looper, Object obj, String str) {
        this.f7107a = new b2.a(looper);
        this.f7108b = t1.e.n(obj, "Listener must not be null");
        this.f7109c = new a(obj, t1.e.g(str));
    }

    public void a() {
        this.f7108b = null;
        this.f7109c = null;
    }

    public a b() {
        return this.f7109c;
    }

    public void c(final Notifier notifier) {
        t1.e.n(notifier, "Notifier must not be null");
        this.f7107a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.o0
            @Override // java.lang.Runnable
            public final void run() {
                ListenerHolder.this.d(notifier);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(Notifier notifier) {
        Object obj = this.f7108b;
        if (obj == null) {
            notifier.b();
            return;
        }
        try {
            notifier.a(obj);
        } catch (RuntimeException e6) {
            notifier.b();
            throw e6;
        }
    }
}
