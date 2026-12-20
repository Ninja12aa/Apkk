package p296sa;

import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LocationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.location.internal.LocationManager", f = "LocationManager.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "startGetLocation")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f35866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35867c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f35866b = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35865a = obj;
        this.f35867c |= Integer.MIN_VALUE;
        return a.e(this.f35866b, this);
    }
}
