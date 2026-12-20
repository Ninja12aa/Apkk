package com.android.volley;

/* loaded from: classes.dex */
public class e implements r {

    /* renamed from: a, reason: collision with root package name */
    private int f6162a;

    /* renamed from: b, reason: collision with root package name */
    private int f6163b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6164c;

    /* renamed from: d, reason: collision with root package name */
    private final float f6165d;

    public e() {
        this(2500, 1, 1.0f);
    }

    @Override // com.android.volley.r
    public void a(u uVar) {
        this.f6163b++;
        int i10 = this.f6162a;
        this.f6162a = i10 + ((int) (i10 * this.f6165d));
        if (!d()) {
            throw uVar;
        }
    }

    @Override // com.android.volley.r
    public int b() {
        return this.f6162a;
    }

    @Override // com.android.volley.r
    public int c() {
        return this.f6163b;
    }

    protected boolean d() {
        return this.f6163b <= this.f6164c;
    }

    public e(int i10, int i11, float f10) {
        this.f6162a = i10;
        this.f6164c = i11;
        this.f6165d = f10;
    }
}
