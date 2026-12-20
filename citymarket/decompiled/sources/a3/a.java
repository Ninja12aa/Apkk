package a3;

import android.content.Context;
import android.content.res.Resources;
import u3.g0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f429a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final n9.h f430b;

    /* renamed from: c, reason: collision with root package name */
    private static final n9.h f431c;

    /* renamed from: d, reason: collision with root package name */
    private static final n9.h f432d;

    /* renamed from: a3.a$a, reason: collision with other inner class name */
    static final class C0003a extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0003a f433b = new C0003a();

        C0003a() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(a.f429a.c("GXAvoidRefreshFromBackground", false));
        }
    }

    static final class b extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final b f434b = new b();

        b() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(a.f429a.c("GXEnableNotificationsProviderLog", false));
        }
    }

    static final class c extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        public static final c f435b = new c();

        c() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(a.f429a.c("GXLaunchLottieCenterCrop", false));
        }
    }

    static {
        n9.h a10;
        n9.h a11;
        n9.h a12;
        a10 = n9.j.a(C0003a.f433b);
        f430b = a10;
        a11 = n9.j.a(c.f435b);
        f431c = a11;
        a12 = n9.j.a(b.f434b);
        f432d = a12;
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(String str, boolean z10) {
        Boolean F0;
        Context i10 = g0.f34456a.i();
        aa.k.e(i10, "Application.appContext");
        F0 = ha.r.F0(g(i10, "bool", str));
        return F0 != null ? F0.booleanValue() : z10;
    }

    private final int e(Resources resources, String str, String str2, Context context) {
        return resources.getIdentifier(str, str2, context.getPackageName());
    }

    private final String g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        aa.k.e(resources, "res");
        int e10 = e(resources, str2, str, context);
        if (e10 == 0) {
            g0.f34465j.b("Resource not found in configs. type: " + str + " and idName:  " + str2);
            return "";
        }
        try {
            String string = resources.getString(e10);
            aa.k.e(string, "res.getString(intId)");
            g0.f34465j.b("Get Value for idName: " + str2 + " value: " + string);
            return string;
        } catch (Resources.NotFoundException unused) {
            g0.f34465j.d("Resource not found. IdName : " + str2);
            return "";
        }
    }

    public final boolean b() {
        return ((Boolean) f430b.getValue()).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) f432d.getValue()).booleanValue();
    }

    public final boolean f() {
        return ((Boolean) f431c.getValue()).booleanValue();
    }
}
