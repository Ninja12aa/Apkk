package p025b9;

import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p316te.C;

/* JADX INFO: compiled from: Continue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"Lb9/a;", "Lcd/b;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements b<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f16363a;

    public a(C c10) {
        this.f16363a = c10;
    }

    @Override // p045cd.b
    @NotNull
    /* JADX INFO: renamed from: getContext */
    public final CoroutineContext getF36282c() {
        return this.f16363a;
    }

    @Override // p045cd.b
    public final void resumeWith(@NotNull Object obj) {
    }
}
