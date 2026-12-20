package p136i9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IModelChangedHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Li9/h;", "", "Li9/g;", "model", "", "path", "property", "oldValue", "newValue", "<init>", "(Li9/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f28815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f28816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f28817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Object f28818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Object f28819e;

    public h(@NotNull g model, @NotNull String path, @NotNull String property, @Nullable Object obj, @Nullable Object obj2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(property, "property");
        this.f28815a = model;
        this.f28816b = path;
        this.f28817c = property;
        this.f28818d = obj;
        this.f28819e = obj2;
    }
}
