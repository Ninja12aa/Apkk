package j4;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapterFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l4.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: h, reason: collision with root package name */
    private String f13038h;

    /* renamed from: a, reason: collision with root package name */
    private k4.d f13031a = k4.d.f13253j;

    /* renamed from: b, reason: collision with root package name */
    private m f13032b = m.f13053b;

    /* renamed from: c, reason: collision with root package name */
    private FieldNamingStrategy f13033c = b.f12995b;

    /* renamed from: d, reason: collision with root package name */
    private final Map f13034d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final List f13035e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final List f13036f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private boolean f13037g = false;

    /* renamed from: i, reason: collision with root package name */
    private int f13039i = 2;

    /* renamed from: j, reason: collision with root package name */
    private int f13040j = 2;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13041k = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13042l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f13043m = true;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13044n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13045o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13046p = false;

    /* renamed from: q, reason: collision with root package name */
    private ToNumberStrategy f13047q = n.f13056b;

    /* renamed from: r, reason: collision with root package name */
    private ToNumberStrategy f13048r = n.f13057e;

    private void a(String str, int i6, int i7, List list) {
        TypeAdapterFactory typeAdapterFactory;
        TypeAdapterFactory typeAdapterFactory2;
        boolean z6 = o4.d.f14034a;
        TypeAdapterFactory typeAdapterFactory3 = null;
        if (str != null && !str.trim().isEmpty()) {
            typeAdapterFactory = d.b.f13550b.b(str);
            if (z6) {
                typeAdapterFactory3 = o4.d.f14036c.b(str);
                typeAdapterFactory2 = o4.d.f14035b.b(str);
            }
            typeAdapterFactory2 = null;
        } else if (i6 != 2 && i7 != 2) {
            TypeAdapterFactory a7 = d.b.f13550b.a(i6, i7);
            if (z6) {
                typeAdapterFactory3 = o4.d.f14036c.a(i6, i7);
                TypeAdapterFactory a8 = o4.d.f14035b.a(i6, i7);
                typeAdapterFactory = a7;
                typeAdapterFactory2 = a8;
            } else {
                typeAdapterFactory = a7;
                typeAdapterFactory2 = null;
            }
        } else {
            return;
        }
        list.add(typeAdapterFactory);
        if (z6) {
            list.add(typeAdapterFactory3);
            list.add(typeAdapterFactory2);
        }
    }

    public c b() {
        ArrayList arrayList = new ArrayList(this.f13035e.size() + this.f13036f.size() + 3);
        arrayList.addAll(this.f13035e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f13036f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f13038h, this.f13039i, this.f13040j, arrayList);
        return new c(this.f13031a, this.f13033c, this.f13034d, this.f13037g, this.f13041k, this.f13045o, this.f13043m, this.f13044n, this.f13046p, this.f13042l, this.f13032b, this.f13038h, this.f13039i, this.f13040j, this.f13035e, this.f13036f, arrayList, this.f13047q, this.f13048r);
    }
}
