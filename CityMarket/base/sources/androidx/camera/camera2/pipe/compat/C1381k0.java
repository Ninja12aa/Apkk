package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2DeviceCache", f = "Camera2DeviceCache.kt", l = {130}, m = "getOrInitializeDeviceSetupCompat-0r8Bogc", v = 1)
public final class C1381k0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p316te.M f12962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1389o0 f12964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1381k0(C1389o0 c1389o0, p045cd.b<? super C1381k0> bVar) {
        super(bVar);
        this.f12964d = c1389o0;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12963c = obj;
        this.f12965e |= Integer.MIN_VALUE;
        return this.f12964d.b(null, this);
    }
}
