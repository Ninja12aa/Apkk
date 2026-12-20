package x4;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private j f36107a;

    /* renamed from: b, reason: collision with root package name */
    private int f36108b;

    /* renamed from: c, reason: collision with root package name */
    private List f36109c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f36110d;

    /* renamed from: e, reason: collision with root package name */
    private int f36111e;

    /* renamed from: f, reason: collision with root package name */
    private String f36112f;

    /* renamed from: g, reason: collision with root package name */
    private String f36113g;

    public i(j jVar, String str, int i10, List list, boolean z10) {
        this.f36107a = jVar;
        this.f36113g = str;
        this.f36108b = i10;
        this.f36109c = list == null ? new ArrayList() : list;
        this.f36110d = z10;
    }

    static i a(j jVar, int i10, String str) {
        i iVar = new i(jVar, UUID.randomUUID().toString(), 3, null, false);
        iVar.f36111e = i10;
        iVar.f36112f = str;
        return iVar;
    }

    static i k(j jVar) {
        return new i(jVar, "", 1, null, false);
    }

    static i l(j jVar) {
        return new i(jVar, jVar.d(), 3, null, true);
    }

    public List b() {
        return this.f36109c;
    }

    public j c() {
        return this.f36107a;
    }

    public int d() {
        return this.f36108b;
    }

    public int e() {
        return this.f36111e;
    }

    public String f() {
        return this.f36112f;
    }

    public String g() {
        return this.f36113g;
    }

    public boolean h() {
        return this.f36111e != 0;
    }

    public boolean i() {
        return (this.f36107a.i() || h()) ? false : true;
    }

    public boolean j() {
        return this.f36110d;
    }
}
