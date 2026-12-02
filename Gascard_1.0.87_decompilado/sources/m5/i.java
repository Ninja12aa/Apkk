package m5;

import android.content.Intent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f11785a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11786b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugins.firebase.messaging.a f11787c;

    public i(io.flutter.plugins.firebase.messaging.a aVar, Intent intent, int i6) {
        this.f11787c = aVar;
        this.f11785a = intent;
        this.f11786b = i6;
    }

    @Override // m5.j
    public final void a() {
        this.f11787c.stopSelf(this.f11786b);
    }

    @Override // m5.j
    public final Intent getIntent() {
        return this.f11785a;
    }
}
