package u3;

import com.google.firebase.crashlytics.internal.settings.model.Settings;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements Settings {

    /* renamed from: a, reason: collision with root package name */
    public final a f15273a;

    /* renamed from: b, reason: collision with root package name */
    public final c f15274b;

    /* renamed from: c, reason: collision with root package name */
    public final b f15275c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15276d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15277e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15278f;

    public d(long j6, a aVar, c cVar, b bVar, int i6, int i7) {
        this.f15276d = j6;
        this.f15273a = aVar;
        this.f15274b = cVar;
        this.f15275c = bVar;
        this.f15277e = i6;
        this.f15278f = i7;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.model.Settings
    public b a() {
        return this.f15275c;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.model.Settings
    public c b() {
        return this.f15274b;
    }

    public a c() {
        return this.f15273a;
    }

    public long d() {
        return this.f15276d;
    }

    public boolean e(long j6) {
        if (this.f15276d < j6) {
            return true;
        }
        return false;
    }
}
