package p075eb;

import Ya.d;
import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {177, 194, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 211}, m = "processHandlerResponse")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f26871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f26872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f26874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26875e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, b<? super e> bVar) {
        super(bVar);
        this.f26874d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26873c = obj;
        this.f26875e |= Integer.MIN_VALUE;
        return this.f26874d.e(null, false, null, this);
    }
}
