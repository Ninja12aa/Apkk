package E;

import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSurfaceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"LE/s;", "", "<init>", "()V", "c", "b", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0577s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f1443d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final p300se.c f1444e = p300se.b.b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f1445a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f1446b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f1447c = new LinkedHashSet();

    /* JADX INFO: renamed from: E.s$a */
    /* JADX INFO: compiled from: CameraSurfaceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LE/s$a;", "", "<init>", "()V", "", "DEBUG", "Z", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: E.s$b */
    /* JADX INFO: compiled from: CameraSurfaceManager.kt */
    public interface b {
        void a(@NotNull Surface surface);

        void b(@NotNull Surface surface);
    }

    /* JADX INFO: renamed from: E.s$c */
    /* JADX INFO: compiled from: CameraSurfaceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LE/s$c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/view/Surface;", "surface", "<init>", "(LE/s;Landroid/view/Surface;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Surface f1448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final p300se.a f1450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0577s f1451d;

        public c(@NotNull C0577s c0577s, Surface surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            this.f1451d = c0577s;
            this.f1448a = surface;
            C0577s.f1443d.getClass();
            this.f1449b = C0577s.f1444e.b();
            this.f1450c = p300se.b.a(false);
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            Surface surface;
            List listI0;
            if (this.f1450c.a()) {
                C0577s c0577s = this.f1451d;
                c0577s.getClass();
                Intrinsics.checkNotNullParameter(this, "surfaceToken");
                synchronized (c0577s.f1445a) {
                    try {
                        surface = this.f1448a;
                        Integer num = (Integer) c0577s.f1446b.get(surface);
                        if (num == null) {
                            throw new IllegalStateException(("Surface " + surface + " (" + this + ") has no use count").toString());
                        }
                        int iIntValue = num.intValue() - 1;
                        c0577s.f1446b.put(surface, Integer.valueOf(iIntValue));
                        if (iIntValue == 0) {
                            listI0 = CollectionsKt.i0(c0577s.f1447c);
                            c0577s.f1446b.remove(surface);
                        } else {
                            listI0 = null;
                        }
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (listI0 != null) {
                    Iterator it = listI0.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).b(surface);
                    }
                }
            }
        }

        @NotNull
        public final String toString() {
            return "SurfaceToken-" + this.f1449b;
        }
    }

    @NotNull
    public final c a(@NotNull Surface surface) {
        c cVar;
        List listI0;
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (!surface.isValid()) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "registerSurface: Surface " + surface + " isn't valid!");
            }
        }
        synchronized (this.f1445a) {
            try {
                cVar = new c(this, surface);
                Integer num = (Integer) this.f1446b.get(surface);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                this.f1446b.put(surface, Integer.valueOf(iIntValue));
                listI0 = iIntValue == 1 ? CollectionsKt.i0(this.f1447c) : null;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listI0 != null) {
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(surface);
            }
        }
        return cVar;
    }
}
