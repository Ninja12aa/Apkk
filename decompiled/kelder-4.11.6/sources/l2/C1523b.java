package l2;

import com.facebook.appevents.UserDataStore;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: l2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1523b implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1523b f10611a = new C1523b();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10612b = FieldDescriptor.of(RemoteConfigConstants.RequestFieldKey.SDK_VERSION);

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10613c = FieldDescriptor.of("model");

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f10614d = FieldDescriptor.of("hardware");

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f10615e = FieldDescriptor.of("device");

    /* renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f10616f = FieldDescriptor.of("product");

    /* renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f10617g = FieldDescriptor.of("osBuild");

    /* renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f10618h = FieldDescriptor.of("manufacturer");

    /* renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f10619i = FieldDescriptor.of("fingerprint");
    public static final FieldDescriptor j = FieldDescriptor.of("locale");

    /* renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f10620k = FieldDescriptor.of(UserDataStore.COUNTRY);

    /* renamed from: l, reason: collision with root package name */
    public static final FieldDescriptor f10621l = FieldDescriptor.of("mccMnc");

    /* renamed from: m, reason: collision with root package name */
    public static final FieldDescriptor f10622m = FieldDescriptor.of("applicationBuild");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        m mVar = (m) ((AbstractC1522a) obj);
        objectEncoderContext2.add(f10612b, mVar.f10659a);
        objectEncoderContext2.add(f10613c, mVar.f10660b);
        objectEncoderContext2.add(f10614d, mVar.f10661c);
        objectEncoderContext2.add(f10615e, mVar.f10662d);
        objectEncoderContext2.add(f10616f, mVar.f10663e);
        objectEncoderContext2.add(f10617g, mVar.f10664f);
        objectEncoderContext2.add(f10618h, mVar.f10665g);
        objectEncoderContext2.add(f10619i, mVar.f10666h);
        objectEncoderContext2.add(j, mVar.f10667i);
        objectEncoderContext2.add(f10620k, mVar.j);
        objectEncoderContext2.add(f10621l, mVar.f10668k);
        objectEncoderContext2.add(f10622m, mVar.f10669l);
    }
}
