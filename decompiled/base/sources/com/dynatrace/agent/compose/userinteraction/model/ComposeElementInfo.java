package com.dynatrace.agent.compose.userinteraction.model;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComposeElementInfo.kt */
/* loaded from: classes.dex */
public final class ComposeElementInfo {
    private final Rect area;
    private final boolean isClickable;
    private final String path;
    private final String text;
    private final String type;

    public final Rect component1() {
        return this.area;
    }

    public final String component2() {
        return this.path;
    }

    public final String component3() {
        return this.text;
    }

    public final boolean component4() {
        return this.isClickable;
    }

    public final String component5() {
        return this.type;
    }

    public final ComposeElementInfo copy(Rect area, String path, String str, boolean z, String type) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ComposeElementInfo(area, path, str, z, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComposeElementInfo)) {
            return false;
        }
        ComposeElementInfo composeElementInfo = (ComposeElementInfo) obj;
        return Intrinsics.areEqual(this.area, composeElementInfo.area) && Intrinsics.areEqual(this.path, composeElementInfo.path) && Intrinsics.areEqual(this.text, composeElementInfo.text) && this.isClickable == composeElementInfo.isClickable && Intrinsics.areEqual(this.type, composeElementInfo.type);
    }

    public int hashCode() {
        int hashCode = ((this.area.hashCode() * 31) + this.path.hashCode()) * 31;
        String str = this.text;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isClickable)) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "ComposeElementInfo(area=" + this.area + ", path=" + this.path + ", text=" + this.text + ", isClickable=" + this.isClickable + ", type=" + this.type + ')';
    }

    public ComposeElementInfo(Rect area, String path, String str, boolean z, String type) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        this.area = area;
        this.path = path;
        this.text = str;
        this.isClickable = z;
        this.type = type;
    }

    public final Rect getArea() {
        return this.area;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isClickable() {
        return this.isClickable;
    }

    public final String getType() {
        return this.type;
    }
}
