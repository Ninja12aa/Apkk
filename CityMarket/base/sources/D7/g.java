package D7;

import P0.InterfaceC0992l;
import android.content.Context;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.D;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p316te.C3279g;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LD7/g;", "", "Landroid/content/Context;", "context", "", Constants.NAME, "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f1173d = {new D(g.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ThreadLocal<Boolean> f1175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC0992l<T0.f> f1176c;

    public g(@NotNull Context context, @NotNull String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1174a = name;
        this.f1175b = new ThreadLocal<>();
        int i10 = 0;
        this.f1176c = B8.h.s(name, new Q0.b(new a(this, i10)), new b(this, i10), 8).a(context, f1173d[0]);
    }

    @NotNull
    public final void a(@NotNull Function1 transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
    }

    public final Object b(@NotNull T0.f.a key, Long l9) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C3279g.g(EmptyCoroutineContext.f31215a, new e(this, key, l9, null));
    }
}
