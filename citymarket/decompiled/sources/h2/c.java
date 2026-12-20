package h2;

import java.util.HashMap;

/* loaded from: classes.dex */
public class c {

    /* renamed from: m, reason: collision with root package name */
    private static volatile c f28439m;

    /* renamed from: n, reason: collision with root package name */
    private static Object f28440n = new Object();

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f28441o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private String f28442a = "";

    /* renamed from: b, reason: collision with root package name */
    private boolean f28443b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f28444c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f28445d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f28446e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f28447f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f28448g = true;

    /* renamed from: h, reason: collision with root package name */
    private boolean f28449h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f28450i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f28451j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f28452k = false;

    /* renamed from: l, reason: collision with root package name */
    private String f28453l = "";

    private c() {
    }

    public static c b() {
        if (f28439m == null) {
            synchronized (f28440n) {
                try {
                    if (f28439m == null) {
                        f28439m = new c();
                    }
                } finally {
                }
            }
        }
        return f28439m;
    }

    public m a() {
        return new d();
    }

    public boolean c() {
        return this.f28444c;
    }

    public String d() {
        return this.f28453l;
    }

    public boolean e() {
        return this.f28446e;
    }

    public boolean f() {
        return this.f28447f;
    }

    public boolean g() {
        if (!this.f28448g) {
            return false;
        }
        String name = Thread.currentThread().getName();
        return name == null || !name.startsWith("SubmitThread-");
    }

    public boolean h() {
        return this.f28449h;
    }

    public boolean i() {
        return this.f28450i;
    }

    public void j(boolean z10) {
        this.f28448g = z10;
    }

    public void k(boolean z10) {
        this.f28444c = z10;
    }
}
