package i7;

import android.content.Intent;

/* renamed from: i7.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0827j implements InterfaceC0828k {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f12629a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugins.firebase.messaging.a f12631c;

    public C0827j(io.flutter.plugins.firebase.messaging.a aVar, Intent intent, int i9) {
        this.f12631c = aVar;
        this.f12629a = intent;
        this.f12630b = i9;
    }

    @Override // i7.InterfaceC0828k
    public final void a() {
        this.f12631c.stopSelf(this.f12630b);
    }

    @Override // i7.InterfaceC0828k
    public final Intent getIntent() {
        return this.f12629a;
    }
}
