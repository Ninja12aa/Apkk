package l2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: l2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1528g implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1528g f10634a = new C1528g();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10635b = FieldDescriptor.of("originAssociatedProductId");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f10635b, ((r) ((AbstractC1518D) obj)).f10675a);
    }
}
