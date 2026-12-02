package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import kotlin.text.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements MatchResult {

    /* renamed from: a, reason: collision with root package name */
    private final Matcher f13377a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f13378b;

    /* renamed from: c, reason: collision with root package name */
    private final MatchGroupCollection f13379c;

    /* renamed from: d, reason: collision with root package name */
    private List f13380d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.collections.c {
        a() {
        }

        @Override // kotlin.collections.b
        public int b() {
            return h.this.e().groupCount() + 1;
        }

        @Override // kotlin.collections.b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return d((String) obj);
        }

        public /* bridge */ boolean d(String str) {
            return super.contains(str);
        }

        @Override // kotlin.collections.c, java.util.List
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String get(int i6) {
            String group = h.this.e().group(i6);
            if (group == null) {
                return "";
            }
            return group;
        }

        public /* bridge */ int f(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int g(String str) {
            return super.lastIndexOf(str);
        }

        @Override // kotlin.collections.c, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return f((String) obj);
        }

        @Override // kotlin.collections.c, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return g((String) obj);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends kotlin.collections.b implements MatchNamedGroupCollection {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final g f(b bVar, int i6) {
            return bVar.get(i6);
        }

        @Override // kotlin.collections.b
        public int b() {
            return h.this.e().groupCount() + 1;
        }

        @Override // kotlin.collections.b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            boolean z6;
            if (obj == null) {
                z6 = true;
            } else {
                z6 = obj instanceof g;
            }
            if (!z6) {
                return false;
            }
            return e((g) obj);
        }

        public /* bridge */ boolean e(g gVar) {
            return super.contains(gVar);
        }

        @Override // kotlin.text.MatchGroupCollection
        public g get(int i6) {
            v5.c d6;
            d6 = k.d(h.this.e(), i6);
            if (d6.g().intValue() >= 0) {
                String group = h.this.e().group(i6);
                s5.h.e(group, "group(...)");
                return new g(group, d6);
            }
            return null;
        }

        @Override // kotlin.collections.b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return w5.g.m(kotlin.collections.m.C(kotlin.collections.m.k(this)), new Function1() { // from class: kotlin.text.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    g f6;
                    f6 = h.b.f(h.b.this, ((Integer) obj).intValue());
                    return f6;
                }
            }).iterator();
        }
    }

    public h(Matcher matcher, CharSequence charSequence) {
        s5.h.f(matcher, "matcher");
        s5.h.f(charSequence, "input");
        this.f13377a = matcher;
        this.f13378b = charSequence;
        this.f13379c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.regex.MatchResult e() {
        return this.f13377a;
    }

    @Override // kotlin.text.MatchResult
    public List a() {
        if (this.f13380d == null) {
            this.f13380d = new a();
        }
        List list = this.f13380d;
        s5.h.c(list);
        return list;
    }

    @Override // kotlin.text.MatchResult
    public MatchGroupCollection b() {
        return this.f13379c;
    }

    @Override // kotlin.text.MatchResult
    public v5.c c() {
        v5.c c7;
        c7 = k.c(e());
        return c7;
    }
}
