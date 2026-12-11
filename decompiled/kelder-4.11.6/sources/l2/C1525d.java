package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1525d implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1525d f10625a = new C1525d();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10626b = FieldDescriptor.of("clientType");

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10627c = FieldDescriptor.of("androidClientInfo");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        o oVar = (o) ((z) obj);
        oVar.getClass();
        objectEncoderContext2.add(f10626b, y.f10695S);
        objectEncoderContext2.add(f10627c, oVar.f10671a);
    }
}
