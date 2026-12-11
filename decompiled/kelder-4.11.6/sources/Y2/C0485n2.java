package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.n2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0485n2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0485n2 f4810a = new C0485n2();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4811b = AbstractC0020i.p(1, FieldDescriptor.builder("durationMs"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4812c = AbstractC0020i.p(2, FieldDescriptor.builder("errorCode"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4813d = AbstractC0020i.p(3, FieldDescriptor.builder("isColdCall"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f4814e = AbstractC0020i.p(4, FieldDescriptor.builder("autoManageModelOnBackground"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f4815f = AbstractC0020i.p(5, FieldDescriptor.builder("autoManageModelOnLowMemory"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f4816g = AbstractC0020i.p(6, FieldDescriptor.builder("isNnApiEnabled"));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f4817h = AbstractC0020i.p(7, FieldDescriptor.builder("eventsCount"));

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f4818i = AbstractC0020i.p(8, FieldDescriptor.builder("otherErrors"));
    public static final FieldDescriptor j = AbstractC0020i.p(9, FieldDescriptor.builder("remoteConfigValueForAcceleration"));

    /* renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f4819k = AbstractC0020i.p(10, FieldDescriptor.builder("isAccelerated"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0506p5 c0506p5 = (C0506p5) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4811b, c0506p5.f4841a);
        objectEncoderContext2.add(f4812c, c0506p5.f4842b);
        objectEncoderContext2.add(f4813d, c0506p5.f4843c);
        objectEncoderContext2.add(f4814e, c0506p5.f4844d);
        objectEncoderContext2.add(f4815f, c0506p5.f4845e);
        objectEncoderContext2.add(f4816g, (Object) null);
        objectEncoderContext2.add(f4817h, (Object) null);
        objectEncoderContext2.add(f4818i, (Object) null);
        objectEncoderContext2.add(j, (Object) null);
        objectEncoderContext2.add(f4819k, (Object) null);
    }
}
