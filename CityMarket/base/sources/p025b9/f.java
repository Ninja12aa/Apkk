package p025b9;

import Ha.i;
import W9.d;
import android.content.Context;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OneSignal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/f;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f16367a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final SynchronizedLazyImpl f16368b = m.b(a.f16369a);

    /* JADX INFO: compiled from: OneSignal.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqa/f;", "invoke", "()Lqa/f;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function0<p264qa.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16369a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p264qa.f invoke() {
            return new p264qa.f();
        }
    }

    private f() {
    }

    @NotNull
    public static final d a() {
        f16367a.getClass();
        return c().m();
    }

    @NotNull
    public static final i b() {
        f16367a.getClass();
        return c().n();
    }

    public static c c() {
        return (c) f16368b.getValue();
    }

    @NotNull
    public static p168k9.a d() {
        c cVarC = c();
        Intrinsics.d(cVarC, "null cannot be cast to non-null type com.onesignal.common.services.IServiceProvider");
        return (p168k9.a) cVarC;
    }

    @NotNull
    public static final Hb.a e() {
        f16367a.getClass();
        return c().l();
    }

    @Nullable
    public static final Object f(@NotNull Context context, @NotNull c cVar) {
        f16367a.getClass();
        return c().i(context, cVar);
    }
}
