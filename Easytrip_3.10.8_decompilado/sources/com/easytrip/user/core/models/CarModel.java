package com.easytrip.user.core.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CarModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/CarModel;", "", "model", "", "versions", "", "(Ljava/lang/String;Ljava/util/List;)V", "getModel", "()Ljava/lang/String;", "getVersions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CarModel {
    private final String model;
    private final List<String> versions;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CarModel copy$default(CarModel carModel, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = carModel.model;
        }
        if ((i & 2) != 0) {
            list = carModel.versions;
        }
        return carModel.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final List<String> component2() {
        return this.versions;
    }

    public final CarModel copy(String model, List<String> versions) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(versions, "versions");
        return new CarModel(model, versions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarModel)) {
            return false;
        }
        CarModel carModel = (CarModel) other;
        return Intrinsics.areEqual(this.model, carModel.model) && Intrinsics.areEqual(this.versions, carModel.versions);
    }

    public int hashCode() {
        return (this.model.hashCode() * 31) + this.versions.hashCode();
    }

    public String toString() {
        return "CarModel(model=" + this.model + ", versions=" + this.versions + ")";
    }

    public CarModel(String model, List<String> versions) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(versions, "versions");
        this.model = model;
        this.versions = versions;
    }

    public final String getModel() {
        return this.model;
    }

    public final List<String> getVersions() {
        return this.versions;
    }
}
