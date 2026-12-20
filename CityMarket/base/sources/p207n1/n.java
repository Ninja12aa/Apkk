package p207n1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiInstanceInvalidationClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ln1/n;", "", "Landroid/content/Context;", "context", "", Constants.NAME, "Landroid/content/Intent;", "serviceIntent", "Ln1/l;", "invalidationTracker", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Ln1/l;Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f33506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final l f33507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Executor f33508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f33510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public j f33511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final b f33512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f33513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p163k4.b f33514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final m f33515j;

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n1/n$a", "Ln1/l$c;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends l.c {
        public a(String[] strArr) {
            super(strArr);
        }

        @Override // n1.l.c
        public final void a(@NotNull Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            n nVar = n.this;
            if (nVar.f33513h.get()) {
                return;
            }
            try {
                j jVar = nVar.f33511f;
                if (jVar != null) {
                    int i10 = nVar.f33509d;
                    Object[] array = tables.toArray(new String[0]);
                    Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    jVar.A3(i10, (String[]) array);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n1/n$b", "Ln1/i$a;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b extends i.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f33517f = 0;

        public b() {
        }

        @Override // p207n1.i
        public final void l0(@NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            n nVar = n.this;
            nVar.f33508c.execute(new RunnableC2457z(9, nVar, tables));
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n1/n$c", "Landroid/content/ServiceConnection;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
            j c0424a;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            int i10 = j.a.f33476e;
            if (service == null) {
                c0424a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
                c0424a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof j)) ? new j.a.C0424a(service) : (j) iInterfaceQueryLocalInterface;
            }
            n nVar = n.this;
            nVar.f33511f = c0424a;
            nVar.f33508c.execute(nVar.f33514i);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            n nVar = n.this;
            nVar.f33508c.execute(nVar.f33515j);
            nVar.f33511f = null;
        }
    }

    public n(@NotNull Context context, @NotNull String name, @NotNull Intent serviceIntent, @NotNull l invalidationTracker, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f33506a = name;
        this.f33507b = invalidationTracker;
        this.f33508c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f33512g = new b();
        this.f33513h = new AtomicBoolean(false);
        c cVar = new c();
        this.f33514i = new p163k4.b(this, 5);
        this.f33515j = new m(this, 0);
        Object[] array = invalidationTracker.f33483d.keySet().toArray(new String[0]);
        Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        a aVar = new a((String[]) array);
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f33510e = aVar;
        applicationContext.bindService(serviceIntent, cVar, 1);
    }
}
