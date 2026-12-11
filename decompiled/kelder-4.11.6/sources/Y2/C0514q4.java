package Y2;

import B.AbstractC0020i;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.q4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0514q4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0514q4 f4851a = new C0514q4();

    static {
        AbstractC0020i.q(4, AbstractC0020i.o(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder(ViewHierarchyConstants.DIMENSION_WIDTH_KEY), ViewHierarchyConstants.DIMENSION_HEIGHT_KEY), "startX"), "startY"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
