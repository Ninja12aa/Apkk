package l5;

import java.io.Serializable;
import kotlin.collections.c;
import kotlin.collections.g;
import kotlin.enums.EnumEntries;
import s5.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends c implements EnumEntries, Serializable {

    /* renamed from: e, reason: collision with root package name */
    private final Enum[] f13644e;

    public b(Enum[] enumArr) {
        h.f(enumArr, "entries");
        this.f13644e = enumArr;
    }

    @Override // kotlin.collections.b
    public int b() {
        return this.f13644e.length;
    }

    @Override // kotlin.collections.b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        return d((Enum) obj);
    }

    public boolean d(Enum r32) {
        h.f(r32, "element");
        if (((Enum) g.t(this.f13644e, r32.ordinal())) == r32) {
            return true;
        }
        return false;
    }

    @Override // kotlin.collections.c, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Enum get(int i6) {
        c.f13318b.b(i6, this.f13644e.length);
        return this.f13644e[i6];
    }

    public int f(Enum r32) {
        h.f(r32, "element");
        int ordinal = r32.ordinal();
        if (((Enum) g.t(this.f13644e, ordinal)) == r32) {
            return ordinal;
        }
        return -1;
    }

    public int g(Enum r22) {
        h.f(r22, "element");
        return f(r22);
    }

    @Override // kotlin.collections.c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return f((Enum) obj);
    }

    @Override // kotlin.collections.c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return g((Enum) obj);
    }
}
