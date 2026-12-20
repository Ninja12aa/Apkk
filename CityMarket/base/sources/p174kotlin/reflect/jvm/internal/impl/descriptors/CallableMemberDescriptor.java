package p174kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import p394yd.AbstractC3374l;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3383v;

/* JADX INFO: loaded from: classes3.dex */
public interface CallableMemberDescriptor extends a, InterfaceC3383v {

    public enum Kind {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean isReal() {
            return this != FAKE_OVERRIDE;
        }
    }

    @NotNull
    CallableMemberDescriptor Y(InterfaceC3364b interfaceC3364b, Modality modality, AbstractC3374l abstractC3374l, Kind kind);

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.a, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    CallableMemberDescriptor a();

    @NotNull
    Kind f();

    @NotNull
    Collection<? extends CallableMemberDescriptor> q();

    void x0(@NotNull Collection<? extends CallableMemberDescriptor> collection);
}
