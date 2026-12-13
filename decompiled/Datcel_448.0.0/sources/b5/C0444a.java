package b5;

import java.util.Iterator;

/* renamed from: b5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0444a implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f9423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0445b f9424b;

    public C0444a(C0445b c0445b, Iterator it) {
        this.f9424b = c0445b;
        this.f9423a = it;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d5.e(this, 2);
    }
}
