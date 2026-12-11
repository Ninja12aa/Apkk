package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1527f implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1527f f10631a = new C1527f();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10632b = FieldDescriptor.of("clearBlob");

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10633c = FieldDescriptor.of("encryptedBlob");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        q qVar = (q) ((AbstractC1517C) obj);
        objectEncoderContext2.add(f10632b, qVar.f10673a);
        objectEncoderContext2.add(f10633c, qVar.f10674b);
    }
}
