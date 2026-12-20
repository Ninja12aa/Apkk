package o1;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p1.c;
import p1.i;
import w1.f;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    private final AssetManager f32098d;

    /* renamed from: a, reason: collision with root package name */
    private final i f32095a = new i();

    /* renamed from: b, reason: collision with root package name */
    private final Map f32096b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map f32097c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private String f32099e = ".ttf";

    public a(Drawable.Callback callback, k1.b bVar) {
        AssetManager assets;
        if (callback instanceof View) {
            assets = ((View) callback).getContext().getAssets();
        } else {
            f.c("LottieDrawable must be inside of a view for images to work.");
            assets = null;
        }
        this.f32098d = assets;
    }

    private Typeface a(c cVar) {
        String a10 = cVar.a();
        Typeface typeface = (Typeface) this.f32097c.get(a10);
        if (typeface != null) {
            return typeface;
        }
        cVar.c();
        cVar.b();
        if (cVar.d() != null) {
            return cVar.d();
        }
        Typeface createFromAsset = Typeface.createFromAsset(this.f32098d, "fonts/" + a10 + this.f32099e);
        this.f32097c.put(a10, createFromAsset);
        return createFromAsset;
    }

    private Typeface e(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i10 = (contains && contains2) ? 3 : contains ? 2 : contains2 ? 1 : 0;
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public Typeface b(c cVar) {
        this.f32095a.b(cVar.a(), cVar.c());
        Typeface typeface = (Typeface) this.f32096b.get(this.f32095a);
        if (typeface != null) {
            return typeface;
        }
        Typeface e10 = e(a(cVar), cVar.c());
        this.f32096b.put(this.f32095a, e10);
        return e10;
    }

    public void c(String str) {
        this.f32099e = str;
    }

    public void d(k1.b bVar) {
    }
}
