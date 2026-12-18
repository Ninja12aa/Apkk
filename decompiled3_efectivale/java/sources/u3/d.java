package u3;

import com.google.firebase.crashlytics.internal.settings.model.Settings;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class d implements Settings {

    /* renamed from: a, reason: collision with root package name */
    public final a f15261a;

    /* renamed from: b, reason: collision with root package name */
    public final c f15262b;

    /* renamed from: c, reason: collision with root package name */
    public final b f15263c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15264d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15265e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15266f;

    public d(long j6, a aVar, c cVar, b bVar, int i6, int i7) {
        this.f15264d = j6;
        this.f15261a = aVar;
        this.f15262b = cVar;
        this.f15263c = bVar;
        this.f15265e = i6;
        this.f15266f = i7;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.model.Settings
    public b a() {
        return this.f15263c;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.model.Settings
    public c b() {
        return this.f15262b;
    }

    public a c() {
        return this.f15261a;
    }

    public long d() {
        return this.f15264d;
    }

    public boolean e(long j6) {
        if (this.f15264d < j6) {
            return true;
        }
        return false;
    }
}
