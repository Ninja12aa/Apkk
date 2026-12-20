package p293s7;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p155jc.h;
import p261q7.q;
import p372x7.e;

/* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p293s7.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f35821c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N7.a<p293s7.a> f35822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<p293s7.a> f35823b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    public static final class b implements g {
        private b() {
        }

        @Override // p293s7.g
        public final File a() {
            return null;
        }

        @Override // p293s7.g
        public final File b() {
            return null;
        }

        @Override // p293s7.g
        public final File c() {
            return null;
        }

        @Override // p293s7.g
        public final CrashlyticsReport.a d() {
            return null;
        }

        @Override // p293s7.g
        public final File e() {
            return null;
        }

        @Override // p293s7.g
        public final File f() {
            return null;
        }

        @Override // p293s7.g
        public final File g() {
            return null;
        }
    }

    public c(N7.a<p293s7.a> aVar) {
        this.f35822a = aVar;
        ((q) aVar).c(new h(this, 7));
    }

    @Override // p293s7.a
    @NonNull
    public final g getSessionFileProvider(@NonNull String str) {
        p293s7.a aVar = this.f35823b.get();
        return aVar == null ? f35821c : aVar.getSessionFileProvider(str);
    }

    @Override // p293s7.a
    public final boolean hasCrashDataForCurrentSession() {
        p293s7.a aVar = this.f35823b.get();
        return aVar != null && aVar.hasCrashDataForCurrentSession();
    }

    @Override // p293s7.a
    public final boolean hasCrashDataForSession(@NonNull String str) {
        p293s7.a aVar = this.f35823b.get();
        return aVar != null && aVar.hasCrashDataForSession(str);
    }

    @Override // p293s7.a
    public final void prepareNativeSession(@NonNull final String str, @NonNull String str2, final long j10, @NonNull e eVar) {
        f.f35828b.f("Deferring native open session: " + str);
        final p372x7.a aVar = (p372x7.a) eVar;
        ((q) this.f35822a).c(new N7.a.InterfaceC0071a() { // from class: s7.b
            @Override // N7.a.InterfaceC0071a
            public final void a(N7.b bVar) {
                c.b bVar2 = c.f35821c;
                ((a) bVar.get()).prepareNativeSession(str, "Crashlytics Android SDK/21.0.1", j10, aVar);
            }
        });
    }
}
