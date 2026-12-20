package p316te;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p395ye.C;

/* JADX INFO: renamed from: te.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3317z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f36372a = new C("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C f36373b = new C("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C f36374c = new C("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C f36375d = new C("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C f36376e = new C("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final C3272c0 f36377f = new C3272c0(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final C3272c0 f36378g = new C3272c0(true);

    @Nullable
    public static final Object a(@Nullable Object obj) {
        InterfaceC3292m0 interfaceC3292m0;
        C3294n0 c3294n0 = obj instanceof C3294n0 ? (C3294n0) obj : null;
        return (c3294n0 == null || (interfaceC3292m0 = c3294n0.f36332a) == null) ? obj : interfaceC3292m0;
    }
}
