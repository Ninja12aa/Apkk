package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.P0;
import com.google.android.gms.internal.measurement.Q0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1025a6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1033b6;
import com.google.protobuf.C0;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c0 implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5716S;

    /* renamed from: T, reason: collision with root package name */
    public int f5717T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f5718U;

    /* renamed from: V, reason: collision with root package name */
    public Iterator f5719V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ AbstractMap f5720W;

    public /* synthetic */ c0(AbstractMap abstractMap, int i5) {
        this.f5716S = i5;
        this.f5720W = abstractMap;
        this.f5717T = -1;
    }

    public Iterator a() {
        switch (this.f5716S) {
            case 0:
                if (this.f5719V == null) {
                    this.f5719V = ((a0) this.f5720W).f5706T.entrySet().iterator();
                }
                break;
            default:
                if (this.f5719V == null) {
                    this.f5719V = ((C0) this.f5720W).f8255U.entrySet().iterator();
                }
                break;
        }
        return this.f5719V;
    }

    public Iterator b() {
        if (this.f5719V == null) {
            this.f5719V = ((C1025a6) this.f5720W).f7799U.entrySet().iterator();
        }
        return this.f5719V;
    }

    public Iterator c() {
        if (this.f5719V == null) {
            this.f5719V = ((P0) this.f5720W).f7067U.entrySet().iterator();
        }
        return this.f5719V;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5716S) {
            case 0:
                int i5 = this.f5717T + 1;
                a0 a0Var = (a0) this.f5720W;
                if (i5 >= a0Var.f5705S.size()) {
                    if (a0Var.f5706T.isEmpty() || !a().hasNext()) {
                    }
                }
                break;
            case 1:
                int i6 = this.f5717T + 1;
                P0 p0 = (P0) this.f5720W;
                if (i6 >= p0.f7066T) {
                    if (p0.f7067U.isEmpty() || !c().hasNext()) {
                        break;
                    }
                }
                break;
            case 2:
                int i7 = this.f5717T + 1;
                C1025a6 c1025a6 = (C1025a6) this.f5720W;
                if (i7 >= c1025a6.f7798T) {
                    if (c1025a6.f7799U.isEmpty() || !b().hasNext()) {
                        break;
                    }
                }
                break;
            default:
                int i8 = this.f5717T + 1;
                C0 c02 = (C0) this.f5720W;
                if (i8 >= c02.f8254T.size()) {
                    if (c02.f8255U.isEmpty() || !a().hasNext()) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5716S) {
            case 0:
                this.f5718U = true;
                int i5 = this.f5717T + 1;
                this.f5717T = i5;
                a0 a0Var = (a0) this.f5720W;
                return i5 < a0Var.f5705S.size() ? (Map.Entry) a0Var.f5705S.get(this.f5717T) : (Map.Entry) a().next();
            case 1:
                this.f5718U = true;
                int i6 = this.f5717T + 1;
                this.f5717T = i6;
                P0 p0 = (P0) this.f5720W;
                return i6 < p0.f7066T ? (Q0) p0.f7065S[i6] : (Map.Entry) c().next();
            case 2:
                this.f5718U = true;
                int i7 = this.f5717T + 1;
                this.f5717T = i7;
                C1025a6 c1025a6 = (C1025a6) this.f5720W;
                return i7 < c1025a6.f7798T ? (C1033b6) c1025a6.f7797S[i7] : (Map.Entry) b().next();
            default:
                this.f5718U = true;
                int i8 = this.f5717T + 1;
                this.f5717T = i8;
                C0 c02 = (C0) this.f5720W;
                return i8 < c02.f8254T.size() ? (Map.Entry) c02.f8254T.get(this.f5717T) : (Map.Entry) a().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractMap abstractMap = this.f5720W;
        switch (this.f5716S) {
            case 0:
                if (!this.f5718U) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f5718U = false;
                int i5 = a0.f5704X;
                a0 a0Var = (a0) abstractMap;
                a0Var.b();
                if (this.f5717T >= a0Var.f5705S.size()) {
                    a().remove();
                    return;
                }
                int i6 = this.f5717T;
                this.f5717T = i6 - 1;
                a0Var.h(i6);
                return;
            case 1:
                if (!this.f5718U) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f5718U = false;
                P0 p0 = (P0) abstractMap;
                p0.f();
                int i7 = this.f5717T;
                if (i7 >= p0.f7066T) {
                    c().remove();
                    return;
                } else {
                    this.f5717T = i7 - 1;
                    p0.d(i7);
                    return;
                }
            case 2:
                if (!this.f5718U) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f5718U = false;
                int i8 = C1025a6.f7796Y;
                C1025a6 c1025a6 = (C1025a6) abstractMap;
                c1025a6.g();
                int i9 = this.f5717T;
                if (i9 >= c1025a6.f7798T) {
                    b().remove();
                    return;
                } else {
                    this.f5717T = i9 - 1;
                    c1025a6.e(i9);
                    return;
                }
            default:
                if (!this.f5718U) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f5718U = false;
                int i10 = C0.f8252Y;
                C0 c02 = (C0) abstractMap;
                c02.b();
                if (this.f5717T >= c02.f8254T.size()) {
                    a().remove();
                    return;
                }
                int i11 = this.f5717T;
                this.f5717T = i11 - 1;
                c02.g(i11);
                return;
        }
    }

    public /* synthetic */ c0(P0 p0) {
        this.f5716S = 1;
        Objects.requireNonNull(p0);
        this.f5720W = p0;
        this.f5717T = -1;
    }
}
