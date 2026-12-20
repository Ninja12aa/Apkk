package q1;

import java.util.List;

/* loaded from: classes.dex */
public class i implements m {

    /* renamed from: a, reason: collision with root package name */
    private final b f32847a;

    /* renamed from: b, reason: collision with root package name */
    private final b f32848b;

    public i(b bVar, b bVar2) {
        this.f32847a = bVar;
        this.f32848b = bVar2;
    }

    @Override // q1.m
    public n1.a a() {
        return new n1.n(this.f32847a.a(), this.f32848b.a());
    }

    @Override // q1.m
    public List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // q1.m
    public boolean c() {
        return this.f32847a.c() && this.f32848b.c();
    }
}
