package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: Y2.t4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0540t4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0540t4 f4888a = new C0540t4();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4889b = AbstractC0020i.p(1, FieldDescriptor.builder(RemoteConfigConstants.RequestFieldKey.APP_ID));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4890c = AbstractC0020i.p(2, FieldDescriptor.builder(RemoteConfigConstants.RequestFieldKey.APP_VERSION));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4891d = AbstractC0020i.p(3, FieldDescriptor.builder("firebaseProjectId"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f4892e = AbstractC0020i.p(4, FieldDescriptor.builder("mlSdkVersion"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f4893f = AbstractC0020i.p(5, FieldDescriptor.builder("tfliteSchemaVersion"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f4894g = AbstractC0020i.p(6, FieldDescriptor.builder("gcmSenderId"));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f4895h = AbstractC0020i.p(7, FieldDescriptor.builder("apiKey"));

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f4896i = AbstractC0020i.p(8, FieldDescriptor.builder("languages"));
    public static final FieldDescriptor j = AbstractC0020i.p(9, FieldDescriptor.builder("mlSdkInstanceId"));

    /* renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f4897k = AbstractC0020i.p(10, FieldDescriptor.builder("isClearcutClient"));

    /* renamed from: l, reason: collision with root package name */
    public static final FieldDescriptor f4898l = AbstractC0020i.p(11, FieldDescriptor.builder("isStandaloneMlkit"));

    /* renamed from: m, reason: collision with root package name */
    public static final FieldDescriptor f4899m = AbstractC0020i.p(12, FieldDescriptor.builder("isJsonLogging"));

    /* renamed from: n, reason: collision with root package name */
    public static final FieldDescriptor f4900n = FieldDescriptor.builder("buildLevel").withProperty(new G(13)).build();

    /* renamed from: o, reason: collision with root package name */
    public static final FieldDescriptor f4901o = AbstractC0020i.p(14, FieldDescriptor.builder("optionalModuleVersion"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0525r7 c0525r7 = (C0525r7) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4889b, c0525r7.f4862a);
        objectEncoderContext2.add(f4890c, c0525r7.f4863b);
        objectEncoderContext2.add(f4891d, (Object) null);
        objectEncoderContext2.add(f4892e, c0525r7.f4864c);
        objectEncoderContext2.add(f4893f, c0525r7.f4865d);
        objectEncoderContext2.add(f4894g, (Object) null);
        objectEncoderContext2.add(f4895h, (Object) null);
        objectEncoderContext2.add(f4896i, c0525r7.f4866e);
        objectEncoderContext2.add(j, c0525r7.f4867f);
        objectEncoderContext2.add(f4897k, c0525r7.f4868g);
        objectEncoderContext2.add(f4898l, c0525r7.f4869h);
        objectEncoderContext2.add(f4899m, c0525r7.f4870i);
        objectEncoderContext2.add(f4900n, c0525r7.j);
        objectEncoderContext2.add(f4901o, c0525r7.f4871k);
    }
}
