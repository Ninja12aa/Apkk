package X9;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InAppMessageClickEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LX9/b;", "LX9/a;", "msg", "LX9/c;", "actn", "<init>", "(LX9/a;LX9/c;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C1278b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1277a f9637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f9638b;

    public C1278b(@NotNull C1277a msg, @NotNull c actn) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(actn, "actn");
        this.f9637a = msg;
        this.f9638b = actn;
    }
}
