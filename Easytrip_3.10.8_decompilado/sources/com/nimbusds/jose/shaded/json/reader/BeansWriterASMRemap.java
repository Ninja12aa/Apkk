package com.nimbusds.jose.shaded.json.reader;

import com.nimbusds.jose.shaded.asm.Accessor;
import com.nimbusds.jose.shaded.asm.BeansAccess;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.shaded.json.JSONStyle;
import com.nimbusds.jose.shaded.json.JSONUtil;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes5.dex */
public class BeansWriterASMRemap implements JsonWriterI<Object> {
    private Map<String, String> rename = new HashMap();

    public void renameField(String str, String str2) {
        this.rename.put(str, str2);
    }

    private String rename(String str) {
        String str2 = this.rename.get(str);
        return str2 != null ? str2 : str;
    }

    @Override // com.nimbusds.jose.shaded.json.reader.JsonWriterI
    public <E> void writeJSONString(E e, Appendable appendable, JSONStyle jSONStyle) throws IOException {
        BeansAccess beansAccess = BeansAccess.get(e.getClass(), JSONUtil.JSON_SMART_FIELD_FILTER);
        appendable.append(AbstractJsonLexerKt.BEGIN_OBJ);
        boolean z = false;
        for (Accessor accessor : beansAccess.getAccessors()) {
            Object obj = beansAccess.get((BeansAccess) e, accessor.getIndex());
            if (obj != null || !jSONStyle.ignoreNull()) {
                if (z) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z = true;
                }
                JSONObject.writeJSONKV(rename(accessor.getName()), obj, appendable, jSONStyle);
            }
        }
        appendable.append(AbstractJsonLexerKt.END_OBJ);
    }
}
