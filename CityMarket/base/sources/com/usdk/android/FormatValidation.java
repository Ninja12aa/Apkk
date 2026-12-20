package com.usdk.android;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface FormatValidation {

    public enum InclusionType {
        REQUIRED,
        CONDITIONAL,
        OPTIONAL
    }

    public enum Units {
        symbols,
        bytes
    }

    InclusionType inclusionType() default InclusionType.OPTIONAL;

    int maxLength() default Integer.MAX_VALUE;

    int minLength() default -1;

    String regexp() default "";

    ResponseFieldType type() default ResponseFieldType.STRING;

    Units units() default Units.symbols;
}
