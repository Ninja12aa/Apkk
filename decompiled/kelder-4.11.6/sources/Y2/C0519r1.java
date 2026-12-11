package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0519r1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0519r1 f4855a = new C0519r1();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4856b = AbstractC0020i.p(1, FieldDescriptor.builder("logEventKey"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4857c = AbstractC0020i.p(2, FieldDescriptor.builder("eventCount"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4858d = AbstractC0020i.p(3, FieldDescriptor.builder("inferenceDurationStats"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        A0 a02 = (A0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4856b, a02.f4170a);
        objectEncoderContext2.add(f4857c, a02.f4171b);
        objectEncoderContext2.add(f4858d, a02.f4172c);
    }
}
