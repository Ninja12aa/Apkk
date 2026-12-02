package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class f implements Iterator, KMappedMarker {

    /* renamed from: i, reason: collision with root package name */
    private static final a f13369i = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f13370b;

    /* renamed from: e, reason: collision with root package name */
    private int f13371e;

    /* renamed from: f, reason: collision with root package name */
    private int f13372f;

    /* renamed from: g, reason: collision with root package name */
    private int f13373g;

    /* renamed from: h, reason: collision with root package name */
    private int f13374h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    public f(CharSequence charSequence) {
        s5.h.f(charSequence, "string");
        this.f13370b = charSequence;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (hasNext()) {
            this.f13371e = 0;
            int i6 = this.f13373g;
            int i7 = this.f13372f;
            this.f13372f = this.f13374h + i6;
            return this.f13370b.subSequence(i7, i6).toString();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i6;
        int i7 = this.f13371e;
        if (i7 != 0) {
            if (i7 != 1) {
                return false;
            }
            return true;
        }
        int i8 = 2;
        if (this.f13374h < 0) {
            this.f13371e = 2;
            return false;
        }
        int length = this.f13370b.length();
        int length2 = this.f13370b.length();
        for (int i9 = this.f13372f; i9 < length2; i9++) {
            char charAt = this.f13370b.charAt(i9);
            if (charAt == '\n' || charAt == '\r') {
                if (charAt != '\r' || (i6 = i9 + 1) >= this.f13370b.length() || this.f13370b.charAt(i6) != '\n') {
                    i8 = 1;
                }
                length = i9;
                this.f13371e = 1;
                this.f13374h = i8;
                this.f13373g = length;
                return true;
            }
        }
        i8 = -1;
        this.f13371e = 1;
        this.f13374h = i8;
        this.f13373g = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
