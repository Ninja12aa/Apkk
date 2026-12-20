package p259q5;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p275r5.C3247p;

/* JADX INFO: renamed from: q5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3201k<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f35129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile a f35130b;

    /* JADX INFO: renamed from: q5.k$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f35131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f35132b;

        public a(L l9, String str) {
            this.f35131a = l9;
            this.f35132b = str;
        }

        @NonNull
        public final String a() {
            int iIdentityHashCode = System.identityHashCode(this.f35131a);
            String str = this.f35132b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
            sb2.append(str);
            sb2.append("@");
            sb2.append(iIdentityHashCode);
            return sb2.toString();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f35131a == aVar.f35131a && this.f35132b.equals(aVar.f35132b);
        }

        public final int hashCode() {
            return this.f35132b.hashCode() + (System.identityHashCode(this.f35131a) * 31);
        }
    }

    /* JADX INFO: renamed from: q5.k$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface b<L> {
        void a(@NonNull L l9);
    }

    public C3201k(@NonNull Looper looper, @NonNull L l9, @NonNull String str) {
        this.f35129a = new p386y5.a(looper);
        C3247p.i(l9, "Listener must not be null");
        C3247p.e(str);
        this.f35130b = new a(l9, str);
    }

    public C3201k(@NonNull Executor executor, @NonNull L l9, @NonNull String str) {
        C3247p.i(executor, "Executor must not be null");
        this.f35129a = executor;
        C3247p.i(l9, "Listener must not be null");
        C3247p.e(str);
        this.f35130b = new a(l9, str);
    }

    public final void a(@NonNull final b<? super L> bVar) {
        this.f35129a.execute(new Runnable() { // from class: q5.o0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                C3201k c3201k = this.f35150a;
                C3201k.b bVar2 = bVar;
                C3201k.a aVar = c3201k.f35130b;
                if (aVar == null) {
                    bVar2.getClass();
                    return;
                }
                try {
                    bVar2.a(aVar.f35131a);
                } catch (RuntimeException e10) {
                    bVar2.getClass();
                    throw e10;
                }
            }
        });
    }
}
