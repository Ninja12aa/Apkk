package zb;

/* loaded from: classes3.dex */
final class j implements he.f {

    /* renamed from: a, reason: collision with root package name */
    private static final j f37021a = new j();

    private j() {
    }

    public static he.f b() {
        return f37021a;
    }

    @Override // he.f
    public boolean a(String str, String str2) {
        return (str.equalsIgnoreCase("Core") || str.equalsIgnoreCase("XML")) && ((str2 == null || str2.length() == 0) || str2.equals("1.0") || str2.equals("2.0") || str2.equals("3.0"));
    }
}
