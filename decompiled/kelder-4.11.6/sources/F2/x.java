package F2;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f1625a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1626b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0129e f1627c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1628d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f1629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0129e f1630f;

    public x(AbstractC0129e abstractC0129e, int i5, Bundle bundle) {
        Objects.requireNonNull(abstractC0129e);
        this.f1630f = abstractC0129e;
        Boolean bool = Boolean.TRUE;
        this.f1627c = abstractC0129e;
        this.f1625a = bool;
        this.f1626b = false;
        this.f1628d = i5;
        this.f1629e = bundle;
    }

    public abstract boolean a();

    public abstract void b(C2.b bVar);
}
