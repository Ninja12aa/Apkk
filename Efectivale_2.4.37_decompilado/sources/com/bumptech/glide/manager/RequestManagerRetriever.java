package com.bumptech.glide.manager;

import a1.k;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.q;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.y;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* renamed from: f, reason: collision with root package name */
    private static final RequestManagerFactory f6638f = new a();

    /* renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.j f6639a;

    /* renamed from: b, reason: collision with root package name */
    private final RequestManagerFactory f6640b;

    /* renamed from: c, reason: collision with root package name */
    private final k.a f6641c = new k.a();

    /* renamed from: d, reason: collision with root package name */
    private final FrameWaiter f6642d;

    /* renamed from: e, reason: collision with root package name */
    private final g f6643e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface RequestManagerFactory {
        com.bumptech.glide.j a(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements RequestManagerFactory {
        a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory
        public com.bumptech.glide.j a(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
            return new com.bumptech.glide.j(glide, lifecycle, requestManagerTreeNode, context);
        }
    }

    public RequestManagerRetriever(RequestManagerFactory requestManagerFactory) {
        requestManagerFactory = requestManagerFactory == null ? f6638f : requestManagerFactory;
        this.f6640b = requestManagerFactory;
        this.f6643e = new g(requestManagerFactory);
        this.f6642d = b();
    }

    private static void a(Activity activity) {
        if (!activity.isDestroyed()) {
        } else {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static FrameWaiter b() {
        if (y.f6575f && y.f6574e) {
            return new f();
        }
        return new d();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private com.bumptech.glide.j f(Context context) {
        if (this.f6639a == null) {
            synchronized (this) {
                try {
                    if (this.f6639a == null) {
                        this.f6639a = this.f6640b.a(Glide.c(context.getApplicationContext()), new com.bumptech.glide.manager.a(), new e(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f6639a;
    }

    private static boolean g(Context context) {
        Activity c7 = c(context);
        if (c7 != null && c7.isFinishing()) {
            return false;
        }
        return true;
    }

    public com.bumptech.glide.j d(Context context) {
        if (context != null) {
            if (k.r() && !(context instanceof Application)) {
                if (context instanceof q) {
                    return e((q) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return d(contextWrapper.getBaseContext());
                    }
                }
            }
            return f(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public com.bumptech.glide.j e(q qVar) {
        if (k.q()) {
            return d(qVar.getApplicationContext());
        }
        a(qVar);
        this.f6642d.a(qVar);
        boolean g6 = g(qVar);
        return this.f6643e.b(qVar, Glide.c(qVar.getApplicationContext()), qVar.getLifecycle(), qVar.getSupportFragmentManager(), g6);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }
}
