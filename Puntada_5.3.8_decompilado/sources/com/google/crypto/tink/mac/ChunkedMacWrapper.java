package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveSet;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ChunkedMacWrapper implements PrimitiveWrapper {
    private static final ChunkedMacWrapper WRAPPER = new ChunkedMacWrapper();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class WrappedChunkedMac implements ChunkedMac {
        private final PrimitiveSet primitives;

        private WrappedChunkedMac(PrimitiveSet primitiveSet) {
            this.primitives = primitiveSet;
        }
    }

    private ChunkedMacWrapper() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public ChunkedMac wrap(PrimitiveSet primitiveSet) {
        if (primitiveSet == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (primitiveSet.getPrimary() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = primitiveSet.getAll().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new WrappedChunkedMac(primitiveSet);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class getPrimitiveClass() {
        return ChunkedMac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class getInputPrimitiveClass() {
        return ChunkedMac.class;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void register() {
        MutablePrimitiveRegistry.globalInstance().registerPrimitiveWrapper(WRAPPER);
    }
}
