package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1526e implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1526e f10628a = new C1526e();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10629b = FieldDescriptor.of("privacyContext");

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10630c = FieldDescriptor.of("productIdOrigin");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f10629b, ((p) ((AbstractC1516B) obj)).f10672a);
        objectEncoderContext2.add(f10630c, EnumC1515A.f10603S);
    }
}
