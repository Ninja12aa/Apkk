package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1524c implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1524c f10623a = new C1524c();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10624b = FieldDescriptor.of("logRequest");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f10624b, ((n) ((x) obj)).f10670a);
    }
}
