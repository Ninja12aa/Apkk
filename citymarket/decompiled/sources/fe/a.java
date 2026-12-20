package fe;

/* loaded from: classes3.dex */
class a implements z {

    /* renamed from: a, reason: collision with root package name */
    private final z f27985a;

    public a(z zVar) {
        this.f27985a = zVar;
    }

    private g0 b(Class cls) {
        g0 a10 = this.f27985a.a(cls);
        if (a10 == null) {
            return null;
        }
        return new b(a10, cls);
    }

    @Override // fe.z
    public g0 a(Class cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != Character.TYPE && componentType != Character.class) {
            return componentType == String.class ? new d0() : b(componentType);
        }
        return new i(componentType);
    }
}
