package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class e implements Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f13356a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13357b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13358c;

    /* renamed from: d, reason: collision with root package name */
    private final Function2 f13359d;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private int f13360b = -1;

        /* renamed from: e, reason: collision with root package name */
        private int f13361e;

        /* renamed from: f, reason: collision with root package name */
        private int f13362f;

        /* renamed from: g, reason: collision with root package name */
        private v5.c f13363g;

        /* renamed from: h, reason: collision with root package name */
        private int f13364h;

        a() {
            int e6 = v5.d.e(e.this.f13357b, 0, e.this.f13356a.length());
            this.f13361e = e6;
            this.f13362f = e6;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        
            if (r0 < r6.f13365i.f13358c) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void a() {
            int i6 = 0;
            if (this.f13362f < 0) {
                this.f13360b = 0;
                this.f13363g = null;
                return;
            }
            if (e.this.f13358c > 0) {
                int i7 = this.f13364h + 1;
                this.f13364h = i7;
            }
            if (this.f13362f <= e.this.f13356a.length()) {
                g5.k kVar = (g5.k) e.this.f13359d.b(e.this.f13356a, Integer.valueOf(this.f13362f));
                if (kVar == null) {
                    this.f13363g = new v5.c(this.f13361e, y.M(e.this.f13356a));
                    this.f13362f = -1;
                } else {
                    int intValue = ((Number) kVar.a()).intValue();
                    int intValue2 = ((Number) kVar.b()).intValue();
                    this.f13363g = v5.d.i(this.f13361e, intValue);
                    int i8 = intValue + intValue2;
                    this.f13361e = i8;
                    if (intValue2 == 0) {
                        i6 = 1;
                    }
                    this.f13362f = i8 + i6;
                }
                this.f13360b = 1;
            }
            this.f13363g = new v5.c(this.f13361e, y.M(e.this.f13356a));
            this.f13362f = -1;
            this.f13360b = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public v5.c next() {
            if (this.f13360b == -1) {
                a();
            }
            if (this.f13360b != 0) {
                v5.c cVar = this.f13363g;
                s5.h.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f13363g = null;
                this.f13360b = -1;
                return cVar;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13360b == -1) {
                a();
            }
            if (this.f13360b == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(CharSequence charSequence, int i6, int i7, Function2 function2) {
        s5.h.f(charSequence, "input");
        s5.h.f(function2, "getNextMatch");
        this.f13356a = charSequence;
        this.f13357b = i6;
        this.f13358c = i7;
        this.f13359d = function2;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
