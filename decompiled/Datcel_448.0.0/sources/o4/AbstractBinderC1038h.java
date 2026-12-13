package o4;

import V7.v;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: o4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1038h extends p4.d implements p4.i {

    /* renamed from: b, reason: collision with root package name */
    public final v f14645b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f14646c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1041k f14647d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBinderC1038h(C1041k c1041k, v vVar, TaskCompletionSource taskCompletionSource) {
        super(0);
        this.f14647d = c1041k;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.f14645b = vVar;
        this.f14646c = taskCompletionSource;
    }

    @Override // p4.i
    public void a(Bundle bundle) {
        this.f14647d.f14652a.c(this.f14646c);
        this.f14645b.d("onRequestInfo", new Object[0]);
    }

    @Override // p4.i
    public void f(Bundle bundle) {
        this.f14647d.f14652a.c(this.f14646c);
        this.f14645b.d("onCompleteUpdate", new Object[0]);
    }
}
