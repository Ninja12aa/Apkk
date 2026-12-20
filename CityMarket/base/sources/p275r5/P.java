package p275r5;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Objects;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class P extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f35500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c f35501f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(AbstractC3234c abstractC3234c, int i10, Bundle bundle) {
        super(abstractC3234c, Boolean.TRUE);
        Objects.requireNonNull(abstractC3234c);
        this.f35501f = abstractC3234c;
        this.f35499d = i10;
        this.f35500e = bundle;
    }

    @Override // p275r5.a0
    public final /* synthetic */ void a(Object obj) {
        AbstractC3234c abstractC3234c = this.f35501f;
        int i10 = this.f35499d;
        if (i10 != 0) {
            abstractC3234c.F(1, null);
            Bundle bundle = this.f35500e;
            c(new C3125b(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (b()) {
                return;
            }
            abstractC3234c.F(1, null);
            c(new C3125b(8, null));
        }
    }

    public abstract boolean b();

    public abstract void c(C3125b c3125b);
}
