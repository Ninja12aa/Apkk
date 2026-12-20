package com.medallia.digital.mobilesdk;

import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class D {
    private void a(Field field) {
        if (field.get(this) instanceof D) {
            ((D) field.get(this)).validateFields();
            return;
        }
        if (field.get(this) instanceof List) {
            for (Object obj : (List) field.get(this)) {
                if (obj instanceof D) {
                    ((D) obj).validateFields();
                }
            }
        }
    }

    public void validateFields() {
        for (Field field : getClass().getDeclaredFields()) {
            try {
                try {
                    field.setAccessible(true);
                    if (field.get(this) == null) {
                        J1.f(field.getName() + " data is missing");
                    } else {
                        a(field);
                    }
                    field.setAccessible(false);
                } catch (IllegalAccessException e10) {
                    J1.c(e10.getMessage());
                    field.setAccessible(false);
                }
            } catch (Throwable th) {
                field.setAccessible(false);
                throw th;
            }
        }
    }
}
