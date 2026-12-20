package R9;

import Fa.j;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OneSignalCrashUploaderWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper", f = "OneSignalCrashUploaderWrapper.kt", l = {AbstractActivityC2525f2.f24701q}, m = "runUploadPass")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f6520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f6521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f6522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f6523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, p045cd.b<? super g> bVar) {
        super(bVar);
        this.f6523d = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6522c = obj;
        this.f6524e |= Integer.MIN_VALUE;
        return f.b(this.f6523d, this);
    }
}
