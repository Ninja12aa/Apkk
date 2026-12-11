package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1532k implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1532k f10655a = new C1532k();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10656b = FieldDescriptor.of("networkType");

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10657c = FieldDescriptor.of("mobileSubtype");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        w wVar = (w) ((J) obj);
        objectEncoderContext2.add(f10656b, wVar.f10693a);
        objectEncoderContext2.add(f10657c, wVar.f10694b);
    }
}
