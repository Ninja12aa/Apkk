package p243p5;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.io.PrintWriter;
import java.util.Set;
import p227o5.C3127d;
import p259q5.C3188d0;
import p275r5.AbstractC3234c;
import p275r5.C3236e;
import p275r5.C3247p;
import p275r5.InterfaceC3242k;
import p5.a.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0435a f34404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f34405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34406c;

    /* JADX INFO: renamed from: p5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static abstract class AbstractC0435a<T extends f, O> extends e<T, O> {
        @NonNull
        public f a(@NonNull Context context, @NonNull Looper looper, @NonNull C3236e c3236e, @NonNull Object obj, @NonNull h.b bVar, @NonNull h.c cVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        @NonNull
        @Deprecated
        public T b(@NonNull Context context, @NonNull Looper looper, @NonNull C3236e c3236e, @NonNull O o10, @NonNull h.b bVar, @NonNull h.c cVar) {
            return (T) a(context, looper, c3236e, o10, bVar, cVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface b {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public static final c f34407a = new c(null);

        /* JADX INFO: renamed from: p5.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public interface InterfaceC0436a extends d {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public interface b extends d {
            GoogleSignInAccount a();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public static final class c implements d {
            private c() {
                throw null;
            }

            public /* synthetic */ c(byte[] bArr) {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface f extends b {
        void a(@NonNull C3188d0 c3188d0);

        @NonNull
        Set<Scope> b();

        void d(@NonNull String str);

        void disconnect();

        void g(@NonNull String str, @NonNull PrintWriter printWriter);

        @NonNull
        String h();

        boolean isConnected();

        boolean isConnecting();

        void j(@NonNull AbstractC3234c.InterfaceC0450c interfaceC0450c);

        boolean k();

        int l();

        @NonNull
        C3127d[] m();

        String n();

        void o(InterfaceC3242k interfaceC3242k, Set<Scope> set);

        @NonNull
        Intent p();

        boolean q();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(@NonNull String str, @NonNull AbstractC0435a<C, O> abstractC0435a, @NonNull g<C> gVar) {
        C3247p.i(abstractC0435a, "Cannot construct an Api with a null ClientBuilder");
        C3247p.i(gVar, "Cannot construct an Api with a null ClientKey");
        this.f34406c = str;
        this.f34404a = abstractC0435a;
        this.f34405b = gVar;
    }
}
