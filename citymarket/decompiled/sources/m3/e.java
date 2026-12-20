package m3;

import android.content.Context;
import e3.f0;
import l3.m;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class e implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30988a;

    /* renamed from: b, reason: collision with root package name */
    private final l3.g f30989b;

    public e(Context context, l3.g gVar) {
        this.f30988a = context;
        this.f30989b = gVar;
    }

    @Override // l3.h
    public void a() {
        l3.i iVar;
        String str;
        StringBuilder sb2;
        String str2;
        t3.a<t3.b> d10 = this.f30989b.d();
        l3.i bVar = new l3.b();
        l3.i mVar = new m();
        for (t3.b bVar2 : d10) {
            String string = bVar2.getString("Type");
            String string2 = bVar2.getString("Name");
            if (string.equalsIgnoreCase("9bdcc055-174e-4af6-96cb-a2ceef6c5f09")) {
                str = v.i(string2) + ".menu";
                iVar = bVar;
            } else {
                if (string.equalsIgnoreCase("d82625fd-5892-40b0-99c9-5c8559c197fc")) {
                    sb2 = new StringBuilder();
                    sb2.append(v.i(string2));
                    str2 = ".panel";
                } else if (string.equalsIgnoreCase("15cf49b5-fc38-4899-91b5-395d02d79889")) {
                    sb2 = new StringBuilder();
                    sb2.append(v.i(string2));
                    str2 = ".ww";
                } else {
                    iVar = null;
                    str = null;
                }
                sb2.append(str2);
                str = sb2.toString();
                iVar = mVar;
            }
            if (iVar != null) {
                f0 k10 = iVar.k(this.f30988a, str);
                if (k10 != null) {
                    k10.setName(string2);
                    g0.f34456a.getDefinition().I(k10, iVar, str);
                }
            } else {
                g0.f34465j.c(String.format("Instance '%s' has an unrecognized type (%s).", string2, string));
            }
        }
    }
}
