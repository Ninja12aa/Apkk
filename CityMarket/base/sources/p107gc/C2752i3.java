package p107gc;

import java.io.Serializable;

/* JADX INFO: renamed from: gc.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2752i3 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y2 f28268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28272e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28273f = false;

    public C2752i3(int i10) {
        this.f28269b = i10;
    }

    public final int a() {
        if (!this.f28272e || this.f28273f) {
            return Integer.MAX_VALUE;
        }
        return this.f28270c;
    }
}
