package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: X2.n2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0291n2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0291n2 f3981a = new C0291n2();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f3982b = AbstractC0020i.g(1, FieldDescriptor.builder(RemoteConfigConstants.RequestFieldKey.APP_ID));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f3983c = AbstractC0020i.g(2, FieldDescriptor.builder(RemoteConfigConstants.RequestFieldKey.APP_VERSION));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f3984d = AbstractC0020i.g(3, FieldDescriptor.builder("firebaseProjectId"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f3985e = AbstractC0020i.g(4, FieldDescriptor.builder("mlSdkVersion"));

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f3986f = AbstractC0020i.g(5, FieldDescriptor.builder("tfliteSchemaVersion"));

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f3987g = AbstractC0020i.g(6, FieldDescriptor.builder("gcmSenderId"));

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f3988h = AbstractC0020i.g(7, FieldDescriptor.builder("apiKey"));

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f3989i = AbstractC0020i.g(8, FieldDescriptor.builder("languages"));
    public static final FieldDescriptor j = AbstractC0020i.g(9, FieldDescriptor.builder("mlSdkInstanceId"));

    /* renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f3990k = AbstractC0020i.g(10, FieldDescriptor.builder("isClearcutClient"));

    /* renamed from: l, reason: collision with root package name */
    public static final FieldDescriptor f3991l = AbstractC0020i.g(11, FieldDescriptor.builder("isStandaloneMlkit"));

    /* renamed from: m, reason: collision with root package name */
    public static final FieldDescriptor f3992m = AbstractC0020i.g(12, FieldDescriptor.builder("isJsonLogging"));

    /* renamed from: n, reason: collision with root package name */
    public static final FieldDescriptor f3993n = FieldDescriptor.builder("buildLevel").withProperty(new C0210a(13)).build();

    /* renamed from: o, reason: collision with root package name */
    public static final FieldDescriptor f3994o = AbstractC0020i.g(14, FieldDescriptor.builder("optionalModuleVersion"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C0287m4 c0287m4 = (C0287m4) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f3982b, c0287m4.f3969a);
        objectEncoderContext2.add(f3983c, c0287m4.f3970b);
        objectEncoderContext2.add(f3984d, (Object) null);
        objectEncoderContext2.add(f3985e, c0287m4.f3971c);
        objectEncoderContext2.add(f3986f, c0287m4.f3972d);
        objectEncoderContext2.add(f3987g, (Object) null);
        objectEncoderContext2.add(f3988h, (Object) null);
        objectEncoderContext2.add(f3989i, c0287m4.f3973e);
        objectEncoderContext2.add(j, c0287m4.f3974f);
        objectEncoderContext2.add(f3990k, c0287m4.f3975g);
        objectEncoderContext2.add(f3991l, c0287m4.f3976h);
        objectEncoderContext2.add(f3992m, c0287m4.f3977i);
        objectEncoderContext2.add(f3993n, c0287m4.j);
        objectEncoderContext2.add(f3994o, c0287m4.f3978k);
    }
}
