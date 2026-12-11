package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.i2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0440i2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0440i2 f4744a = new C0440i2();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4745b = AbstractC0020i.p(1, FieldDescriptor.builder("imageFormat"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4746c = AbstractC0020i.p(2, FieldDescriptor.builder("originalImageSize"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4747d = AbstractC0020i.p(3, FieldDescriptor.builder("compressedImageSize"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f4748e = AbstractC0020i.p(4, FieldDescriptor.builder("isOdmlImage"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0470l5 c0470l5 = (C0470l5) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4745b, c0470l5.f4798a);
        objectEncoderContext2.add(f4746c, c0470l5.f4799b);
        objectEncoderContext2.add(f4747d, (Object) null);
        objectEncoderContext2.add(f4748e, (Object) null);
    }
}
