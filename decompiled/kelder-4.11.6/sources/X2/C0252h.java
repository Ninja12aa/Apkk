package X2;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoderContext;

/* renamed from: X2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0252h implements ValueEncoderContext {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3840a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3841b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3842c = false;

    /* renamed from: d, reason: collision with root package name */
    public FieldDescriptor f3843d;

    /* renamed from: e, reason: collision with root package name */
    public final ObjectEncoderContext f3844e;

    public /* synthetic */ C0252h(ObjectEncoderContext objectEncoderContext, int i5) {
        this.f3840a = i5;
        this.f3844e = objectEncoderContext;
    }

    public void a() {
        if (this.f3841b) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f3841b = true;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(double d4) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).a(this.f3843d, d4, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).a(this.f3843d, d4, this.f3842c);
                break;
        }
        return this;
    }

    public void b() {
        if (this.f3841b) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f3841b = true;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(float f6) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).b(this.f3843d, f6, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).b(this.f3843d, f6, this.f3842c);
                break;
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(int i5) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).d(this.f3843d, i5, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).d(this.f3843d, i5, this.f3842c);
                break;
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(long j) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).e(this.f3843d, j, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).e(this.f3843d, j, this.f3842c);
                break;
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(String str) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).c(this.f3843d, str, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).c(this.f3843d, str, this.f3842c);
                break;
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(boolean z2) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).d(this.f3843d, z2 ? 1 : 0, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).d(this.f3843d, z2 ? 1 : 0, this.f3842c);
                break;
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public final ValueEncoderContext add(byte[] bArr) {
        switch (this.f3840a) {
            case 0:
                a();
                ((C0246g) this.f3844e).c(this.f3843d, bArr, this.f3842c);
                break;
            default:
                b();
                ((Y2.L) this.f3844e).c(this.f3843d, bArr, this.f3842c);
                break;
        }
        return this;
    }
}
