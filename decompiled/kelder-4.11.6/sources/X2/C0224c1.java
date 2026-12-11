package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0224c1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0224c1 f3785a = new C0224c1();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f3786b = AbstractC0020i.g(1, FieldDescriptor.builder("durationMs"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f3787c = AbstractC0020i.g(2, FieldDescriptor.builder("imageSource"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f3788d = AbstractC0020i.g(3, FieldDescriptor.builder("imageFormat"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f3789e = AbstractC0020i.g(4, FieldDescriptor.builder("imageByteSize"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f3790f = AbstractC0020i.g(5, FieldDescriptor.builder("imageWidth"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f3791g = AbstractC0020i.g(6, FieldDescriptor.builder("imageHeight"));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f3792h = AbstractC0020i.g(7, FieldDescriptor.builder("rotationDegrees"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0250g3 c0250g3 = (C0250g3) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f3786b, c0250g3.f3832a);
        objectEncoderContext2.add(f3787c, c0250g3.f3833b);
        objectEncoderContext2.add(f3788d, c0250g3.f3834c);
        objectEncoderContext2.add(f3789e, c0250g3.f3835d);
        objectEncoderContext2.add(f3790f, c0250g3.f3836e);
        objectEncoderContext2.add(f3791g, c0250g3.f3837f);
        objectEncoderContext2.add(f3792h, c0250g3.f3838g);
    }
}
