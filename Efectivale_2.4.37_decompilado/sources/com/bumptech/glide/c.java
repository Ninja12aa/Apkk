package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.GlideSuppliers;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends ContextWrapper {

    /* renamed from: k, reason: collision with root package name */
    static final k f5862k = new a();

    /* renamed from: a, reason: collision with root package name */
    private final ArrayPool f5863a;

    /* renamed from: b, reason: collision with root package name */
    private final GlideSuppliers.GlideSupplier f5864b;

    /* renamed from: c, reason: collision with root package name */
    private final y0.f f5865c;

    /* renamed from: d, reason: collision with root package name */
    private final Glide.RequestOptionsFactory f5866d;

    /* renamed from: e, reason: collision with root package name */
    private final List f5867e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f5868f;

    /* renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.g f5869g;

    /* renamed from: h, reason: collision with root package name */
    private final GlideExperiments f5870h;

    /* renamed from: i, reason: collision with root package name */
    private final int f5871i;

    /* renamed from: j, reason: collision with root package name */
    private x0.b f5872j;

    public c(Context context, ArrayPool arrayPool, GlideSuppliers.GlideSupplier glideSupplier, y0.f fVar, Glide.RequestOptionsFactory requestOptionsFactory, Map map, List list, com.bumptech.glide.load.engine.g gVar, GlideExperiments glideExperiments, int i6) {
        super(context.getApplicationContext());
        this.f5863a = arrayPool;
        this.f5865c = fVar;
        this.f5866d = requestOptionsFactory;
        this.f5867e = list;
        this.f5868f = map;
        this.f5869g = gVar;
        this.f5870h = glideExperiments;
        this.f5871i = i6;
        this.f5864b = GlideSuppliers.a(glideSupplier);
    }

    public y0.g a(ImageView imageView, Class cls) {
        return this.f5865c.a(imageView, cls);
    }

    public ArrayPool b() {
        return this.f5863a;
    }

    public List c() {
        return this.f5867e;
    }

    public synchronized x0.b d() {
        try {
            if (this.f5872j == null) {
                this.f5872j = (x0.b) this.f5866d.build().K();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f5872j;
    }

    public k e(Class cls) {
        k kVar = (k) this.f5868f.get(cls);
        if (kVar == null) {
            for (Map.Entry entry : this.f5868f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    kVar = (k) entry.getValue();
                }
            }
        }
        if (kVar == null) {
            return f5862k;
        }
        return kVar;
    }

    public com.bumptech.glide.load.engine.g f() {
        return this.f5869g;
    }

    public GlideExperiments g() {
        return this.f5870h;
    }

    public int h() {
        return this.f5871i;
    }

    public g i() {
        return (g) this.f5864b.get();
    }
}
