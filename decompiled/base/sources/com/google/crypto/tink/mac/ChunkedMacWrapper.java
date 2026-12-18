package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrefixMap;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public class ChunkedMacWrapper implements PrimitiveWrapper {
    private static final ChunkedMacWrapper WRAPPER = new ChunkedMacWrapper();

    private static Bytes getOutputPrefix(Key key) {
        if (key instanceof MacKey) {
            return ((MacKey) key).getOutputPrefix();
        }
        if (key instanceof LegacyProtoKey) {
            return ((LegacyProtoKey) key).getOutputPrefix();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.getParameters());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class WrappedChunkedMac implements ChunkedMac {
        private final PrefixMap allChunkedMacs;
        private final ChunkedMac primaryChunkedMac;

        private WrappedChunkedMac(PrefixMap prefixMap, ChunkedMac chunkedMac) {
            this.allChunkedMacs = prefixMap;
            this.primaryChunkedMac = chunkedMac;
        }
    }

    private ChunkedMacWrapper() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public ChunkedMac wrap(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveWrapper.PrimitiveFactory primitiveFactory) {
        KeysetHandleInterface.Entry primary = keysetHandleInterface.getPrimary();
        if (primary == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        PrefixMap.Builder builder = new PrefixMap.Builder();
        for (int i = 0; i < keysetHandleInterface.size(); i++) {
            KeysetHandleInterface.Entry at = keysetHandleInterface.getAt(i);
            if (at.getStatus().equals(KeyStatus.ENABLED)) {
                builder.put(getOutputPrefix(at.getKey()), (ChunkedMac) primitiveFactory.create(at));
            }
        }
        return new WrappedChunkedMac(builder.build(), (ChunkedMac) primitiveFactory.create(primary));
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
