package p327u9;

import M9.b;
import com.onesignal.features.FeatureFlag;
import com.onesignal.user.internal.jwt.JwtRequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.e;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p311t9.a;

/* JADX INFO: compiled from: IdentityVerificationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lu9/d;", "LM9/b;", "Li9/e;", "Lt9/a;", "Lz9/b;", "featureManager", "Lt9/b;", "configModelStore", "<init>", "(Lz9/b;Lt9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements b, e<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p406z9.b f36555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f36556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f36557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public F9.b.h f36558d;

    public d(@NotNull p406z9.b featureManager, @NotNull p311t9.b configModelStore) {
        Intrinsics.checkNotNullParameter(featureManager, "featureManager");
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        this.f36555a = featureManager;
        this.f36556b = configModelStore;
        this.f36557c = new Object();
    }

    @Override // p136i9.e
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public final boolean b() {
        return this.f36556b.f().getUseIdentityVerification$com_onesignal_core() == JwtRequirement.REQUIRED;
    }

    public final boolean c() {
        return this.f36555a.b(FeatureFlag.SDK_IDENTITY_VERIFICATION) || b();
    }

    @Override // p136i9.e
    public final void j(g gVar, String tag) {
        F9.b.h hVar;
        a model = (a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "HYDRATE")) {
            synchronized (this.f36557c) {
                hVar = this.f36558d;
            }
            if (hVar != null) {
                hVar.invoke(Boolean.valueOf(model.getUseIdentityVerification$com_onesignal_core() == JwtRequirement.REQUIRED));
            }
        }
    }

    @Override // M9.b
    public final void start() {
        this.f36556b.q(this);
    }
}
