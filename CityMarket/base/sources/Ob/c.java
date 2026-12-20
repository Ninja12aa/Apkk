package Ob;

import Sb.m;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.i;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomEventController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LOb/c;", "LNb/b;", "LPb/b;", "identityModelStore", "Lt9/b;", "configModelStore", "LN9/a;", CrashHianalyticsData.TIME, "LE9/c;", "opRepo", "<init>", "(LPb/b;Lt9/b;LN9/a;LE9/c;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements Nb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Pb.b f5547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f5548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final N9.a f5549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final E9.c f5550d;

    public c(@NotNull Pb.b identityModelStore, @NotNull p311t9.b configModelStore, @NotNull N9.a time, @NotNull E9.c opRepo) {
        Intrinsics.checkNotNullParameter(identityModelStore, "identityModelStore");
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(opRepo, "opRepo");
        this.f5547a = identityModelStore;
        this.f5548b = configModelStore;
        this.f5549c = time;
        this.f5550d = opRepo;
    }

    @Override // Nb.b
    public final void a(@NotNull String name, @Nullable Map<String, ? extends Object> map) {
        String string;
        Intrinsics.checkNotNullParameter(name, "name");
        String appId = this.f5548b.f().getAppId();
        Pb.b bVar = this.f5547a;
        String onesignalId = bVar.f().getOnesignalId();
        String externalId = bVar.f().getExternalId();
        long jB = this.f5549c.b();
        if (map != null) {
            i.f16544a.getClass();
            string = i.d(map).toString();
        } else {
            string = null;
        }
        this.f5550d.b(new m(appId, onesignalId, externalId, jB, name, string), false);
    }
}
