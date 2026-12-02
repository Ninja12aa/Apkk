package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.l;
import b4.h;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.f;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.d;
import com.google.firebase.components.n;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements HeartBeatController, HeartBeatInfo {

    /* renamed from: f, reason: collision with root package name */
    private static final ThreadFactory f10900f = new ThreadFactory() { // from class: b4.c
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return com.google.firebase.heartbeatinfo.a.f(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final Provider f10901a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f10902b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f10903c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f10904d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f10905e;

    private a(final Context context, final String str, Set set, Provider provider) {
        this(new Provider() { // from class: b4.d
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return com.google.firebase.heartbeatinfo.a.d(context, str);
            }
        }, set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f10900f), provider, context);
    }

    public static /* synthetic */ String c(a aVar) {
        String byteArrayOutputStream;
        synchronized (aVar) {
            try {
                b bVar = (b) aVar.f10901a.get();
                List c7 = bVar.c();
                bVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i6 = 0; i6 < c7.size(); i6++) {
                    h hVar = (h) c7.get(i6);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", hVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) hVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return byteArrayOutputStream;
    }

    public static /* synthetic */ b d(Context context, String str) {
        return new b(context, str);
    }

    public static /* synthetic */ a e(ComponentContainer componentContainer) {
        return new a((Context) componentContainer.a(Context.class), ((FirebaseApp) componentContainer.a(FirebaseApp.class)).n(), componentContainer.d(HeartBeatConsumer.class), componentContainer.b(UserAgentPublisher.class));
    }

    public static /* synthetic */ Thread f(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    public static /* synthetic */ Void g(a aVar) {
        synchronized (aVar) {
            ((b) aVar.f10901a.get()).k(System.currentTimeMillis(), ((UserAgentPublisher) aVar.f10903c.get()).a());
        }
        return null;
    }

    public static d h() {
        return d.d(a.class, HeartBeatController.class, HeartBeatInfo.class).b(n.j(Context.class)).b(n.j(FirebaseApp.class)).b(n.l(HeartBeatConsumer.class)).b(n.k(UserAgentPublisher.class)).f(new ComponentFactory() { // from class: b4.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object a(ComponentContainer componentContainer) {
                return com.google.firebase.heartbeatinfo.a.e(componentContainer);
            }
        }).d();
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatController
    public c a() {
        if (!l.a(this.f10902b)) {
            return f.e("");
        }
        return f.c(this.f10905e, new Callable() { // from class: b4.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.firebase.heartbeatinfo.a.c(com.google.firebase.heartbeatinfo.a.this);
            }
        });
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public synchronized HeartBeatInfo.a b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        b bVar = (b) this.f10901a.get();
        if (bVar.i(currentTimeMillis)) {
            bVar.g();
            return HeartBeatInfo.a.GLOBAL;
        }
        return HeartBeatInfo.a.NONE;
    }

    public c i() {
        if (this.f10904d.size() <= 0) {
            return f.e(null);
        }
        if (!l.a(this.f10902b)) {
            return f.e(null);
        }
        return f.c(this.f10905e, new Callable() { // from class: b4.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.firebase.heartbeatinfo.a.g(com.google.firebase.heartbeatinfo.a.this);
            }
        });
    }

    a(Provider provider, Set set, Executor executor, Provider provider2, Context context) {
        this.f10901a = provider;
        this.f10904d = set;
        this.f10905e = executor;
        this.f10903c = provider2;
        this.f10902b = context;
    }
}
