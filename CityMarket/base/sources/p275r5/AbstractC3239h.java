package p275r5;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p227o5.C3128e;
import p243p5.a;
import p243p5.h;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;

/* JADX INFO: renamed from: r5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3239h<T extends IInterface> extends AbstractC3234c<T> implements a.f, H {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Set f35593E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Account f35594F;

    public AbstractC3239h(@NonNull Context context, @NonNull Handler handler, int i10, @NonNull C3236e c3236e) {
        super(context, handler, AbstractC3240i.a(context), C3128e.f33900e, i10, null, null);
        C3247p.h(c3236e);
        this.f35594F = c3236e.f35553a;
        Set set = c3236e.f35555c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f35593E = set;
    }

    public AbstractC3239h(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull C3236e c3236e) {
        this(context, looper, AbstractC3240i.a(context), C3128e.f33900e, i10, c3236e, null, null);
    }

    @Deprecated
    public AbstractC3239h(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull C3236e c3236e, @NonNull h.b bVar, @NonNull h.c cVar) {
        this(context, looper, i10, c3236e, (InterfaceC3189e) bVar, (InterfaceC3207n) cVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC3239h(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull C3236e c3236e, @NonNull InterfaceC3189e interfaceC3189e, @NonNull InterfaceC3207n interfaceC3207n) {
        m0 m0VarA = AbstractC3240i.a(context);
        C3128e c3128e = C3128e.f33900e;
        C3247p.h(interfaceC3189e);
        C3247p.h(interfaceC3207n);
        this(context, looper, m0VarA, c3128e, i10, c3236e, interfaceC3189e, interfaceC3207n);
    }

    public AbstractC3239h(@NonNull Context context, @NonNull Looper looper, @NonNull AbstractC3240i abstractC3240i, @NonNull C3128e c3128e, int i10, @NonNull C3236e c3236e, InterfaceC3189e interfaceC3189e, InterfaceC3207n interfaceC3207n) {
        super(context, looper, abstractC3240i, c3128e, i10, interfaceC3189e == null ? null : new F(interfaceC3189e), interfaceC3207n == null ? null : new G(interfaceC3207n), c3236e.f35558f);
        this.f35594F = c3236e.f35553a;
        Set set = c3236e.f35555c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f35593E = set;
    }

    @Override // p5.a.f
    @NonNull
    public final Set<Scope> b() {
        return q() ? this.f35593E : Collections.emptySet();
    }

    @Override // p275r5.AbstractC3234c
    public final Account t() {
        return this.f35594F;
    }

    @Override // p275r5.AbstractC3234c
    public final Executor v() {
        return null;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final Set<Scope> x() {
        return this.f35593E;
    }
}
