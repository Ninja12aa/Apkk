package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0528s1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0528s1 f4875a = new C0528s1();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4876b = AbstractC0020i.p(1, FieldDescriptor.builder("errorCode"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4877c = AbstractC0020i.p(2, FieldDescriptor.builder("hasResult"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4878d = AbstractC0020i.p(3, FieldDescriptor.builder("isColdCall"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f4879e = AbstractC0020i.p(4, FieldDescriptor.builder("imageInfo"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f4880f = AbstractC0020i.p(5, FieldDescriptor.builder("recognizerOptions"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0590z0 c0590z0 = (C0590z0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4876b, c0590z0.f5049a);
        objectEncoderContext2.add(f4877c, (Object) null);
        objectEncoderContext2.add(f4878d, c0590z0.f5050b);
        objectEncoderContext2.add(f4879e, (Object) null);
        objectEncoderContext2.add(f4880f, c0590z0.f5051c);
    }
}
