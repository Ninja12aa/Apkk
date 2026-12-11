package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: Y2.b4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0379b4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0379b4 f4652a = new C0379b4();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4653b = AbstractC0020i.p(3, FieldDescriptor.builder("languageOption"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f4654c = AbstractC0020i.p(4, FieldDescriptor.builder("isUsingLegacyApi"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f4655d = AbstractC0020i.p(5, FieldDescriptor.builder(RemoteConfigConstants.RequestFieldKey.SDK_VERSION));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f4653b, ((C0400d7) obj).f4690a);
        objectEncoderContext2.add(f4654c, (Object) null);
        objectEncoderContext2.add(f4655d, (Object) null);
    }
}
