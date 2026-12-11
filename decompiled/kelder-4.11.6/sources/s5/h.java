package s5;

import B.C0007b0;
import Y2.AbstractC0402e0;
import Y2.AbstractC0411f0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.C1419z;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final i f11761a = new i();

    public static final o5.d a(o5.d dVar, C1419z module) {
        l.f(dVar, "<this>");
        l.f(module, "module");
        if (!l.a(dVar.c(), o5.e.f11447b)) {
            return dVar.isInline() ? a(dVar.i(0), module) : dVar;
        }
        AbstractC0402e0.a(dVar);
        return dVar;
    }

    public static final byte b(char c6) {
        if (c6 < '~') {
            return c.f11756b[c6];
        }
        return (byte) 0;
    }

    public static final void c(r5.b json, c4.a aVar, m5.a serializer, Object obj) {
        l.f(json, "json");
        l.f(serializer, "serializer");
        k kVar = k.f11765U;
        Y0.b[] bVarArr = new Y0.b[k.f11770Z.a()];
        json.f11704a.getClass();
        new Y0.b(new C0007b0(aVar), json, kVar, bVarArr).e(serializer, obj);
    }

    public static final void d(b0.a aVar, String str) {
        aVar.j(aVar.f6310T - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final CharSequence e(CharSequence charSequence, int i5) {
        l.f(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i5 != -1) {
                int i6 = i5 - 30;
                int i7 = i5 + 30;
                String str = i6 <= 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : ".....";
                String str2 = i7 >= charSequence.length() ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : ".....";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (i6 < 0) {
                    i6 = 0;
                }
                int length = charSequence.length();
                if (i7 > length) {
                    i7 = length;
                }
                sb.append(charSequence.subSequence(i6, i7).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final void f(o5.d dVar, r5.b json) {
        l.f(dVar, "<this>");
        l.f(json, "json");
        if (l.a(dVar.c(), o5.f.f11449b)) {
            json.f11704a.getClass();
        }
    }

    public static final k g(o5.d desc, r5.b bVar) {
        l.f(bVar, "<this>");
        l.f(desc, "desc");
        AbstractC0411f0 c6 = desc.c();
        if (c6 instanceof o5.a) {
            return k.f11768X;
        }
        if (l.a(c6, o5.f.f11450c)) {
            return k.f11766V;
        }
        if (!l.a(c6, o5.f.f11451d)) {
            return k.f11765U;
        }
        o5.d a3 = a(desc.i(0), bVar.f11705b);
        AbstractC0411f0 c7 = a3.c();
        if ((c7 instanceof o5.c) || l.a(c7, o5.e.f11448c)) {
            return k.f11767W;
        }
        bVar.f11704a.getClass();
        throw new d("Value of type '" + a3.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a3.c() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
