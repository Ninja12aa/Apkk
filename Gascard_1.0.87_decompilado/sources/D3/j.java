package D3;

import O2.C0364v0;
import P2.C0456f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements A3.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f762a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f763b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f764c = false;

    /* renamed from: d, reason: collision with root package name */
    public A3.c f765d;

    /* renamed from: e, reason: collision with root package name */
    public final A3.e f766e;

    public /* synthetic */ j(A3.e eVar, int i6) {
        this.f762a = i6;
        this.f766e = eVar;
    }

    @Override // A3.g
    public final A3.g b(String str) {
        switch (this.f762a) {
            case 0:
                if (!this.f763b) {
                    this.f763b = true;
                    ((h) this.f766e).f(this.f765d, str, this.f764c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 1:
                if (!this.f763b) {
                    this.f763b = true;
                    ((C0364v0) this.f766e).b(this.f765d, str, this.f764c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            default:
                if (!this.f763b) {
                    this.f763b = true;
                    ((C0456f) this.f766e).b(this.f765d, str, this.f764c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
        }
    }

    @Override // A3.g
    public final A3.g c(boolean z3) {
        switch (this.f762a) {
            case 0:
                if (!this.f763b) {
                    this.f763b = true;
                    ((h) this.f766e).b(this.f765d, z3 ? 1 : 0, this.f764c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            case 1:
                if (!this.f763b) {
                    this.f763b = true;
                    ((C0364v0) this.f766e).c(this.f765d, z3 ? 1 : 0, this.f764c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
            default:
                if (!this.f763b) {
                    this.f763b = true;
                    ((C0456f) this.f766e).c(this.f765d, z3 ? 1 : 0, this.f764c);
                    return this;
                }
                throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
        }
    }
}
