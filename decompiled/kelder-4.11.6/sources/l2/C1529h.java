package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1529h implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1529h f10636a = new C1529h();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10637b = FieldDescriptor.of("prequest");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f10637b, ((s) ((AbstractC1519E) obj)).f10676a);
    }
}
