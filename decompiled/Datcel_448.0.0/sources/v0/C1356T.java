package v0;

import java.util.HashMap;
import java.util.HashSet;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;

/* renamed from: v0.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1356T {

    /* renamed from: a, reason: collision with root package name */
    public int f16815a = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: b, reason: collision with root package name */
    public int f16816b = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: c, reason: collision with root package name */
    public int f16817c = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: d, reason: collision with root package name */
    public int f16818d = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: e, reason: collision with root package name */
    public int f16819e = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: f, reason: collision with root package name */
    public int f16820f = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16821g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16822h = true;

    /* renamed from: i, reason: collision with root package name */
    public i0 f16823i;

    /* renamed from: j, reason: collision with root package name */
    public i0 f16824j;

    /* renamed from: k, reason: collision with root package name */
    public i0 f16825k;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public i0 f16826n;

    /* renamed from: o, reason: collision with root package name */
    public C1355S f16827o;

    /* renamed from: p, reason: collision with root package name */
    public i0 f16828p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16829q;

    /* renamed from: r, reason: collision with root package name */
    public HashMap f16830r;

    /* renamed from: s, reason: collision with root package name */
    public HashSet f16831s;

    public C1356T() {
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        this.f16823i = i0Var;
        this.f16824j = i0Var;
        this.f16825k = i0Var;
        this.l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f16826n = i0Var;
        this.f16827o = C1355S.f16811d;
        this.f16828p = i0Var;
        this.f16829q = true;
        this.f16830r = new HashMap();
        this.f16831s = new HashSet();
    }

    public final void a(C1357U c1357u) {
        this.f16815a = c1357u.f16832a;
        this.f16816b = c1357u.f16833b;
        this.f16817c = c1357u.f16834c;
        this.f16818d = c1357u.f16835d;
        this.f16819e = c1357u.f16836e;
        this.f16820f = c1357u.f16837f;
        this.f16821g = c1357u.f16838g;
        this.f16822h = c1357u.f16839h;
        this.f16823i = c1357u.f16840i;
        this.f16824j = c1357u.f16841j;
        this.f16825k = c1357u.f16842k;
        this.l = c1357u.l;
        this.m = c1357u.m;
        this.f16826n = c1357u.f16843n;
        this.f16827o = c1357u.f16844o;
        this.f16828p = c1357u.f16845p;
        this.f16829q = c1357u.f16846q;
        this.f16831s = new HashSet(c1357u.f16848s);
        this.f16830r = new HashMap(c1357u.f16847r);
    }
}
