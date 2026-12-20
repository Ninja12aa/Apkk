package p051d3;

import org.jetbrains.annotations.NotNull;
import p174kotlin.text.Regex;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Regex f26447a = new Regex("(?<=[a-zA-Z])[A-Z]");

    static {
        new Regex("_[a-zA-Z]");
    }
}
