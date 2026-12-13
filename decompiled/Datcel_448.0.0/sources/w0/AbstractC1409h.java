package w0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: w0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1409h implements InterfaceC1408g {

    /* renamed from: b, reason: collision with root package name */
    public C1406e f17243b;

    /* renamed from: c, reason: collision with root package name */
    public C1406e f17244c;

    /* renamed from: d, reason: collision with root package name */
    public C1406e f17245d;

    /* renamed from: e, reason: collision with root package name */
    public C1406e f17246e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f17247f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f17248g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17249h;

    public AbstractC1409h() {
        ByteBuffer byteBuffer = InterfaceC1408g.f17242a;
        this.f17247f = byteBuffer;
        this.f17248g = byteBuffer;
        C1406e c1406e = C1406e.f17237e;
        this.f17245d = c1406e;
        this.f17246e = c1406e;
        this.f17243b = c1406e;
        this.f17244c = c1406e;
    }

    @Override // w0.InterfaceC1408g
    public final void a() {
        ByteBuffer byteBuffer = InterfaceC1408g.f17242a;
        this.f17248g = byteBuffer;
        this.f17249h = false;
        this.f17247f = byteBuffer;
        C1406e c1406e = C1406e.f17237e;
        this.f17245d = c1406e;
        this.f17246e = c1406e;
        this.f17243b = c1406e;
        this.f17244c = c1406e;
        j();
    }

    @Override // w0.InterfaceC1408g
    public boolean b() {
        return this.f17249h && this.f17248g == InterfaceC1408g.f17242a;
    }

    @Override // w0.InterfaceC1408g
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.f17248g;
        this.f17248g = InterfaceC1408g.f17242a;
        return byteBuffer;
    }

    @Override // w0.InterfaceC1408g
    public final C1406e d(C1406e c1406e) {
        this.f17245d = c1406e;
        this.f17246e = g(c1406e);
        return isActive() ? this.f17246e : C1406e.f17237e;
    }

    @Override // w0.InterfaceC1408g
    public final void e() {
        this.f17249h = true;
        i();
    }

    @Override // w0.InterfaceC1408g
    public final void flush() {
        this.f17248g = InterfaceC1408g.f17242a;
        this.f17249h = false;
        this.f17243b = this.f17245d;
        this.f17244c = this.f17246e;
        h();
    }

    public abstract C1406e g(C1406e c1406e);

    @Override // w0.InterfaceC1408g
    public boolean isActive() {
        return this.f17246e != C1406e.f17237e;
    }

    public final ByteBuffer k(int i9) {
        if (this.f17247f.capacity() < i9) {
            this.f17247f = ByteBuffer.allocateDirect(i9).order(ByteOrder.nativeOrder());
        } else {
            this.f17247f.clear();
        }
        ByteBuffer byteBuffer = this.f17247f;
        this.f17248g = byteBuffer;
        return byteBuffer;
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }
}
