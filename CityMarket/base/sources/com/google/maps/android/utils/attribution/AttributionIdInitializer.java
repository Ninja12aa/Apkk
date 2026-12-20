package com.google.maps.android.utils.attribution;

import A5.c;
import O5.q;
import P5.u;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p335v1.b;

/* JADX INFO: compiled from: AttributionIdInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/google/maps/android/utils/attribution/AttributionIdInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttributionIdInitializer implements b<Unit> {
    @Override // p335v1.b
    @NotNull
    public final List<Class<? extends b<?>>> a() {
        return EmptyList.f31207a;
    }

    @Override // p335v1.b
    public final Unit b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            q qVar = new q(context, "gmp_git_androidmapsutils_v4.1.0");
            if (u.f5917b != null) {
                u.f5917b.G2(c.U3(qVar.f5503a), qVar.f5504b);
            } else {
                u.f5918c.add(qVar);
            }
        } catch (RemoteException e10) {
            Log.e("e", "Failed to add internal usage attribution id.", e10);
        }
        return Unit.f31176a;
    }
}
