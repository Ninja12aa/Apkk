package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.c2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0386c2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0386c2 f4664a = new C0386c2();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4665b = AbstractC0020i.p(1, FieldDescriptor.builder("maxMs"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4666c = AbstractC0020i.p(2, FieldDescriptor.builder("minMs"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4667d = AbstractC0020i.p(3, FieldDescriptor.builder("avgMs"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f4668e = AbstractC0020i.p(4, FieldDescriptor.builder("firstQuartileMs"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f4669f = AbstractC0020i.p(5, FieldDescriptor.builder("medianMs"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f4670g = AbstractC0020i.p(6, FieldDescriptor.builder("thirdQuartileMs"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0425g5 c0425g5 = (C0425g5) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4665b, c0425g5.f4717a);
        objectEncoderContext2.add(f4666c, c0425g5.f4718b);
        objectEncoderContext2.add(f4667d, c0425g5.f4719c);
        objectEncoderContext2.add(f4668e, c0425g5.f4720d);
        objectEncoderContext2.add(f4669f, c0425g5.f4721e);
        objectEncoderContext2.add(f4670g, c0425g5.f4722f);
    }
}
