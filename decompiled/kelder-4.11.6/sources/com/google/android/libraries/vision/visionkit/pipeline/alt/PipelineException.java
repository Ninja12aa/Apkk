package com.google.android.libraries.vision.visionkit.pipeline.alt;

import androidx.annotation.Keep;
import com.google.android.apps.common.proguard.UsedByNative;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1157r3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1086i3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1118m3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1120m5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1142p3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1166s5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1171t3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.U5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import l3.C1536c;
import l3.U;

@Keep
@UsedByNative("pipeline_jni.cc")
/* loaded from: classes.dex */
public class PipelineException extends Exception {
    private static final String ROOT_CAUSE_DELIMITER = "#vk ";
    private final c statusCode;
    private final String statusMessage;
    private final U visionkitStatus;

    public PipelineException(int i5, String str) {
        super(c.values()[i5].f8038S + ": " + str);
        this.statusCode = c.values()[i5];
        this.statusMessage = str;
        this.visionkitStatus = null;
    }

    public List<C1536c> getComponentStatuses() {
        U u3 = this.visionkitStatus;
        if (u3 != null) {
            return u3.r();
        }
        C1142p3 c1142p3 = AbstractC1157r3.f7953T;
        return C1171t3.f7960W;
    }

    public AbstractC1102k3 getRootCauseMessage() {
        Object next;
        Object obj;
        if (!this.statusMessage.contains(ROOT_CAUSE_DELIMITER)) {
            return C1086i3.f7884S;
        }
        String str = this.statusMessage;
        C1166s5 c1166s5 = new C1166s5(1);
        str.getClass();
        C1118m3 c1118m3 = new C1118m3(c1166s5, str);
        ArrayList arrayList = new ArrayList();
        while (c1118m3.hasNext()) {
            arrayList.add((String) c1118m3.next());
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        if (unmodifiableList == null) {
            Iterator it = unmodifiableList.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        } else {
            if (unmodifiableList.isEmpty()) {
                throw new NoSuchElementException();
            }
            obj = unmodifiableList.get(unmodifiableList.size() - 1);
        }
        return AbstractC1102k3.d((String) obj);
    }

    public c getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    private PipelineException(U u3) {
        super(c.values()[u3.o()].f8038S + ": " + u3.q());
        this.statusCode = c.values()[u3.o()];
        this.statusMessage = u3.q();
        this.visionkitStatus = u3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Keep
    @UsedByNative("pipeline_jni.cc")
    public PipelineException(byte[] bArr) {
        this(U.p(bArr, C1120m5.f7918c));
        C1120m5 c1120m5 = C1120m5.f7917b;
        U5 u5 = U5.f7778c;
    }
}
