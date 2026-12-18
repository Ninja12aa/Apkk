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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: h, reason: collision with root package name */
    private String f13035h;

    /* renamed from: a, reason: collision with root package name */
    private k4.d f13028a = k4.d.f13250j;

    /* renamed from: b, reason: collision with root package name */
    private m f13029b = m.f13050b;

    /* renamed from: c, reason: collision with root package name */
    private FieldNamingStrategy f13030c = b.f12992b;

    /* renamed from: d, reason: collision with root package name */
    private final Map f13031d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final List f13032e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final List f13033f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private boolean f13034g = false;

    /* renamed from: i, reason: collision with root package name */
    private int f13036i = 2;

    /* renamed from: j, reason: collision with root package name */
    private int f13037j = 2;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13038k = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13039l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f13040m = true;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13041n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13042o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13043p = false;

    /* renamed from: q, reason: collision with root package name */
    private ToNumberStrategy f13044q = n.f13053b;

    /* renamed from: r, reason: collision with root package name */
    private ToNumberStrategy f13045r = n.f13054e;

    private void a(String str, int i6, int i7, List list) {
        TypeAdapterFactory typeAdapterFactory;
        TypeAdapterFactory typeAdapterFactory2;
        boolean z6 = o4.d.f14031a;
        TypeAdapterFactory typeAdapterFactory3 = null;
        if (str != null && !str.trim().isEmpty()) {
            typeAdapterFactory = d.b.f13547b.b(str);
            if (z6) {
                typeAdapterFactory3 = o4.d.f14033c.b(str);
                typeAdapterFactory2 = o4.d.f14032b.b(str);
            }
            typeAdapterFactory2 = null;
        } else if (i6 != 2 && i7 != 2) {
            TypeAdapterFactory a7 = d.b.f13547b.a(i6, i7);
            if (z6) {
                typeAdapterFactory3 = o4.d.f14033c.a(i6, i7);
                TypeAdapterFactory a8 = o4.d.f14032b.a(i6, i7);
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
        ArrayList arrayList = new ArrayList(this.f13032e.size() + this.f13033f.size() + 3);
        arrayList.addAll(this.f13032e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f13033f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f13035h, this.f13036i, this.f13037j, arrayList);
        return new c(this.f13028a, this.f13030c, this.f13031d, this.f13034g, this.f13038k, this.f13042o, this.f13040m, this.f13041n, this.f13043p, this.f13039l, this.f13029b, this.f13035h, this.f13036i, this.f13037j, this.f13032e, this.f13033f, arrayList, this.f13044q, this.f13045r);
    }
}
