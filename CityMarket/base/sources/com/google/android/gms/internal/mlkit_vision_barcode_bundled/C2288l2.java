package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2288l2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19259a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f19261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2308p2 f19262d;

    public final Iterator a() {
        if (this.f19261c == null) {
            this.f19261c = this.f19262d.f19287c.entrySet().iterator();
        }
        return this.f19261c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f19259a + 1;
        C2308p2 c2308p2 = this.f19262d;
        if (i10 >= c2308p2.f19286b) {
            return !c2308p2.f19287c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f19260b = true;
        int i10 = this.f19259a + 1;
        this.f19259a = i10;
        C2308p2 c2308p2 = this.f19262d;
        return i10 < c2308p2.f19286b ? (C2278j2) c2308p2.f19285a[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f19260b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f19260b = false;
        int i10 = C2308p2.f19284g;
        C2308p2 c2308p2 = this.f19262d;
        c2308p2.j();
        int i11 = this.f19259a;
        if (i11 >= c2308p2.f19286b) {
            a().remove();
        } else {
            this.f19259a = i11 - 1;
            c2308p2.h(i11);
        }
    }
}
