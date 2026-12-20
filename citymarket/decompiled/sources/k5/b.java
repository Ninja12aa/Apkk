package k5;

import android.content.Context;
import android.graphics.Rect;
import e3.h;
import e3.r;
import f3.c;
import k3.m;
import k3.n;
import u3.g0;

/* loaded from: classes.dex */
public class b extends com.genexus.android.core.controls.grids.a {

    /* renamed from: d, reason: collision with root package name */
    private String f30166d;

    /* renamed from: e, reason: collision with root package name */
    private String f30167e;

    /* renamed from: f, reason: collision with root package name */
    private String f30168f;

    /* renamed from: g, reason: collision with root package name */
    private String f30169g;

    /* renamed from: h, reason: collision with root package name */
    private String f30170h;

    /* renamed from: i, reason: collision with root package name */
    private Rect f30171i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f30172j;

    public b(Context context, n nVar) {
        super(context, nVar);
    }

    private static String g(n nVar) {
        r Q0;
        for (h hVar : nVar.O1()) {
            if (hVar.e() != null && (Q0 = hVar.Q0()) != null && c.g(Q0.c())) {
                return hVar.getName();
            }
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.grids.a
    protected void f(n nVar, m mVar) {
        this.f30166d = mVar.k("@SDImageGalleryGridBehavior");
        this.f30167e = d("@SDImageGalleryDataAtt", "@SDImageGalleryDataField");
        this.f30169g = d("@SDImageGalleryTitleAtt", "@SDImageGalleryTitleField");
        this.f30170h = d("@SDImageGallerySubtitleAtt", "@SDImageGallerySubtitleField");
        if (!g0.f34473r.i(this.f30167e)) {
            this.f30167e = g(nVar);
        }
        if (!g0.f34473r.i(this.f30168f)) {
            this.f30168f = this.f30167e;
        }
        if (this.f30171i == null) {
            this.f30171i = new Rect(0, 0, 150, 120);
        }
        this.f30172j = mVar.R("@SDImageGalleryEnableShare");
    }

    public String h() {
        return this.f30170h;
    }

    public String i() {
        return this.f30168f;
    }

    public Rect j() {
        return this.f30171i;
    }

    public String k() {
        return this.f30169g;
    }

    public boolean l() {
        return this.f30172j;
    }
}
