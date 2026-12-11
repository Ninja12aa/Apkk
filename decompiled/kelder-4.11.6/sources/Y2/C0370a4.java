package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.a4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0370a4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0370a4 f4640a = new C0370a4();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4641b = AbstractC0020i.p(1, FieldDescriptor.builder("inferenceCommonLogEvent"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4642c = AbstractC0020i.p(2, FieldDescriptor.builder("imageInfo"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4643d = AbstractC0020i.p(3, FieldDescriptor.builder("recognizerOptions"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0382b7 c0382b7 = (C0382b7) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4641b, c0382b7.f4656a);
        objectEncoderContext2.add(f4642c, c0382b7.f4657b);
        objectEncoderContext2.add(f4643d, c0382b7.f4658c);
    }
}
